// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreatePortal {
    /**
     * `connect` a new account (the default), `repair` an account whose sign-in stopped working, or `change` an account to more access or a later end.
     */
    @JsonProperty("purpose")
    public String purpose;

    /**
     * For `connect`: the services the person may pick from, each a service's id or one of its domains. Leave it out for any service.
     */
    @JsonProperty("services")
    public List<String> services;

    /**
     * The access to ask for, a level every named service has. For `connect` and `change`.
     */
    @JsonProperty("access")
    public String access;

    @JsonProperty("custom")
    public CreatePortalCustom custom;

    /**
     * When the share ends. Leave it out for a share that lasts until it is stopped.
     */
    @JsonProperty("expires_at")
    public String expiresAt;

    /**
     * For `repair` and `change`: the account.
     */
    @JsonProperty("account")
    public String account;

    /**
     * `popup` from a listed page (the default); `phone` for a phone app, opened in the phone's own browser sheet; `page` where no popup can open, as a whole page from a form a listed page posts.
     */
    @JsonProperty("form")
    public String form;

    /**
     * For `phone` and `page`: one of the app's return links, exactly, where the window sends the person back.
     */
    @JsonProperty("return_url")
    public String returnUrl;

    /**
     * The portal's random 32 bytes, base64url, from which the SDK derived the halves. Not a secret.
     */
    @JsonProperty("n")
    public String n;

    /**
     * The half that goes through our API, base64url. The SDK makes it.
     */
    @JsonProperty("api_half")
    public String apiHalf;

    /**
     * For `phone` only: the page's half too, since a phone app has no page.
     */
    @JsonProperty("page_half")
    public String pageHalf;

    /**
     * For `phone` only: the SHA-384 of the one-time value the phone app made and keeps, base64url.
     */
    @JsonProperty("app_value_fingerprint")
    public String appValueFingerprint;

    /**
     * The version of the app's secret the halves came from: the current one.
     */
    @JsonProperty("secret_version")
    public Long secretVersion;

    /** Sets {@code purpose}. */
    public CreatePortal purpose(String value) {
        this.purpose = value;
        return this;
    }

    /** Sets {@code services}. */
    public CreatePortal services(List<String> value) {
        this.services = value;
        return this;
    }

    /** Sets {@code access}. */
    public CreatePortal access(String value) {
        this.access = value;
        return this;
    }

    /** Sets {@code custom}. */
    public CreatePortal custom(CreatePortalCustom value) {
        this.custom = value;
        return this;
    }

    /** Sets {@code expires_at}. */
    public CreatePortal expiresAt(String value) {
        this.expiresAt = value;
        return this;
    }

    /** Sets {@code account}. */
    public CreatePortal account(String value) {
        this.account = value;
        return this;
    }

    /** Sets {@code form}. */
    public CreatePortal form(String value) {
        this.form = value;
        return this;
    }

    /** Sets {@code return_url}. */
    public CreatePortal returnUrl(String value) {
        this.returnUrl = value;
        return this;
    }

    /** Sets {@code n}. */
    public CreatePortal n(String value) {
        this.n = value;
        return this;
    }

    /** Sets {@code api_half}. */
    public CreatePortal apiHalf(String value) {
        this.apiHalf = value;
        return this;
    }

    /** Sets {@code page_half}. */
    public CreatePortal pageHalf(String value) {
        this.pageHalf = value;
        return this;
    }

    /** Sets {@code app_value_fingerprint}. */
    public CreatePortal appValueFingerprint(String value) {
        this.appValueFingerprint = value;
        return this;
    }

    /** Sets {@code secret_version}. */
    public CreatePortal secretVersion(Long value) {
        this.secretVersion = value;
        return this;
    }
}
