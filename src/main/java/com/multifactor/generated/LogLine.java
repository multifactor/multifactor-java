// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/**
 * One thing the agent did.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class LogLine {
    /**
     * Its number, from 1.
     */
    @JsonProperty("line")
    public Long line;

    @JsonProperty("at")
    public String at;

    /**
     * What happened, as a sentence.
     */
    @JsonProperty("text")
    public String text;

    @JsonProperty("outcome")
    public String outcome;

    /**
     * Why it was blocked, or why the session ended.
     */
    @JsonProperty("reason")
    public String reason;

    @JsonProperty("level")
    public String level;

    /**
     * The requests behind it. Never a cookie, a header, or a query.
     */
    @JsonProperty("requests")
    public List<LogLineRequest> requests;

    /** Sets {@code line}. */
    public LogLine line(Long value) {
        this.line = value;
        return this;
    }

    /** Sets {@code at}. */
    public LogLine at(String value) {
        this.at = value;
        return this;
    }

    /** Sets {@code text}. */
    public LogLine text(String value) {
        this.text = value;
        return this;
    }

    /** Sets {@code outcome}. */
    public LogLine outcome(String value) {
        this.outcome = value;
        return this;
    }

    /** Sets {@code reason}. */
    public LogLine reason(String value) {
        this.reason = value;
        return this;
    }

    /** Sets {@code level}. */
    public LogLine level(String value) {
        this.level = value;
        return this;
    }

    /** Sets {@code requests}. */
    public LogLine requests(List<LogLineRequest> value) {
        this.requests = value;
        return this;
    }
}
