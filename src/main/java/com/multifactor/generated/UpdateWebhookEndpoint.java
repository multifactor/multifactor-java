// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class UpdateWebhookEndpoint {
    @JsonProperty("url")
    public String url;

    /**
     * `all` (the default), or a list of kinds.
     */
    @JsonProperty("events")
    public Object events;

    /**
     * `true` turns a switched-off endpoint on again.
     */
    @JsonProperty("enabled")
    public Boolean enabled;

    /** Sets {@code url}. */
    public UpdateWebhookEndpoint url(String value) {
        this.url = value;
        return this;
    }

    /** Sets {@code events}. */
    public UpdateWebhookEndpoint events(Object value) {
        this.events = value;
        return this;
    }

    /** Sets {@code enabled}. */
    public UpdateWebhookEndpoint enabled(Boolean value) {
        this.enabled = value;
        return this;
    }
}
