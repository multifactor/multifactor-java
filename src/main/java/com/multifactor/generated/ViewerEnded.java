// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ViewerEnded {
    /**
     * The session's id.
     */
    @JsonProperty("session")
    public String session;

    @JsonProperty("views_ended_at")
    public String viewsEndedAt;

    /** Sets {@code session}. */
    public ViewerEnded session(String value) {
        this.session = value;
        return this;
    }

    /** Sets {@code views_ended_at}. */
    public ViewerEnded viewsEndedAt(String value) {
        this.viewsEndedAt = value;
        return this;
    }
}
