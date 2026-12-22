// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SecretLocksLock {
    @JsonProperty("version")
    public Long version;

    /**
     * That version of the app's secret, locked to this key's kept half.
     */
    @JsonProperty("lock")
    public Locked lock;

    /** Sets {@code version}. */
    public SecretLocksLock version(Long value) {
        this.version = value;
        return this;
    }

    /** Sets {@code lock}. */
    public SecretLocksLock lock(Locked value) {
        this.lock = value;
        return this;
    }
}
