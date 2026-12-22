// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SendEvent {
    /**
     * Where to send it.
     */
    @JsonProperty("endpoint")
    public String endpoint;

    /** Sets {@code endpoint}. */
    public SendEvent endpoint(String value) {
        this.endpoint = value;
        return this;
    }
}
