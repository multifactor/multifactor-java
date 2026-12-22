// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ViewerToken {
    /**
     * For one view of this session: spent on its first use, within 5 minutes.
     */
    @JsonProperty("token")
    public String token;

    @JsonProperty("expires_at")
    public String expiresAt;

    /** Sets {@code token}. */
    public ViewerToken token(String value) {
        this.token = value;
        return this;
    }

    /** Sets {@code expires_at}. */
    public ViewerToken expiresAt(String value) {
        this.expiresAt = value;
        return this;
    }
}
