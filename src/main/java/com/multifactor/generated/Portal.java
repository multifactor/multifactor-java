// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * A request for one person to share one account with the app, repair it, or give it more access. It names no person.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Portal {
    /**
     * The portal's id.
     */
    @JsonProperty("id")
    public String id;

    /**
     * `connect` a new account (the default), `repair` an account whose sign-in stopped working, or `change` an account to more access or a later end.
     */
    @JsonProperty("purpose")
    public String purpose;

    /**
     * The services it allows; null for any service.
     */
    @JsonProperty("services")
    public List<String> services;

    @JsonProperty("access")
    public String access;

    @JsonProperty("custom")
    public Custom custom;

    /**
     * When the share it makes ends; null for none.
     */
    @JsonProperty("expires_at")
    public String expiresAt;

    /**
     * `popup` from a listed page (the default); `phone` for a phone app, opened in the phone's own browser sheet; `page` where no popup can open, as a whole page from a form a listed page posts.
     */
    @JsonProperty("form")
    public String form;

    /**
     * For `phone` and `page`: the address to open. Null for `popup`, which the SDK opens.
     */
    @JsonProperty("url")
    public String url;

    /**
     * Where the portal is.
     */
    @JsonProperty("status")
    public String status;

    /**
     * Why it did not complete; null otherwise.
     */
    @JsonProperty("reason")
    public String reason;

    /**
     * The account it made, repairs, or changes, once known; null until then.
     */
    @JsonProperty("account")
    public String account;

    /**
     * When an open portal ends by itself: an hour after it was made.
     */
    @JsonProperty("open_until")
    public String openUntil;

    @JsonProperty("created_at")
    public String createdAt;

    /** Sets {@code id}. */
    public Portal id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code purpose}. */
    public Portal purpose(String value) {
        this.purpose = value;
        return this;
    }

    /** Sets {@code services}. */
    public Portal services(List<String> value) {
        this.services = value;
        return this;
    }

    /** Sets {@code access}. */
    public Portal access(String value) {
        this.access = value;
        return this;
    }

    /** Sets {@code custom}. */
    public Portal custom(Custom value) {
        this.custom = value;
        return this;
    }

    /** Sets {@code expires_at}. */
    public Portal expiresAt(String value) {
        this.expiresAt = value;
        return this;
    }

    /** Sets {@code form}. */
    public Portal form(String value) {
        this.form = value;
        return this;
    }

    /** Sets {@code url}. */
    public Portal url(String value) {
        this.url = value;
        return this;
    }

    /** Sets {@code status}. */
    public Portal status(String value) {
        this.status = value;
        return this;
    }

    /** Sets {@code reason}. */
    public Portal reason(String value) {
        this.reason = value;
        return this;
    }

    /** Sets {@code account}. */
    public Portal account(String value) {
        this.account = value;
        return this;
    }

    /** Sets {@code open_until}. */
    public Portal openUntil(String value) {
        this.openUntil = value;
        return this;
    }

    /** Sets {@code created_at}. */
    public Portal createdAt(String value) {
        this.createdAt = value;
        return this;
    }
}
