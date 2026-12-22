// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * One event sent to one endpoint.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebhookDelivery {
    /**
     * The delivery's id.
     */
    @JsonProperty("id")
    public String id;

    /**
     * The event's id.
     */
    @JsonProperty("event")
    public String event;

    /**
     * The webhook endpoint's id.
     */
    @JsonProperty("endpoint")
    public String endpoint;

    /**
     * Where it went.
     */
    @JsonProperty("url")
    public String url;

    /**
     * What we sent.
     */
    @JsonProperty("request_body")
    public String requestBody;

    @JsonProperty("status")
    public String status;

    /**
     * Its tries so far, up to ten.
     */
    @JsonProperty("attempts")
    public Long attempts;

    /**
     * The last try's answer code; null when none came.
     */
    @JsonProperty("response_status")
    public Long responseStatus;

    /**
     * The first 1,024 bytes of the last try's answer.
     */
    @JsonProperty("response_body")
    public String responseBody;

    @JsonProperty("last_attempt_at")
    public String lastAttemptAt;

    @JsonProperty("next_attempt_at")
    public String nextAttemptAt;

    @JsonProperty("delivered_at")
    public String deliveredAt;

    @JsonProperty("created_at")
    public String createdAt;

    /** Sets {@code id}. */
    public WebhookDelivery id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code event}. */
    public WebhookDelivery event(String value) {
        this.event = value;
        return this;
    }

    /** Sets {@code endpoint}. */
    public WebhookDelivery endpoint(String value) {
        this.endpoint = value;
        return this;
    }

    /** Sets {@code url}. */
    public WebhookDelivery url(String value) {
        this.url = value;
        return this;
    }

    /** Sets {@code request_body}. */
    public WebhookDelivery requestBody(String value) {
        this.requestBody = value;
        return this;
    }

    /** Sets {@code status}. */
    public WebhookDelivery status(String value) {
        this.status = value;
        return this;
    }

    /** Sets {@code attempts}. */
    public WebhookDelivery attempts(Long value) {
        this.attempts = value;
        return this;
    }

    /** Sets {@code response_status}. */
    public WebhookDelivery responseStatus(Long value) {
        this.responseStatus = value;
        return this;
    }

    /** Sets {@code response_body}. */
    public WebhookDelivery responseBody(String value) {
        this.responseBody = value;
        return this;
    }

    /** Sets {@code last_attempt_at}. */
    public WebhookDelivery lastAttemptAt(String value) {
        this.lastAttemptAt = value;
        return this;
    }

    /** Sets {@code next_attempt_at}. */
    public WebhookDelivery nextAttemptAt(String value) {
        this.nextAttemptAt = value;
        return this;
    }

    /** Sets {@code delivered_at}. */
    public WebhookDelivery deliveredAt(String value) {
        this.deliveredAt = value;
        return this;
    }

    /** Sets {@code created_at}. */
    public WebhookDelivery createdAt(String value) {
        this.createdAt = value;
        return this;
    }
}
