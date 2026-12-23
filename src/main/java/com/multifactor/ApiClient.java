package com.multifactor;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.multifactor.generated.MultifactorBase;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * How every call reaches the API: JSON over
 * {@code https://api.multifactor.com/v1} (or {@code MULTIFACTOR_API_URL}), the key's sent half
 * as a bearer token and never the kept half, a retry key on every call that makes something,
 * long lists a page at a time, and one error shape. On the JDK's own {@code java.net.http}.
 */
public final class ApiClient {
    /** The API's address. Each call's path carries its version, {@code /v1/...}. */
    public static final String DEFAULT_API_URL = "https://api.multifactor.com/v1";

    static final String ERRORS_PAGE = "https://multifactor.com/docs/api/errors";
    static final ObjectMapper JSON =
            new ObjectMapper().configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    private static final SecureRandom RANDOM = new SecureRandom();

    /** One call: its method, its path with its parameters in it, its query and body. */
    public record RequestSpec(String method, String path, Map<String, Object> query, Object body, boolean idempotent) {}

    private final ApiKey key;
    private final String baseUrl;
    private final HttpClient http;
    private final int maxRetries;
    private final Duration timeout;

    ApiClient(Multifactor.Options options) {
        String given = options.apiKey != null ? options.apiKey : env("MULTIFACTOR_API_KEY");
        if (given == null) {
            throw new IllegalArgumentException("No API key: pass apiKey, or set MULTIFACTOR_API_KEY.");
        }
        this.key = ApiKey.parse(given);
        String address = options.baseUrl != null ? options.baseUrl : env("MULTIFACTOR_API_URL");
        this.baseUrl = apiOrigin(address != null ? address : DEFAULT_API_URL);
        this.http = options.httpClient != null ? options.httpClient : HttpClient.newHttpClient();
        this.maxRetries = options.maxRetries;
        this.timeout = options.timeout;
    }

    private static String env(String name) {
        String value = System.getenv(name);
        return value == null || value.isEmpty() ? null : value;
    }

    /** The address calls are made under: without a trailing {@code /} or {@code /v1}. */
    public static String apiOrigin(String address) {
        String trimmed = address.replaceAll("/+$", "");
        return trimmed.endsWith("/v1") ? trimmed.substring(0, trimmed.length() - 3) : trimmed;
    }

    /** One path parameter, encoded. */
    public static String segment(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
    }

    /** The key as this client holds it. */
    public ApiKey apiKey() {
        return key;
    }

    public String baseUrl() {
        return baseUrl;
    }

    /** One call, its answer read as {@code type}. */
    public <T> T request(RequestSpec spec, RequestOptions options, Class<T> type) {
        String text = send(spec, options);
        if (type == Void.class || text.isEmpty()) {
            return null;
        }
        try {
            return JSON.readValue(text, type);
        } catch (IOException error) {
            throw new MultifactorConnectionException("The API's answer was not the JSON it should be.", error);
        }
    }

    /** The first page of a list call, and the way to its next. */
    public <T> Page<T> list(RequestSpec spec, RequestOptions options, Class<T> item) {
        JsonNode body;
        try {
            body = JSON.readTree(send(spec, options));
        } catch (IOException error) {
            throw new MultifactorConnectionException("The API's answer was not the JSON it should be.", error);
        }
        List<T> data = new ArrayList<>();
        for (JsonNode node : body.path("data")) {
            data.add(JSON.convertValue(node, item));
        }
        JsonNode cursor = body.path("next_cursor");
        String next = cursor.isTextual() ? cursor.asText() : null;
        return new Page<>(data, next, after -> {
            Map<String, Object> query = new LinkedHashMap<>(spec.query() == null ? Map.of() : spec.query());
            query.put("cursor", after);
            return list(new RequestSpec(spec.method(), spec.path(), query, null, false), options, item);
        });
    }

    String send(RequestSpec spec, RequestOptions options) {
        String retryKey = null;
        if (spec.idempotent()) {
            retryKey = options != null && options.idempotencyKey() != null ? options.idempotencyKey() : newRetryKey();
        }
        String payload;
        try {
            payload = spec.body() == null ? null : JSON.writeValueAsString(spec.body());
        } catch (IOException error) {
            throw new IllegalArgumentException("The body is not JSON.", error);
        }
        URI uri = URI.create(baseUrl + spec.path() + queryString(spec.query()));
        // Safe to send again: a read, a removal, or a call with a retry key.
        boolean safe = spec.method().equals("GET") || spec.method().equals("DELETE") || retryKey != null;
        // A read or a removal goes with no body and no Content-Length (RFC 9110, 8.6). Before
        // Java 19 the JDK's HttpClient adds `Content-Length: 0` to every GET (JDK-8283544),
        // and a local Worker (`wrangler dev`) waits for that body until the call times out;
        // there those two go through the JDK's HttpURLConnection, which sends no such header.
        boolean bodiless = payload == null && (spec.method().equals("GET") || spec.method().equals("DELETE"));
        boolean legacy = bodiless && Runtime.version().feature() < 19;
        for (int attempt = 0; ; attempt++) {
            Answer response;
            try {
                response = legacy ? sendLegacy(spec.method(), uri) : sendModern(spec.method(), uri, payload, bodiless, retryKey);
            } catch (IOException error) {
                if (safe && attempt < maxRetries) {
                    sleep(backoff(attempt));
                    continue;
                }
                throw new MultifactorConnectionException("Could not reach the Multifactor API at " + baseUrl + ".", error);
            } catch (InterruptedException error) {
                Thread.currentThread().interrupt();
                throw new MultifactorConnectionException("The call was interrupted.", error);
            }
            int status = response.status();
            if (status >= 200 && status < 300) {
                return response.body() == null ? "" : response.body();
            }
            MultifactorException error = errorFrom(status, response.body(), response.retryAfter());
            Duration wait = retryWait(error, safe, attempt);
            if (wait == null) {
                throw error;
            }
            sleep(wait);
        }
    }

    /** An answer: its status, its body, and its Retry-After. */
    private record Answer(int status, String body, String retryAfter) {}

    private HttpRequest.Builder headers(HttpRequest.Builder request) {
        return request.timeout(timeout)
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + key.sent())
                .header("User-Agent", "multifactor-java/" + MultifactorBase.VERSION);
    }

    private Answer sendModern(String method, URI uri, String payload, boolean bodiless, String retryKey)
            throws IOException, InterruptedException {
        HttpRequest.Builder request = headers(HttpRequest.newBuilder(uri));
        if (bodiless && method.equals("GET")) {
            request.GET();
        } else if (bodiless) {
            request.DELETE();
        } else {
            request.method(method, payload == null
                    ? HttpRequest.BodyPublishers.noBody()
                    : HttpRequest.BodyPublishers.ofString(payload));
        }
        if (payload != null) {
            request.header("Content-Type", "application/json");
        }
        if (retryKey != null) {
            request.header("Idempotency-Key", retryKey);
        }
        HttpResponse<String> response = http.send(request.build(), HttpResponse.BodyHandlers.ofString());
        return new Answer(response.statusCode(), response.body(), response.headers().firstValue("retry-after").orElse(null));
    }

    private Answer sendLegacy(String method, URI uri) throws IOException {
        java.net.HttpURLConnection connection = (java.net.HttpURLConnection) uri.toURL().openConnection();
        try {
            connection.setRequestMethod(method);
            connection.setConnectTimeout((int) timeout.toMillis());
            connection.setReadTimeout((int) timeout.toMillis());
            connection.setRequestProperty("Accept", "application/json");
            connection.setRequestProperty("Authorization", "Bearer " + key.sent());
            connection.setRequestProperty("User-Agent", "multifactor-java/" + MultifactorBase.VERSION);
            int status = connection.getResponseCode();
            java.io.InputStream stream = status >= 400 ? connection.getErrorStream() : connection.getInputStream();
            String body = stream == null ? "" : new String(stream.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
            return new Answer(status, body, connection.getHeaderField("Retry-After"));
        } finally {
            connection.disconnect();
        }
    }

    private Duration retryWait(MultifactorException error, boolean safe, int attempt) {
        if (attempt >= maxRetries) {
            return null;
        }
        if (error.status() == 429) {
            // A refused call changed nothing, so it is always safe to send again, when the wait
            // is short enough to be worth it.
            Duration wait = error.retryAfter() != null ? error.retryAfter() : backoff(attempt);
            return wait.compareTo(Duration.ofSeconds(60)) <= 0 ? wait : null;
        }
        if (safe && (error.status() == 502 || error.status() == 503 || error.status() == 504)) {
            return backoff(attempt);
        }
        return null;
    }

    static MultifactorException errorFrom(int status, String text, String retryAfter) {
        Duration wait = null;
        if (retryAfter != null) {
            try {
                double seconds = Double.parseDouble(retryAfter.trim());
                if (seconds >= 0) {
                    wait = Duration.ofMillis((long) (seconds * 1000));
                }
            } catch (NumberFormatException ignored) {
                // An HTTP date: the default wait.
            }
        }
        try {
            JsonNode inner = JSON.readTree(text == null ? "" : text).path("error");
            if (inner.path("code").isTextual() && inner.path("message").isTextual()) {
                ObjectNode body = (ObjectNode) inner;
                if (!body.path("docs_url").isTextual()) {
                    body.put("docs_url", ERRORS_PAGE + "#" + body.path("code").asText());
                }
                return new MultifactorException(status, body, wait);
            }
        } catch (IOException | ClassCastException ignored) {
            // Not the API's shape: below.
        }
        // One IP address that calls too often is refused before the API, which can then add no code.
        boolean limited = status == 429;
        ObjectNode body = JSON.createObjectNode();
        body.put("code", limited ? "rate_limited" : "http_" + status);
        body.put("message", "The API answered " + status + " without an error of its own.");
        body.put("docs_url", limited ? ERRORS_PAGE + "#rate_limited" : ERRORS_PAGE);
        return new MultifactorException(status, body, wait);
    }

    private static String queryString(Map<String, Object> query) {
        if (query == null) {
            return "";
        }
        StringBuilder out = new StringBuilder();
        for (Map.Entry<String, Object> entry : query.entrySet()) {
            if (entry.getValue() == null) {
                continue;
            }
            List<?> values = entry.getValue() instanceof List<?> list ? list : List.of(entry.getValue());
            for (Object value : values) {
                out.append(out.length() == 0 ? "?" : "&")
                        .append(URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8))
                        .append("=")
                        .append(URLEncoder.encode(String.valueOf(value), StandardCharsets.UTF_8));
            }
        }
        return out.toString();
    }

    private static String newRetryKey() {
        byte[] bytes = new byte[16];
        RANDOM.nextBytes(bytes);
        return HexFormat.of().formatHex(bytes);
    }

    private static Duration backoff(int attempt) {
        long base = Math.min(8_000, 500L << Math.min(attempt, 4));
        return Duration.ofMillis(base / 2 + (long) (RANDOM.nextDouble() * base / 2));
    }

    private static void sleep(Duration wait) {
        try {
            Thread.sleep(wait.toMillis());
        } catch (InterruptedException error) {
            Thread.currentThread().interrupt();
        }
    }
}
