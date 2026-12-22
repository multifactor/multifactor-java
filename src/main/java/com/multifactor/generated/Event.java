// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * A thin event: its id, its kind, when, and the id of what it is about. Ask the API for the thing as it is now.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Event {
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

    /**
     * The portal's id.
     */
    @JsonProperty("portal")
    public String portal;

    /**
     * The session's id.
     */
    @JsonProperty("session")
    public String session;

    /**
     * The app's id.
     */
    @JsonProperty("app")
    public String app;

    /**
     * Why, on the events that end something: `account.disconnected`, `session.ended`, and `portal.abandoned`.
     */
    @JsonProperty("reason")
    public String reason;

    /** Sets {@code id}. */
    public Event id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code event}. */
    public Event event(String value) {
        this.event = value;
        return this;
    }

    /** Sets {@code at}. */
    public Event at(String value) {
        this.at = value;
        return this;
    }

    /** Sets {@code account}. */
    public Event account(String value) {
        this.account = value;
        return this;
    }

    /** Sets {@code portal}. */
    public Event portal(String value) {
        this.portal = value;
        return this;
    }

    /** Sets {@code session}. */
    public Event session(String value) {
        this.session = value;
        return this;
    }

    /** Sets {@code app}. */
    public Event app(String value) {
        this.app = value;
        return this;
    }

    /** Sets {@code reason}. */
    public Event reason(String value) {
        this.reason = value;
        return this;
    }
}
