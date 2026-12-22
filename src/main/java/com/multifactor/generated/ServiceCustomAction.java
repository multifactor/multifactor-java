// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServiceCustomAction {
    @JsonProperty("id")
    public String id;

    @JsonProperty("name")
    public String name;

    /** Sets {@code id}. */
    public ServiceCustomAction id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code name}. */
    public ServiceCustomAction name(String value) {
        this.name = value;
        return this;
    }
}
