// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * Where the app's events are sent. Up to five; `https` only. Its secret is never in this answer.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebhookEndpointWithSecret extends WebhookEndpoint {
    /**
     * The endpoint's new secret, `whsec_…`. Answered once.
     */
    @JsonProperty("secret")
    public String secret;

    /** Sets {@code secret}. */
    public WebhookEndpointWithSecret secret(String value) {
        this.secret = value;
        return this;
    }
}
