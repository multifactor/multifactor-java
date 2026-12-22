// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.multifactor.ApiClient;
import com.multifactor.Page;
import com.multifactor.RequestOptions;

/** The calls of {@code webhookDeliveries}. */
public class WebhookDeliveriesResource {
    protected final ApiClient api;

    public WebhookDeliveriesResource(ApiClient api) {
        this.api = api;
    }

    /**
     * List deliveries
     *
     * Where events went, what came back, and their tries, newest first.
     */
    public Page<WebhookDelivery> list(WebhookDeliveriesListParams params) {
        return list(params, null);
    }

    /**
     * List deliveries
     *
     * Where events went, what came back, and their tries, newest first.
     */
    public Page<WebhookDelivery> list(WebhookDeliveriesListParams params, RequestOptions options) {
        return api.list(new ApiClient.RequestSpec("GET", "/v1/webhook_deliveries", params == null ? null : params.query(), null, false), options, WebhookDelivery.class);
    }

    /**
     * Get a delivery
     *
     * One delivery: where it went, what we sent, what came back, and its tries.
     */
    public WebhookDelivery get(String deliveryId) {
        return get(deliveryId, null);
    }

    /**
     * Get a delivery
     *
     * One delivery: where it went, what we sent, what came back, and its tries.
     */
    public WebhookDelivery get(String deliveryId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("GET", "/v1/webhook_deliveries/" + ApiClient.segment(deliveryId), null, null, false), options, WebhookDelivery.class);
    }
}
