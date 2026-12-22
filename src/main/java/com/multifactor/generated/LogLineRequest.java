// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class LogLineRequest {
    @JsonProperty("method")
    public String method;

    /**
     * Without its query.
     */
    @JsonProperty("url")
    public String url;

    @JsonProperty("status")
    public Long status;

    /** Sets {@code method}. */
    public LogLineRequest method(String value) {
        this.method = value;
        return this;
    }

    /** Sets {@code url}. */
    public LogLineRequest url(String value) {
        this.url = value;
        return this;
    }

    /** Sets {@code status}. */
    public LogLineRequest status(Long value) {
        this.status = value;
        return this;
    }
}
