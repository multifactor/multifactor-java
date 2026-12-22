// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * Proves that the start comes from the app: made by the SDK with the share's code key. Our API passes it on; it cannot make one.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class KeyedCode {
    /**
     * When the code was made, in whole seconds since 1970 (UTC).
     */
    @JsonProperty("at")
    public Long at;

    /**
     * 16 random bytes, base64url.
     */
    @JsonProperty("nonce")
    public String nonce;

    /**
     * HMAC-SHA-384 of the code's lines with the share's code key, base64url.
     */
    @JsonProperty("mac")
    public String mac;

    /** Sets {@code at}. */
    public KeyedCode at(Long value) {
        this.at = value;
        return this;
    }

    /** Sets {@code nonce}. */
    public KeyedCode nonce(String value) {
        this.nonce = value;
        return this;
    }

    /** Sets {@code mac}. */
    public KeyedCode mac(String value) {
        this.mac = value;
        return this;
    }
}
