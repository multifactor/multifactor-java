// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * Where it has Custom: its groups and actions, by their lasting ids. Null where it has no Custom.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServiceCustom {
    @JsonProperty("groups")
    public List<ServiceCustomGroup> groups;

    @JsonProperty("actions")
    public List<ServiceCustomAction> actions;

    /** Sets {@code groups}. */
    public ServiceCustom groups(List<ServiceCustomGroup> value) {
        this.groups = value;
        return this;
    }

    /** Sets {@code actions}. */
    public ServiceCustom actions(List<ServiceCustomAction> value) {
        this.actions = value;
        return this;
    }
}
