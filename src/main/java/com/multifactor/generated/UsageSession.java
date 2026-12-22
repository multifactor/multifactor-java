// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsageSession {
    /**
     * Sessions running now, across the organization's apps.
     */
    @JsonProperty("used")
    public Long used;

    /**
     * What the plan allows, or `null` when it has no limit.
     */
    @JsonProperty("allowed")
    public Long allowed;

    /**
     * This app's part.
     */
    @JsonProperty("app")
    public Long app;

    /** Sets {@code used}. */
    public UsageSession used(Long value) {
        this.used = value;
        return this;
    }

    /** Sets {@code allowed}. */
    public UsageSession allowed(Long value) {
        this.allowed = value;
        return this;
    }

    /** Sets {@code app}. */
    public UsageSession app(Long value) {
        this.app = value;
        return this;
    }
}
