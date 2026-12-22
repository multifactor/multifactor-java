// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServiceList {
    @JsonProperty("data")
    public List<Service> data;

    /**
     * Pass it as `cursor` for the next page; null on the last.
     */
    @JsonProperty("next_cursor")
    public String nextCursor;

    /** Sets {@code data}. */
    public ServiceList data(List<Service> value) {
        this.data = value;
        return this;
    }

    /** Sets {@code next_cursor}. */
    public ServiceList nextCursor(String value) {
        this.nextCursor = value;
        return this;
    }
}
