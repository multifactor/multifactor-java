// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebhookEndpointList {
    @JsonProperty("data")
    public List<WebhookEndpoint> data;

    /**
     * Pass it as `cursor` for the next page; null on the last.
     */
    @JsonProperty("next_cursor")
    public String nextCursor;

    /** Sets {@code data}. */
    public WebhookEndpointList data(List<WebhookEndpoint> value) {
        this.data = value;
        return this;
    }

    /** Sets {@code next_cursor}. */
    public WebhookEndpointList nextCursor(String value) {
        this.nextCursor = value;
        return this;
    }
}
