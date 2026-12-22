package com.multifactor;

import com.multifactor.generated.WebhookEvent;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * Checking a webhook in one call: "Each SDK checks a webhook in one call, and
 * refuses one that is more than five minutes old." Standard Webhooks 1.0.0: the headers
 * {@code webhook-id}, {@code webhook-timestamp} and {@code webhook-signature}, and the endpoint's
 * {@code whsec_} secret.
 */
public final class Webhooks {
    private Webhooks() {}

    /** A delivery that is not ours, or not now: code too_old, mismatch, or malformed. */
    public static final class WebhookVerificationException extends RuntimeException {
        private final String code;

        WebhookVerificationException(String code, String message) {
            super(message);
            this.code = code;
        }

        public String code() {
            return code;
        }
    }

    /** Check a delivery, and give its event. {@code secrets}: the endpoint's, or both while a roll's old one signs. */
    public static WebhookEvent verify(String body, Map<String, String> headers, String... secrets) {
        return verify(body, headers, System.currentTimeMillis() / 1000, secrets);
    }

    /** {@link #verify(String, Map, String...)} at a given time, in seconds since 1970. */
    public static WebhookEvent verify(String body, Map<String, String> headers, long now, String... secrets) {
        try {
            Crypto.verifyWebhook(List.of(secrets), header(headers, "webhook-id"), header(headers, "webhook-timestamp"),
                    header(headers, "webhook-signature"), body, now);
        } catch (Crypto.CryptoException error) {
            throw new WebhookVerificationException(error.code(), error.getMessage());
        }
        try {
            return ApiClient.JSON.readValue(body, WebhookEvent.class);
        } catch (IOException error) {
            throw new WebhookVerificationException("malformed", "The delivery's body is not an event.");
        }
    }

    private static String header(Map<String, String> headers, String name) {
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(name)) {
                return entry.getValue();
            }
        }
        throw new WebhookVerificationException("malformed", "The delivery has no " + name + " header.");
    }
}
