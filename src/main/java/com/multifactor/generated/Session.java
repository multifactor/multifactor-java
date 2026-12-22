// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * One run of the app's agent on one account, one visit long.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Session {
    /**
     * The session's id.
     */
    @JsonProperty("id")
    public String id;

    /**
     * The account's id.
     */
    @JsonProperty("account")
    public String account;

    /**
     * `waiting` to be claimed, `live`, or `ended`.
     */
    @JsonProperty("status")
    public String status;

    /**
     * The session's own address. It opens once, for one browser, with its key.
     */
    @JsonProperty("address")
    public String address;

    /**
     * `browser` (the default): entered by a cookie or a typed key, with a live view and a replay. `header`: for a tool that keeps no cookies, entered by a request header, with no live view and no replay.
     */
    @JsonProperty("mode")
    public String mode;

    @JsonProperty("created_at")
    public String createdAt;

    /**
     * When it was claimed and went live.
     */
    @JsonProperty("started_at")
    public String startedAt;

    @JsonProperty("ended_at")
    public String endedAt;

    /**
     * Why it ended; null until it ends.
     */
    @JsonProperty("ended_reason")
    public String endedReason;

    /**
     * When it ends if nothing ends it first.
     */
    @JsonProperty("expires_at")
    public String expiresAt;

    /**
     * Actions the agent took.
     */
    @JsonProperty("actions")
    public Long actions;

    /**
     * Actions that were blocked.
     */
    @JsonProperty("blocked")
    public Long blocked;

    /**
     * Who claimed it: their network address and browser.
     */
    @JsonProperty("claimed_by")
    public SessionClaimedBy claimedBy;

    /** Sets {@code id}. */
    public Session id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code account}. */
    public Session account(String value) {
        this.account = value;
        return this;
    }

    /** Sets {@code status}. */
    public Session status(String value) {
        this.status = value;
        return this;
    }

    /** Sets {@code address}. */
    public Session address(String value) {
        this.address = value;
        return this;
    }

    /** Sets {@code mode}. */
    public Session mode(String value) {
        this.mode = value;
        return this;
    }

    /** Sets {@code created_at}. */
    public Session createdAt(String value) {
        this.createdAt = value;
        return this;
    }

    /** Sets {@code started_at}. */
    public Session startedAt(String value) {
        this.startedAt = value;
        return this;
    }

    /** Sets {@code ended_at}. */
    public Session endedAt(String value) {
        this.endedAt = value;
        return this;
    }

    /** Sets {@code ended_reason}. */
    public Session endedReason(String value) {
        this.endedReason = value;
        return this;
    }

    /** Sets {@code expires_at}. */
    public Session expiresAt(String value) {
        this.expiresAt = value;
        return this;
    }

    /** Sets {@code actions}. */
    public Session actions(Long value) {
        this.actions = value;
        return this;
    }

    /** Sets {@code blocked}. */
    public Session blocked(Long value) {
        this.blocked = value;
        return this;
    }

    /** Sets {@code claimed_by}. */
    public Session claimedBy(SessionClaimedBy value) {
        this.claimedBy = value;
        return this;
    }
}
