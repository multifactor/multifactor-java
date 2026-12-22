// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebhookAccountNeedsRepair {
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
     * The account's id.
     */
    @JsonProperty("account")
    public String account;

    /** Sets {@code id}. */
    public WebhookAccountNeedsRepair id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code event}. */
    public WebhookAccountNeedsRepair event(String value) {
        this.event = value;
        return this;
    }

    /** Sets {@code at}. */
    public WebhookAccountNeedsRepair at(String value) {
        this.at = value;
        return this;
    }

    /** Sets {@code account}. */
    public WebhookAccountNeedsRepair account(String value) {
        this.account = value;
        return this;
    }
}
