// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebhookAppUnsuspended {
    /**
     * The event's id.
     */
    @JsonProperty("id")
    public String id;

    @JsonProperty("event")
    public String event;

    /**
     * When it happened, in UTC.
     */
    @JsonProperty("at")
    public String at;

    /**
     * The app's id.
     */
    @JsonProperty("app")
    public String app;

    /** Sets {@code id}. */
    public WebhookAppUnsuspended id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code event}. */
    public WebhookAppUnsuspended event(String value) {
        this.event = value;
        return this;
    }

    /** Sets {@code at}. */
    public WebhookAppUnsuspended at(String value) {
        this.at = value;
        return this;
    }

    /** Sets {@code app}. */
    public WebhookAppUnsuspended app(String value) {
        this.app = value;
        return this;
    }
}
