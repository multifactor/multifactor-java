// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AccountService {
    /**
     * The service's id.
     */
    @JsonProperty("id")
    public String id;

    @JsonProperty("domain")
    public String domain;

    /** Sets {@code id}. */
    public AccountService id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code domain}. */
    public AccountService domain(String value) {
        this.domain = value;
        return this;
    }
}
