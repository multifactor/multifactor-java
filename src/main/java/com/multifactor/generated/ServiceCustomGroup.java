// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServiceCustomGroup {
    @JsonProperty("id")
    public String id;

    @JsonProperty("name")
    public String name;

    /**
     * The ids of the actions in the group.
     */
    @JsonProperty("actions")
    public List<String> actions;

    /** Sets {@code id}. */
    public ServiceCustomGroup id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code name}. */
    public ServiceCustomGroup name(String value) {
        this.name = value;
        return this;
    }

    /** Sets {@code actions}. */
    public ServiceCustomGroup actions(List<String> value) {
        this.actions = value;
        return this;
    }
}
