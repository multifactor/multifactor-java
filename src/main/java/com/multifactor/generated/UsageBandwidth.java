// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsageBandwidth {
    /**
     * Bytes this month, across the organization's apps.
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

    /**
     * When the month turns, in UTC.
     */
    @JsonProperty("resets_at")
    public String resetsAt;

    /** Sets {@code used}. */
    public UsageBandwidth used(Long value) {
        this.used = value;
        return this;
    }

    /** Sets {@code allowed}. */
    public UsageBandwidth allowed(Long value) {
        this.allowed = value;
        return this;
    }

    /** Sets {@code app}. */
    public UsageBandwidth app(Long value) {
        this.app = value;
        return this;
    }

    /** Sets {@code resets_at}. */
    public UsageBandwidth resetsAt(String value) {
        this.resetsAt = value;
        return this;
    }
}
