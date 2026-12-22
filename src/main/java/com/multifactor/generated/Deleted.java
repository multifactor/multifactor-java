// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Deleted {
    @JsonProperty("id")
    public String id;

    @JsonProperty("deleted")
    public Boolean deleted;

    /** Sets {@code id}. */
    public Deleted id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code deleted}. */
    public Deleted deleted(Boolean value) {
        this.deleted = value;
        return this;
    }
}
