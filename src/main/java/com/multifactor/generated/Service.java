// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * A site Multifactor lists.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Service {
    /**
     * The service's id.
     */
    @JsonProperty("id")
    public String id;

    @JsonProperty("name")
    public String name;

    /**
     * Its domains; the first is the one people know it by.
     */
    @JsonProperty("domains")
    public List<String> domains;

    @JsonProperty("logo_url")
    public String logoUrl;

    /**
     * `full`: every level it lists works. `partial`: it works with Full access only, or with limits.
     */
    @JsonProperty("support")
    public String support;

    /**
     * The access levels it has. A portal may ask only for one of these.
     */
    @JsonProperty("access")
    public List<String> access;

    /**
     * How a person signs in to it.
     */
    @JsonProperty("sign_in_methods")
    public List<String> signInMethods;

    /**
     * Where it has Custom: its groups and actions, by their lasting ids. Null where it has no Custom.
     */
    @JsonProperty("custom")
    public ServiceCustom custom;

    /** Sets {@code id}. */
    public Service id(String value) {
        this.id = value;
        return this;
    }

    /** Sets {@code name}. */
    public Service name(String value) {
        this.name = value;
        return this;
    }

    /** Sets {@code domains}. */
    public Service domains(List<String> value) {
        this.domains = value;
        return this;
    }

    /** Sets {@code logo_url}. */
    public Service logoUrl(String value) {
        this.logoUrl = value;
        return this;
    }

    /** Sets {@code support}. */
    public Service support(String value) {
        this.support = value;
        return this;
    }

    /** Sets {@code access}. */
    public Service access(List<String> value) {
        this.access = value;
        return this;
    }

    /** Sets {@code sign_in_methods}. */
    public Service signInMethods(List<String> value) {
        this.signInMethods = value;
        return this;
    }

    /** Sets {@code custom}. */
    public Service custom(ServiceCustom value) {
        this.custom = value;
        return this;
    }
}
