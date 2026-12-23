package com.multifactor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.Cookie;
import com.multifactor.generated.Calls;
import com.multifactor.generated.CreatePortal;
import com.multifactor.generated.CreateWebhookEndpoint;
import com.multifactor.generated.Service;
import com.multifactor.generated.ServicesListParams;
import com.multifactor.generated.StartSession;
import com.multifactor.generated.WebhookDelivery;
import com.multifactor.generated.WebhookEndpoint;
import com.multifactor.generated.WebhookEndpointWithSecret;
import com.multifactor.generated.WebhookEndpointsListParams;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.Test;

/**
 * The SDK against the real API, on the stack that sdks/test-stack.mjs boots:
 * MULTIFACTOR_TEST_API_URL and MULTIFACTOR_TEST_API_KEY. No mocks: every request reaches the real
 * API Worker and a real Postgres.
 */
class ApiTest {
    private static final String URL = System.getenv("MULTIFACTOR_TEST_API_URL");
    private static final String KEY = System.getenv("MULTIFACTOR_TEST_API_KEY");
    private static final String ACCOUNT = System.getenv("MULTIFACTOR_TEST_ACCOUNT");
    private static final String ERRORS_PAGE = "https://multifactor.com/docs/api/errors";
    private static final Map<String, String> IDS = Map.of(
            "service_id", "svc_" + "0".repeat(32),
            "portal_id", "prt_000000000000",
            "account_id", "acc_000000000000",
            "session_id", "ses_000000000000",
            "endpoint_id", "we_000000000000",
            "event_id", "evt_000000000000",
            "delivery_id", "wd_000000000000");

    private static boolean set(String name) {
        String value = System.getenv(name);
        return value != null && !value.isEmpty();
    }

    private static void skip(String message) {
        if (set("MULTIFACTOR_TEST_NO_SKIPS")) {
            fail(message + ": MULTIFACTOR_TEST_NO_SKIPS is set, so every test runs");
        }
        assumeTrue(false, message);
    }

    /**
     * The test stack's values (npm run sdks:test-stack). Its address and key must be there in CI,
     * where the job starts the stack. A value it gives only once another part has landed (a
     * connected account, the webhook inbox) skips the test until MULTIFACTOR_TEST_NO_SKIPS is set.
     */
    static void need(String... names) {
        List<String> missing = new ArrayList<>();
        for (String name : names) {
            if (!set(name)) {
                missing.add(name);
            }
        }
        if (missing.isEmpty()) {
            return;
        }
        String message = "needs " + String.join(", ", missing) + " from the test stack (npm run sdks:test-stack)";
        if (set("CI") && (missing.contains("MULTIFACTOR_TEST_API_URL") || missing.contains("MULTIFACTOR_TEST_API_KEY"))) {
            fail(message + ": the job starts the stack");
        }
        skip(message);
    }

    /** A call to a route this branch may not serve yet: `not_implemented` skips, as above. */
    static <T> T built(String route, java.util.function.Supplier<T> call) {
        try {
            return call.get();
        } catch (MultifactorException error) {
            if (!error.code().equals("not_implemented")) {
                throw error;
            }
            skip(route + " answers not_implemented on this branch");
            return null;
        }
    }

    private static Multifactor sdk(String key) {
        return sdk(key, 0);
    }

    private static Multifactor sdk(String key, int maxRetries) {
        need("MULTIFACTOR_TEST_API_URL", "MULTIFACTOR_TEST_API_KEY");
        return new Multifactor(new Multifactor.Options().apiKey(key).baseUrl(URL).maxRetries(maxRetries));
    }

    /** A client whose session starts wait out the API's limit on new sessions a minute (5 per account), as
     *  the SDK does by default (Retry-After): the job runs this suite once per JDK, back to back, on the
     *  stack's one account. */
    private static Multifactor sessionsSdk() {
        return sdk(KEY, 2);
    }

    @Test
    void everyCallReachesItsRouteAndEveryRefusalHasTheOneErrorShape() {
        Multifactor multifactor = sdk(KEY);
        List<String> reached = new ArrayList<>();
        for (Calls.Call call : Calls.ALL) {
            try {
                call.invoke().accept(multifactor, IDS::get);
            } catch (MultifactorException error) {
                assertNotEquals("There is no such call.", error.apiMessage(), call.operationId());
                assertEquals(ERRORS_PAGE + "#" + error.code(), error.docsUrl(), call.operationId());
            }
            reached.add(call.operationId());
        }
        assertEquals(Calls.ALL.stream().map(Calls.Call::operationId).toList(), reached);
    }

    @Test
    void aListComesAPageAtATime() {
        Multifactor multifactor = sdk(KEY);
        // The stack's own catalog of services, which every page of one list reads.
        List<String> whole = multifactor.services.list(new ServicesListParams().limit(100L)).data().stream().map(s -> s.id).toList();
        assertTrue(whole.size() >= 2, "the stack lists at least two services: two pages of one");
        Page<Service> first = multifactor.services.list(new ServicesListParams().limit(1L));
        assertEquals(1, first.data().size());
        assertTrue(first.hasNextPage());
        List<String> ids = new ArrayList<>();
        for (Service service : first) {
            ids.add(service.id);
        }
        assertEquals(whole, ids.subList(0, whole.size()));
        assertEquals(ids.size(), new HashSet<>(ids).size());
    }

    @Test
    void theSameRetryKeyGivesTheSameAnswer() {
        Multifactor multifactor = sdk(KEY);
        RequestOptions retry = RequestOptions.idempotencyKey(UUID.randomUUID().toString());
        CreateWebhookEndpoint body = new CreateWebhookEndpoint().url("https://retry-" + UUID.randomUUID().toString().substring(0, 8) + ".example.com/hooks");
        WebhookEndpointWithSecret first = built("POST /v1/webhook_endpoints", () -> multifactor.webhookEndpoints.create(body, retry));
        WebhookEndpointWithSecret again = multifactor.webhookEndpoints.create(body, retry);
        WebhookEndpointWithSecret other = multifactor.webhookEndpoints.create(body);
        try {
            assertEquals(first.id, again.id);
            assertNotEquals(first.id, other.id);
        } finally {
            multifactor.webhookEndpoints.delete(first.id);
            multifactor.webhookEndpoints.delete(other.id);
        }
    }

    @Test
    void anUnknownIdIsAnErrorWithTheApisCodeSentenceAndDocsLink() {
        Multifactor multifactor = sdk(KEY);
        MultifactorException error = assertThrows(MultifactorException.class, () -> multifactor.services.get(IDS.get("service_id")));
        assertEquals(404, error.status());
        assertEquals("not_found", error.code());
        assertEquals(ERRORS_PAGE + "#not_found", error.docsUrl());
        assertTrue(error.getMessage().contains("(not_found: " + ERRORS_PAGE + "#not_found)"));
    }

    @Test
    void aKeyOurApiNeverMadeIsUnauthorized() {
        String half = Base64.getUrlEncoder().withoutPadding().encodeToString(Crypto.randomBytes(32));
        Multifactor stranger = sdk("mf_" + Crypto.randomBase32(12) + "." + half + "." + half);
        MultifactorException error = assertThrows(MultifactorException.class, () -> stranger.services.list(null));
        assertEquals(401, error.status());
        assertEquals("unauthorized", error.code());
    }

    @Test
    void aCallThatCloudflareRefusesForItsIpAddressIsRateLimitedToo() {
        need("MULTIFACTOR_TEST_API_KEY", "MULTIFACTOR_TEST_LIMITED_URL");
        Multifactor limited = new Multifactor(new Multifactor.Options().apiKey(KEY).baseUrl(System.getenv("MULTIFACTOR_TEST_LIMITED_URL")).maxRetries(0));
        MultifactorException error = assertThrows(MultifactorException.class, () -> limited.services.list(null));
        assertEquals(429, error.status());
        assertEquals("rate_limited", error.code());
        assertEquals(ERRORS_PAGE + "#rate_limited", error.docsUrl());
        assertEquals(java.time.Duration.ofSeconds(60), error.retryAfter());
    }

    @Test
    void aPortalIsMadeWithItsHalvesByTheSdkAlone() {
        Multifactor multifactor = sdk(KEY);
        Multifactor.CreatedPortal portal = built("POST /v1/portals",
                () -> multifactor.portals.create(new CreatePortal().purpose("connect").access("read_only")));
        assertTrue(portal.id.startsWith("prt_"));
        assertEquals(43, portal.pageHalf.length());
        multifactor.portals.cancel(portal.id);
    }

    // Each session test ends its session however it ends, so none is left running on the stack's
    // one account. Ending an ended session changes nothing.

    @Test
    void aSessionStartsFromTheSdkAlone() throws Exception {
        Multifactor multifactor = sessionsSdk();
        need("MULTIFACTOR_TEST_ACCOUNT");
        StartedSession session = built("POST /v1/sessions", () -> multifactor.sessions.start(new StartSession().account(ACCOUNT)));
        try {
            assertTrue(session.id.startsWith("ses_"));
            assertEquals(64, session.key().length());
            assertEquals(Map.of("x-multifactor-session-key", session.key()), session.header());
            assertFalse(new ObjectMapper().writeValueAsString(session).contains(session.key()));
            assertEquals("ended", session.end().status);
        } finally {
            session.end();
        }
    }

    /** Chromium that reaches the session's host at the stack's session site, never the real one. */
    private static Browser browserFor(Playwright playwright, StartedSession session) {
        return playwright.chromium().launch(new BrowserType.LaunchOptions().setArgs(List.of(
                "--host-resolver-rules=MAP " + session.host() + " " + System.getenv("MULTIFACTOR_TEST_SESSION_SITE"))));
    }

    @Test
    void attachSetsTheCookieOpensTheAddressAndClosingTheBrowserEndsTheSession() {
        Multifactor multifactor = sessionsSdk();
        need("MULTIFACTOR_TEST_ACCOUNT", "MULTIFACTOR_TEST_SESSION_SITE");
        StartedSession session = built("POST /v1/sessions", () -> multifactor.sessions.start(new StartSession().account(ACCOUNT)));
        try (Playwright playwright = Playwright.create()) {
            Browser browser = browserFor(playwright, session);
            BrowserContext context = browser.newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true));
            com.microsoft.playwright.Page page = context.newPage();
            session.attach(page);
            // The site's own page, past the restore page the visit opens on.
            assertEquals("https://" + session.host() + "/", page.url());
            Cookie cookie = context.cookies("https://" + session.host() + "/").stream()
                    .filter(c -> c.name.equals(StartedSession.SESSION_COOKIE)).findFirst().orElseThrow();
            assertEquals(session.key(), cookie.value);
            assertEquals("/", cookie.path);
            assertTrue(cookie.secure && cookie.httpOnly);
            browser.close();
            assertEquals("ended", session.refresh().status);
        } finally {
            session.end();
        }
    }

    @Test
    void aSessionSomeoneElseClaimedEndsWithTheirIpAddressAndBrowser() {
        Multifactor multifactor = sessionsSdk();
        need("MULTIFACTOR_TEST_ACCOUNT", "MULTIFACTOR_TEST_SESSION_SITE");
        StartedSession session = built("POST /v1/sessions", () -> multifactor.sessions.start(new StartSession().account(ACCOUNT)));
        try (Playwright playwright = Playwright.create()) {
            Browser browser = browserFor(playwright, session);
            session.attach(browser.newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true)).newPage());
            StartedSession.SessionClaimedException claimed = assertThrows(StartedSession.SessionClaimedException.class,
                    () -> session.attach(browser.newContext(new Browser.NewContextOptions().setIgnoreHTTPSErrors(true)).newPage()));
            assertFalse(claimed.ip().isEmpty());
            assertFalse(claimed.browser().isEmpty());
            browser.close();
            assertEquals("ended", session.refresh().status);
        } finally {
            session.end();
        }
    }

    @Test
    void aWebhookFromTheRealSenderIsAcceptedAndRefusedOnceMoreThanFiveMinutesOld() throws Exception {
        Multifactor multifactor = sdk(KEY);
        need("MULTIFACTOR_TEST_WEBHOOK_URL", "MULTIFACTOR_TEST_WEBHOOK_INBOX");
        String inbox = System.getenv("MULTIFACTOR_TEST_WEBHOOK_INBOX");
        WebhookEndpointWithSecret endpoint = built("POST /v1/webhook_endpoints", () -> multifactor.webhookEndpoints.create(
                new CreateWebhookEndpoint().url(System.getenv("MULTIFACTOR_TEST_WEBHOOK_URL"))));
        try {
            WebhookDelivery delivery = multifactor.webhookEndpoints.test(endpoint.id);
            ObjectMapper json = new ObjectMapper();
            HttpClient http = HttpClient.newHttpClient();
            JsonNode found = null;
            for (int i = 0; i < 60 && found == null; i++) {
                String text = http.send(HttpRequest.newBuilder(URI.create(inbox)).build(), HttpResponse.BodyHandlers.ofString()).body();
                for (JsonNode item : json.readTree(text)) {
                    if (item.path("body").asText().contains(delivery.event)) {
                        found = item;
                    }
                }
                if (found == null) {
                    Thread.sleep(1000);
                }
            }
            assertTrue(found != null, "the stack's sender delivered nothing");
            Map<String, String> headers = new java.util.HashMap<>();
            found.path("headers").fields().forEachRemaining(entry -> headers.put(entry.getKey(), entry.getValue().asText()));
            String body = found.path("body").asText();
            long at = Long.parseLong(headers.entrySet().stream()
                    .filter(entry -> entry.getKey().equalsIgnoreCase("webhook-timestamp")).findFirst().orElseThrow().getValue());
            assertEquals(delivery.event, Webhooks.verify(body, headers, at + 1, endpoint.secret).id);
            Webhooks.WebhookVerificationException old = assertThrows(Webhooks.WebhookVerificationException.class,
                    () -> Webhooks.verify(body, headers, at + 301, endpoint.secret));
            assertEquals("too_old", old.code());
        } finally {
            multifactor.webhookEndpoints.delete(endpoint.id);
        }
    }
}
