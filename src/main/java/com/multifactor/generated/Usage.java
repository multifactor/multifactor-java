// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * The organization's plan and its three counts against it, counted across all of its apps, with this app's part.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Usage {
    /**
     * The organization's developer plan.
     */
    @JsonProperty("plan")
    public String plan;

    @JsonProperty("accounts")
    public UsageAccount accounts;

    @JsonProperty("bandwidth")
    public UsageBandwidth bandwidth;

    @JsonProperty("sessions")
    public UsageSession sessions;

    /**
     * The stop in force, if any.
     */
    @JsonProperty("stop")
    public UsageStop stop;

    /** Sets {@code plan}. */
    public Usage plan(String value) {
        this.plan = value;
        return this;
    }

    /** Sets {@code accounts}. */
    public Usage accounts(UsageAccount value) {
        this.accounts = value;
        return this;
    }

    /** Sets {@code bandwidth}. */
    public Usage bandwidth(UsageBandwidth value) {
        this.bandwidth = value;
        return this;
    }

    /** Sets {@code sessions}. */
    public Usage sessions(UsageSession value) {
        this.sessions = value;
        return this;
    }

    /** Sets {@code stop}. */
    public Usage stop(UsageStop value) {
        this.stop = value;
        return this;
    }
}
