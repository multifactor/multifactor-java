// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * The session link, made by the SDK. Our API never receives the session's key.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class StartSessionLink {
    /**
     * The session link's id, the label of its address.
     */
    @JsonProperty("id")
    public String id;

    /**
     * The session key's verifier, in Parallax's link format.
     */
    @JsonProperty("verifier")
    public String verifier;

    /**
     * The share's key, locked with the session's key.
     */
    @JsonProperty("wrapped")
    public Locked wrapped;

    /** Sets {@code id}. */
    public StartSessionLink id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code verifier}. */
    public StartSessionLink verifier(String value) {
        this.verifier = value;
        return this;
    }

    /** Sets {@code wrapped}. */
    public StartSessionLink wrapped(Locked value) {
        this.wrapped = value;
        return this;
    }
}
