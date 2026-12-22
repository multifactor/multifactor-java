// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateAccount {
    /**
     * A lower level the service has. More access is a `change` portal.
     */
    @JsonProperty("access")
    public String access;

    @JsonProperty("custom")
    public UpdateAccountCustom custom;

    /**
     * An earlier end. A later one is a `change` portal.
     */
    @JsonProperty("expires_at")
    public String expiresAt;

    /** Sets {@code access}. */
    public UpdateAccount access(String value) {
        this.access = value;
        return this;
    }

    /** Sets {@code custom}. */
    public UpdateAccount custom(UpdateAccountCustom value) {
        this.custom = value;
        return this;
    }

    /** Sets {@code expires_at}. */
    public UpdateAccount expiresAt(String value) {
        this.expiresAt = value;
        return this;
    }
}
