// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class StartSession {
    /**
     * The account to use.
     */
    @JsonProperty("account")
    public String account;

    /**
     * Less access than the account allows, for this session only.
     */
    @JsonProperty("access")
    public String access;

    @JsonProperty("custom")
    public StartSessionCustom custom;

    /**
     * How long it may last, such as `30m` or `2h`: one hour if left out, 24 hours at most, and never past the share's end.
     */
    @JsonProperty("expires_in")
    public String expiresIn;

    /**
     * `browser` (the default): entered by a cookie or a typed key, with a live view and a replay. `header`: for a tool that keeps no cookies, entered by a request header, with no live view and no replay.
     */
    @JsonProperty("mode")
    public String mode;

    /**
     * The session link, made by the SDK. Our API never receives the session's key.
     */
    @JsonProperty("link")
    public StartSessionLink link;

    @JsonProperty("code")
    public KeyedCode code;

    /**
     * The current version of the app's secret.
     */
    @JsonProperty("secret_version")
    public Long secretVersion;

    /**
     * The current secret's start token, base64url.
     */
    @JsonProperty("start_token")
    public String startToken;

    /** Sets {@code account}. */
    public StartSession account(String value) {
        this.account = value;
        return this;
    }

    /** Sets {@code access}. */
    public StartSession access(String value) {
        this.access = value;
        return this;
    }

    /** Sets {@code custom}. */
    public StartSession custom(StartSessionCustom value) {
        this.custom = value;
        return this;
    }

    /** Sets {@code expires_in}. */
    public StartSession expiresIn(String value) {
        this.expiresIn = value;
        return this;
    }

    /** Sets {@code mode}. */
    public StartSession mode(String value) {
        this.mode = value;
        return this;
    }

    /** Sets {@code link}. */
    public StartSession link(StartSessionLink value) {
        this.link = value;
        return this;
    }

    /** Sets {@code code}. */
    public StartSession code(KeyedCode value) {
        this.code = value;
        return this;
    }

    /** Sets {@code secret_version}. */
    public StartSession secretVersion(Long value) {
        this.secretVersion = value;
        return this;
    }

    /** Sets {@code start_token}. */
    public StartSession startToken(String value) {
        this.startToken = value;
        return this;
    }
}
