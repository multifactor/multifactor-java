// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.multifactor.ApiClient;
import com.multifactor.Page;
import com.multifactor.RequestOptions;

/** The calls of {@code events}. */
public class EventsResource {
    protected final ApiClient api;

    public EventsResource(ApiClient api) {
        this.api = api;
    }

    /**
     * List events
     *
     * The app's events of the last 30 days, newest first.
     */
    public Page<Event> list(EventsListParams params) {
        return list(params, null);
    }

    /**
     * List events
     *
     * The app's events of the last 30 days, newest first.
     */
    public Page<Event> list(EventsListParams params, RequestOptions options) {
        return api.list(new ApiClient.RequestSpec("GET", "/v1/events", params == null ? null : params.query(), null, false), options, Event.class);
    }

    /**
     * Get an event
     *
     * One event of the last 30 days.
     */
    public Event get(String eventId) {
        return get(eventId, null);
    }

    /**
     * Get an event
     *
     * One event of the last 30 days.
     */
    public Event get(String eventId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("GET", "/v1/events/" + ApiClient.segment(eventId), null, null, false), options, Event.class);
    }

    /**
     * Send an event again
     *
     * Send an event of the last 30 days to one endpoint again. It keeps its id.
     */
    public WebhookDelivery send(String eventId, SendEvent body) {
        return send(eventId, body, null);
    }

    /**
     * Send an event again
     *
     * Send an event of the last 30 days to one endpoint again. It keeps its id.
     */
    public WebhookDelivery send(String eventId, SendEvent body, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/events/" + ApiClient.segment(eventId) + "/send", null, body, true), options, WebhookDelivery.class);
    }
}
