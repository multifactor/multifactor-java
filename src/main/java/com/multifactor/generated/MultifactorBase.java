// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.multifactor.ApiClient;

/** Every call of the API, by resource. {@code Multifactor} adds what the SDK does by itself. */
public class MultifactorBase {
    /** The one version of all eight SDKs (sdks/VERSION). */
    public static final String VERSION = "1.0.2";

    protected final ApiClient api;
    public final ServicesResource services;
    public final PortalsResource portals;
    public final AccountsResource accounts;
    public final SessionsResource sessions;
    public final WebhookEndpointsResource webhookEndpoints;
    public final WebhookDeliveriesResource webhookDeliveries;
    public final EventsResource events;
    public final UsageResource usage;

    protected MultifactorBase(ApiClient api) {
        this.api = api;
        this.services = new ServicesResource(api);
        this.portals = new PortalsResource(api);
        this.accounts = new AccountsResource(api);
        this.sessions = new SessionsResource(api);
        this.webhookEndpoints = new WebhookEndpointsResource(api);
        this.webhookDeliveries = new WebhookDeliveriesResource(api);
        this.events = new EventsResource(api);
        this.usage = new UsageResource(api);
    }

    /** The client the calls go through. */
    public ApiClient client() {
        return api;
    }
}
