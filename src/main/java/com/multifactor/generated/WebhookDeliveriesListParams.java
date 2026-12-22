// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** The query parameters of {@code webhookDeliveries.list}. */
public class WebhookDeliveriesListParams {
    /**
     * Only this endpoint's deliveries.
     */
    public String endpoint;

    /**
     * Only this event's deliveries.
     */
    public String event;

    /**
     * How many to answer, 1 to 100.
     */
    public Long limit;

    /**
     * The `next_cursor` of the page before, to read the next one.
     */
    public String cursor;

    public WebhookDeliveriesListParams endpoint(String value) {
        this.endpoint = value;
        return this;
    }

    public WebhookDeliveriesListParams event(String value) {
        this.event = value;
        return this;
    }

    public WebhookDeliveriesListParams limit(Long value) {
        this.limit = value;
        return this;
    }

    public WebhookDeliveriesListParams cursor(String value) {
        this.cursor = value;
        return this;
    }

    /** The parameters as the address's query. */
    public Map<String, Object> query() {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("endpoint", endpoint);
        query.put("event", event);
        query.put("limit", limit);
        query.put("cursor", cursor);
        return query;
    }

}
