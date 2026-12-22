// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

/** An event a webhook endpoint receives (account.connected, account.access_changed, account.needs_repair, account.repaired, account.disconnected, portal.completed, portal.abandoned, session.started, session.ended, app.suspended, app.unsuspended, test). */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class WebhookEvent {
    @JsonProperty("id")
    public String id;

    @JsonProperty("event")
    public String event;

    @JsonProperty("at")
    public String at;

    @JsonProperty("account")
    public String account;

    @JsonProperty("reason")
    public String reason;

    @JsonProperty("portal")
    public String portal;

    @JsonProperty("session")
    public String session;

    @JsonProperty("app")
    public String app;
}
