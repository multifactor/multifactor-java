package com.multifactor;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.Duration;

/**
 * An answer from the API that is not a success: the API's code, its sentence, and the code's
 * entry on the errors page. 402 and 429 add which limit, the count now, what is
 * allowed, and when it starts again; 429 also gives Retry-After.
 */
public class MultifactorException extends RuntimeException {
    private final int status;
    private final JsonNode body;
    private final Duration retryAfter;

    MultifactorException(int status, JsonNode body, Duration retryAfter) {
        super(body.path("message").asText() + " (" + body.path("code").asText() + ": " + body.path("docs_url").asText() + ")");
        this.status = status;
        this.body = body;
        this.retryAfter = retryAfter;
    }

    public int status() {
        return status;
    }

    /** The API's code, such as {@code not_found} or {@code rate_limited}. */
    public String code() {
        return body.path("code").asText();
    }

    /** The API's sentence. */
    public String apiMessage() {
        return body.path("message").asText();
    }

    /** The code's entry on the errors page. */
    public String docsUrl() {
        return body.path("docs_url").asText();
    }

    /** For 402 and 429: which limit. */
    public String limit() {
        return body.path("limit").isTextual() ? body.path("limit").asText() : null;
    }

    /** For 402 and 429: the count now. */
    public Long used() {
        return body.path("used").isNumber() ? body.path("used").asLong() : null;
    }

    /** For 402 and 429: the count allowed. */
    public Long allowed() {
        return body.path("allowed").isNumber() ? body.path("allowed").asLong() : null;
    }

    /** For 402 and 429: when the limit starts again. */
    public String resetsAt() {
        return body.path("resets_at").isTextual() ? body.path("resets_at").asText() : null;
    }

    /** For 429: how long to wait, from Retry-After. */
    public Duration retryAfter() {
        return retryAfter;
    }

    /** The whole {@code error} object the API answered. */
    public JsonNode body() {
        return body;
    }
}
