// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ConfirmPortal {
    /**
     * The receipt the window added to the return link, base64url. Always in the body, never in an address.
     */
    @JsonProperty("receipt")
    public String receipt;

    /**
     * For `phone`: the one-time value the phone app made and kept, base64url.
     */
    @JsonProperty("app_value")
    public String appValue;

    /** Sets {@code receipt}. */
    public ConfirmPortal receipt(String value) {
        this.receipt = value;
        return this;
    }

    /** Sets {@code app_value}. */
    public ConfirmPortal appValue(String value) {
        this.appValue = value;
        return this;
    }
}
