// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebhookPortalAbandoned {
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
     * The portal's id.
     */
    @JsonProperty("portal")
    public String portal;

    @JsonProperty("reason")
    public String reason;

    /** Sets {@code id}. */
    public WebhookPortalAbandoned id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code event}. */
    public WebhookPortalAbandoned event(String value) {
        this.event = value;
        return this;
    }

    /** Sets {@code at}. */
    public WebhookPortalAbandoned at(String value) {
        this.at = value;
        return this;
    }

    /** Sets {@code portal}. */
    public WebhookPortalAbandoned portal(String value) {
        this.portal = value;
        return this;
    }

    /** Sets {@code reason}. */
    public WebhookPortalAbandoned reason(String value) {
        this.reason = value;
        return this;
    }
}
