// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorError {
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
     * For `internal_error`: the request's id, for support.
     */
    @JsonProperty("request_id")
    public String requestId;

    /** Sets {@code code}. */
    public ErrorError code(String value) {
        this.code = value;
        return this;
    }

    /** Sets {@code message}. */
    public ErrorError message(String value) {
        this.message = value;
        return this;
    }

    /** Sets {@code docs_url}. */
    public ErrorError docsUrl(String value) {
        this.docsUrl = value;
        return this;
    }

    /** Sets {@code request_id}. */
    public ErrorError requestId(String value) {
        this.requestId = value;
        return this;
    }
}
