// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * What Custom access allows: groups and actions by their lasting ids, as the service lists them.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Custom {
    /**
     * The ids of the service's groups of actions.
     */
    @JsonProperty("groups")
    public List<String> groups;

    /**
     * The ids of single actions, beside the groups.
     */
    @JsonProperty("actions")
    public List<String> actions;

    /** Sets {@code groups}. */
    public Custom groups(List<String> value) {
        this.groups = value;
        return this;
    }

    /** Sets {@code actions}. */
    public Custom actions(List<String> value) {
        this.actions = value;
        return this;
    }
}
