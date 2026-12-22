// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * Who claimed it: their network address and browser.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SessionClaimedBy {
    @JsonProperty("ip")
    public String ip;

    @JsonProperty("browser")
    public String browser;

    /** Sets {@code ip}. */
    public SessionClaimedBy ip(String value) {
        this.ip = value;
        return this;
    }

    /** Sets {@code browser}. */
    public SessionClaimedBy browser(String value) {
        this.browser = value;
        return this;
    }
}
