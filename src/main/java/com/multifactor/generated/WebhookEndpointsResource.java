// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.multifactor.ApiClient;
import com.multifactor.Page;
import com.multifactor.RequestOptions;

/** The calls of {@code webhookEndpoints}. */
public class WebhookEndpointsResource {
    protected final ApiClient api;

    public WebhookEndpointsResource(ApiClient api) {
        this.api = api;
    }

    /**
     * List webhook endpoints
     *
     * The app's endpoints, up to five.
     */
    public Page<WebhookEndpoint> list(WebhookEndpointsListParams params) {
        return list(params, null);
    }

    /**
     * List webhook endpoints
     *
     * The app's endpoints, up to five.
     */
    public Page<WebhookEndpoint> list(WebhookEndpointsListParams params, RequestOptions options) {
        return api.list(new ApiClient.RequestSpec("GET", "/v1/webhook_endpoints", params == null ? null : params.query(), null, false), options, WebhookEndpoint.class);
    }

    /**
     * Add a webhook endpoint
     *
     * Add an endpoint: an `https` address that is not a private network's, and its choice of events (all eleven by default). It answers the endpoint's new secret once.
     */
    public WebhookEndpointWithSecret create(CreateWebhookEndpoint body) {
        return create(body, null);
    }

    /**
     * Add a webhook endpoint
     *
     * Add an endpoint: an `https` address that is not a private network's, and its choice of events (all eleven by default). It answers the endpoint's new secret once.
     */
    public WebhookEndpointWithSecret create(CreateWebhookEndpoint body, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/webhook_endpoints", null, body, true), options, WebhookEndpointWithSecret.class);
    }

    /**
     * Get a webhook endpoint
     *
     * One endpoint, and whether it is failing.
     */
    public WebhookEndpoint get(String endpointId) {
        return get(endpointId, null);
    }

    /**
     * Get a webhook endpoint
     *
     * One endpoint, and whether it is failing.
     */
    public WebhookEndpoint get(String endpointId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("GET", "/v1/webhook_endpoints/" + ApiClient.segment(endpointId), null, null, false), options, WebhookEndpoint.class);
    }

    /**
     * Update a webhook endpoint
     *
     * Change its address or its events, or turn a switched-off endpoint on again. A change takes effect at once.
     */
    public WebhookEndpoint update(String endpointId, UpdateWebhookEndpoint body) {
        return update(endpointId, body, null);
    }

    /**
     * Update a webhook endpoint
     *
     * Change its address or its events, or turn a switched-off endpoint on again. A change takes effect at once.
     */
    public WebhookEndpoint update(String endpointId, UpdateWebhookEndpoint body, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("PATCH", "/v1/webhook_endpoints/" + ApiClient.segment(endpointId), null, body, false), options, WebhookEndpoint.class);
    }

    /**
     * Remove a webhook endpoint
     *
     * Nothing more is sent to it.
     */
    public Deleted delete(String endpointId) {
        return delete(endpointId, null);
    }

    /**
     * Remove a webhook endpoint
     *
     * Nothing more is sent to it.
     */
    public Deleted delete(String endpointId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("DELETE", "/v1/webhook_endpoints/" + ApiClient.segment(endpointId), null, null, false), options, Deleted.class);
    }

    /**
     * Roll a webhook endpoint's secret
     *
     * Make a new secret, answered once. The old one keeps working for 24 hours: until then each delivery carries two signatures, the new one first.
     */
    public WebhookEndpointWithSecret rollSecret(String endpointId) {
        return rollSecret(endpointId, null);
    }

    /**
     * Roll a webhook endpoint's secret
     *
     * Make a new secret, answered once. The old one keeps working for 24 hours: until then each delivery carries two signatures, the new one first.
     */
    public WebhookEndpointWithSecret rollSecret(String endpointId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/webhook_endpoints/" + ApiClient.segment(endpointId) + "/roll_secret", null, null, true), options, WebhookEndpointWithSecret.class);
    }

    /**
     * Get a webhook endpoint's secret
     *
     * The endpoint's current secret, to check each delivery's signature.
     */
    public WebhookEndpointSecret getSecret(String endpointId) {
        return getSecret(endpointId, null);
    }

    /**
     * Get a webhook endpoint's secret
     *
     * The endpoint's current secret, to check each delivery's signature.
     */
    public WebhookEndpointSecret getSecret(String endpointId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("GET", "/v1/webhook_endpoints/" + ApiClient.segment(endpointId) + "/secret", null, null, false), options, WebhookEndpointSecret.class);
    }

    /**
     * Send a test event
     *
     * Send a `test` event to this endpoint only, whatever events it chose.
     */
    public WebhookDelivery test(String endpointId) {
        return test(endpointId, null);
    }

    /**
     * Send a test event
     *
     * Send a `test` event to this endpoint only, whatever events it chose.
     */
    public WebhookDelivery test(String endpointId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/webhook_endpoints/" + ApiClient.segment(endpointId) + "/test", null, null, true), options, WebhookDelivery.class);
    }
}
