// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;

/** Every call of the API, and how to make it through its generated method. */
public final class Calls {
    private Calls() {}

    /** One call: its name, its route, and the generated method that makes it. */
    public record Call(String operationId, String httpMethod, String route, List<String> pathParams, BiConsumer<MultifactorBase, Function<String, String>> invoke) {}

    public static final List<Call> ALL = List.of(
        new Call("services.list", "GET", "/v1/services", List.of(), (base, ids) -> base.services.list(new ServicesListParams())),
        new Call("services.get", "GET", "/v1/services/{service_id}", List.of("service_id"), (base, ids) -> base.services.get(ids.apply("service_id"))),
        new Call("portals.create", "POST", "/v1/portals", List.of(), (base, ids) -> base.portals.create(new CreatePortal())),
        new Call("portals.get", "GET", "/v1/portals/{portal_id}", List.of("portal_id"), (base, ids) -> base.portals.get(ids.apply("portal_id"))),
        new Call("portals.cancel", "POST", "/v1/portals/{portal_id}/cancel", List.of("portal_id"), (base, ids) -> base.portals.cancel(ids.apply("portal_id"))),
        new Call("portals.confirm", "POST", "/v1/portals/{portal_id}/confirm", List.of("portal_id"), (base, ids) -> base.portals.confirm(ids.apply("portal_id"), new ConfirmPortal())),
        new Call("accounts.list", "GET", "/v1/accounts", List.of(), (base, ids) -> base.accounts.list(new AccountsListParams())),
        new Call("accounts.get", "GET", "/v1/accounts/{account_id}", List.of("account_id"), (base, ids) -> base.accounts.get(ids.apply("account_id"))),
        new Call("accounts.update", "PATCH", "/v1/accounts/{account_id}", List.of("account_id"), (base, ids) -> base.accounts.update(ids.apply("account_id"), new UpdateAccount())),
        new Call("accounts.disconnect", "POST", "/v1/accounts/{account_id}/disconnect", List.of("account_id"), (base, ids) -> base.accounts.disconnect(ids.apply("account_id"))),
        new Call("accounts.secretLocks", "GET", "/v1/secret_locks", List.of(), (base, ids) -> base.accounts.secretLocks()),
        new Call("sessions.list", "GET", "/v1/sessions", List.of(), (base, ids) -> base.sessions.list(new SessionsListParams())),
        new Call("sessions.start", "POST", "/v1/sessions", List.of(), (base, ids) -> base.sessions.start(new StartSession())),
        new Call("sessions.get", "GET", "/v1/sessions/{session_id}", List.of("session_id"), (base, ids) -> base.sessions.get(ids.apply("session_id"))),
        new Call("sessions.end", "POST", "/v1/sessions/{session_id}/end", List.of("session_id"), (base, ids) -> base.sessions.end(ids.apply("session_id"))),
        new Call("sessions.log", "GET", "/v1/sessions/{session_id}/log", List.of("session_id"), (base, ids) -> base.sessions.log(ids.apply("session_id"), new SessionsLogParams())),
        new Call("sessions.viewerTokens.create", "POST", "/v1/sessions/{session_id}/viewer_tokens", List.of("session_id"), (base, ids) -> base.sessions.viewerTokens.create(ids.apply("session_id"))),
        new Call("sessions.viewers.end", "POST", "/v1/sessions/{session_id}/viewers/end", List.of("session_id"), (base, ids) -> base.sessions.viewers.end(ids.apply("session_id"))),
        new Call("webhookEndpoints.list", "GET", "/v1/webhook_endpoints", List.of(), (base, ids) -> base.webhookEndpoints.list(new WebhookEndpointsListParams())),
        new Call("webhookEndpoints.create", "POST", "/v1/webhook_endpoints", List.of(), (base, ids) -> base.webhookEndpoints.create(new CreateWebhookEndpoint())),
        new Call("webhookEndpoints.get", "GET", "/v1/webhook_endpoints/{endpoint_id}", List.of("endpoint_id"), (base, ids) -> base.webhookEndpoints.get(ids.apply("endpoint_id"))),
        new Call("webhookEndpoints.update", "PATCH", "/v1/webhook_endpoints/{endpoint_id}", List.of("endpoint_id"), (base, ids) -> base.webhookEndpoints.update(ids.apply("endpoint_id"), new UpdateWebhookEndpoint())),
        new Call("webhookEndpoints.delete", "DELETE", "/v1/webhook_endpoints/{endpoint_id}", List.of("endpoint_id"), (base, ids) -> base.webhookEndpoints.delete(ids.apply("endpoint_id"))),
        new Call("webhookEndpoints.rollSecret", "POST", "/v1/webhook_endpoints/{endpoint_id}/roll_secret", List.of("endpoint_id"), (base, ids) -> base.webhookEndpoints.rollSecret(ids.apply("endpoint_id"))),
        new Call("webhookEndpoints.getSecret", "GET", "/v1/webhook_endpoints/{endpoint_id}/secret", List.of("endpoint_id"), (base, ids) -> base.webhookEndpoints.getSecret(ids.apply("endpoint_id"))),
        new Call("webhookEndpoints.test", "POST", "/v1/webhook_endpoints/{endpoint_id}/test", List.of("endpoint_id"), (base, ids) -> base.webhookEndpoints.test(ids.apply("endpoint_id"))),
        new Call("webhookDeliveries.list", "GET", "/v1/webhook_deliveries", List.of(), (base, ids) -> base.webhookDeliveries.list(new WebhookDeliveriesListParams())),
        new Call("webhookDeliveries.get", "GET", "/v1/webhook_deliveries/{delivery_id}", List.of("delivery_id"), (base, ids) -> base.webhookDeliveries.get(ids.apply("delivery_id"))),
        new Call("events.list", "GET", "/v1/events", List.of(), (base, ids) -> base.events.list(new EventsListParams())),
        new Call("events.get", "GET", "/v1/events/{event_id}", List.of("event_id"), (base, ids) -> base.events.get(ids.apply("event_id"))),
        new Call("events.send", "POST", "/v1/events/{event_id}/send", List.of("event_id"), (base, ids) -> base.events.send(ids.apply("event_id"), new SendEvent())),
        new Call("usage.get", "GET", "/v1/usage", List.of(), (base, ids) -> base.usage.get())
    );
}
