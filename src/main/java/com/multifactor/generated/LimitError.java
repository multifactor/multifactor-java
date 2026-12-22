// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * The error of a 402 or a 429: the one shape, with which limit was reached, the count now, the number allowed, and when it starts again.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class LimitError {
    @JsonProperty("error")
    public LimitErrorError error;

    /** Sets {@code error}. */
    public LimitError error(LimitErrorError value) {
        this.error = value;
        return this;
    }
}
