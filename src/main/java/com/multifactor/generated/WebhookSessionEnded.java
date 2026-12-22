// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebhookSessionEnded {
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
     * The session's id.
     */
    @JsonProperty("session")
    public String session;

    /**
     * The account's id.
     */
    @JsonProperty("account")
    public String account;

    @JsonProperty("reason")
    public String reason;

    /** Sets {@code id}. */
    public WebhookSessionEnded id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code event}. */
    public WebhookSessionEnded event(String value) {
        this.event = value;
        return this;
    }

    /** Sets {@code at}. */
    public WebhookSessionEnded at(String value) {
        this.at = value;
        return this;
    }

    /** Sets {@code session}. */
    public WebhookSessionEnded session(String value) {
        this.session = value;
        return this;
    }

    /** Sets {@code account}. */
    public WebhookSessionEnded account(String value) {
        this.account = value;
        return this;
    }

    /** Sets {@code reason}. */
    public WebhookSessionEnded reason(String value) {
        this.reason = value;
        return this;
    }
}
