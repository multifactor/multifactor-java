// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * The stop in force, if any.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UsageStop {
    @JsonProperty("limit")
    public String limit;

    @JsonProperty("since")
    public String since;

    @JsonProperty("resets_at")
    public String resetsAt;

    /** Sets {@code limit}. */
    public UsageStop limit(String value) {
        this.limit = value;
        return this;
    }

    /** Sets {@code since}. */
    public UsageStop since(String value) {
        this.since = value;
        return this;
    }

    /** Sets {@code resets_at}. */
    public UsageStop resetsAt(String value) {
        this.resetsAt = value;
        return this;
    }
}
