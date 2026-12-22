// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class LimitErrorError {
    /**
     * What went wrong, for code to act on: one of `ErrorCode`.
     */
    @JsonProperty("code")
    public String code;

    /**
     * A sentence a person can read.
     */
    @JsonProperty("message")
    public String message;

    /**
     * The code's entry on the errors page.
     */
    @JsonProperty("docs_url")
    public String docsUrl;

    /**
     * Which limit.
     */
    @JsonProperty("limit")
    public String limit;

    /**
     * The count now.
     */
    @JsonProperty("used")
    public Long used;

    /**
     * The number allowed.
     */
    @JsonProperty("allowed")
    public Long allowed;

    /**
     * When it starts again; null when only an upgrade or a disconnected account frees it.
     */
    @JsonProperty("resets_at")
    public String resetsAt;

    /** Sets {@code code}. */
    public LimitErrorError code(String value) {
        this.code = value;
        return this;
    }

    /** Sets {@code message}. */
    public LimitErrorError message(String value) {
        this.message = value;
        return this;
    }

    /** Sets {@code docs_url}. */
    public LimitErrorError docsUrl(String value) {
        this.docsUrl = value;
        return this;
    }

    /** Sets {@code limit}. */
    public LimitErrorError limit(String value) {
        this.limit = value;
        return this;
    }

    /** Sets {@code used}. */
    public LimitErrorError used(Long value) {
        this.used = value;
        return this;
    }

    /** Sets {@code allowed}. */
    public LimitErrorError allowed(Long value) {
        this.allowed = value;
        return this;
    }

    /** Sets {@code resets_at}. */
    public LimitErrorError resetsAt(String value) {
        this.resetsAt = value;
        return this;
    }
}
