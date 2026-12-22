// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * One person's account on one service, shared with the app. Nothing else about the person.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Account {
    /**
     * The account's id.
     */
    @JsonProperty("id")
    public String id;

    @JsonProperty("service")
    public AccountService service;

    /**
     * The masked sign-in name.
     */
    @JsonProperty("identifier")
    public String identifier;

    /**
     * The access the app may use now: the person's, or a lower one the app set.
     */
    @JsonProperty("access")
    public String access;

    @JsonProperty("custom")
    public Custom custom;

    /**
     * When the share ends: the earlier of the person's end and the app's, or null for none.
     */
    @JsonProperty("expires_at")
    public String expiresAt;

    /**
     * `working`; `needs_repair`, when its sign-in stopped working; `archived`, while the person keeps it archived; `ended`, at its end date; `stopped`, when sharing was stopped.
     */
    @JsonProperty("status")
    public String status;

    /**
     * Why it ended or was stopped; null otherwise.
     */
    @JsonProperty("reason")
    public String reason;

    /**
     * The portal that connected it.
     */
    @JsonProperty("portal")
    public String portal;

    @JsonProperty("connected_at")
    public String connectedAt;

    /**
     * The connecting portal's random value, from which the SDK derives the halves again.
     */
    @JsonProperty("n")
    public String n;

    @JsonProperty("share_key")
    public Locked shareKey;

    /**
     * The version of the app's secret the halves came from.
     */
    @JsonProperty("secret_version")
    public Long secretVersion;

    /** Sets {@code id}. */
    public Account id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code service}. */
    public Account service(AccountService value) {
        this.service = value;
        return this;
    }

    /** Sets {@code identifier}. */
    public Account identifier(String value) {
        this.identifier = value;
        return this;
    }

    /** Sets {@code access}. */
    public Account access(String value) {
        this.access = value;
        return this;
    }

    /** Sets {@code custom}. */
    public Account custom(Custom value) {
        this.custom = value;
        return this;
    }

    /** Sets {@code expires_at}. */
    public Account expiresAt(String value) {
        this.expiresAt = value;
        return this;
    }

    /** Sets {@code status}. */
    public Account status(String value) {
        this.status = value;
        return this;
    }

    /** Sets {@code reason}. */
    public Account reason(String value) {
        this.reason = value;
        return this;
    }

    /** Sets {@code portal}. */
    public Account portal(String value) {
        this.portal = value;
        return this;
    }

    /** Sets {@code connected_at}. */
    public Account connectedAt(String value) {
        this.connectedAt = value;
        return this;
    }

    /** Sets {@code n}. */
    public Account n(String value) {
        this.n = value;
        return this;
    }

    /** Sets {@code share_key}. */
    public Account shareKey(Locked value) {
        this.shareKey = value;
        return this;
    }

    /** Sets {@code secret_version}. */
    public Account secretVersion(Long value) {
        this.secretVersion = value;
        return this;
    }
}
