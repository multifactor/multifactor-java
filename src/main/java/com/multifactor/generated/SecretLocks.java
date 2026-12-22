// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * The app's secret, every version, each locked to the calling key's kept half. The SDK reads it and opens the versions it needs; our API cannot open them.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SecretLocks {
    /**
     * The app's id.
     */
    @JsonProperty("app")
    public String app;

    /**
     * The calling key's id, safe to show.
     */
    @JsonProperty("key")
    public String key;

    /**
     * The current version of the app's secret.
     */
    @JsonProperty("secret_version")
    public Long secretVersion;

    @JsonProperty("locks")
    public List<SecretLocksLock> locks;

    /** Sets {@code app}. */
    public SecretLocks app(String value) {
        this.app = value;
        return this;
    }

    /** Sets {@code key}. */
    public SecretLocks key(String value) {
        this.key = value;
        return this;
    }

    /** Sets {@code secret_version}. */
    public SecretLocks secretVersion(Long value) {
        this.secretVersion = value;
        return this;
    }

    /** Sets {@code locks}. */
    public SecretLocks locks(List<SecretLocksLock> value) {
        this.locks = value;
        return this;
    }
}
