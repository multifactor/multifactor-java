// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * Where the app's events are sent. Up to five; `https` only. Its secret is never in this answer.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebhookEndpoint {
    /**
     * The webhook endpoint's id.
     */
    @JsonProperty("id")
    public String id;

    @JsonProperty("url")
    public String url;

    /**
     * `all` (the default), or a list of kinds.
     */
    @JsonProperty("events")
    public Object events;

    /**
     * False once switched off after five days of only failures.
     */
    @JsonProperty("enabled")
    public Boolean enabled;

    @JsonProperty("failing_since")
    public String failingSince;

    @JsonProperty("created_at")
    public String createdAt;

    /** Sets {@code id}. */
    public WebhookEndpoint id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code url}. */
    public WebhookEndpoint url(String value) {
        this.url = value;
        return this;
    }

    /** Sets {@code events}. */
    public WebhookEndpoint events(Object value) {
        this.events = value;
        return this;
    }

    /** Sets {@code enabled}. */
    public WebhookEndpoint enabled(Boolean value) {
        this.enabled = value;
        return this;
    }

    /** Sets {@code failing_since}. */
    public WebhookEndpoint failingSince(String value) {
        this.failingSince = value;
        return this;
    }

    /** Sets {@code created_at}. */
    public WebhookEndpoint createdAt(String value) {
        this.createdAt = value;
        return this;
    }
}
