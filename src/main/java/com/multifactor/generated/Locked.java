// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * The share's key, locked with the portal's two halves. Only the SDK, with the app's secret, opens it.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Locked {
    /**
     * The method. Today always `mf.v1.aes256gcm`.
     */
    @JsonProperty("m")
    public String m;

    /**
     * The IV, base64url.
     */
    @JsonProperty("iv")
    public String iv;

    /**
     * The ciphertext and its tag, base64url.
     */
    @JsonProperty("ct")
    public String ct;

    /** Sets {@code m}. */
    public Locked m(String value) {
        this.m = value;
        return this;
    }

    /** Sets {@code iv}. */
    public Locked iv(String value) {
        this.iv = value;
        return this;
    }

    /** Sets {@code ct}. */
    public Locked ct(String value) {
        this.ct = value;
        return this;
    }
}
