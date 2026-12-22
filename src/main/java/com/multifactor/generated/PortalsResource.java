// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.multifactor.ApiClient;
import com.multifactor.Page;
import com.multifactor.RequestOptions;

/** The calls of {@code portals}. */
public class PortalsResource {
    protected final ApiClient api;

    public PortalsResource(ApiClient api) {
        this.api = api;
    }

    /**
     * Create a portal
     *
     * Ask one person to share an account with the app (`connect`), to repair one (`repair`), or to give one more access (`change`). It names no person: the window asks who they are. The SDK derives the portal's two halves from the app's secret and sends `n`, the API's half, and `secret_version`. A level a service does not have is refused, never turned into Full access. At the plan's number of connected accounts, a `connect` portal is refused before the window opens.
     */
    public Portal create(CreatePortal body) {
        return create(body, null);
    }

    /**
     * Create a portal
     *
     * Ask one person to share an account with the app (`connect`), to repair one (`repair`), or to give one more access (`change`). It names no person: the window asks who they are. The SDK derives the portal's two halves from the app's secret and sends `n`, the API's half, and `secret_version`. A level a service does not have is refused, never turned into Full access. At the plan's number of connected accounts, a `connect` portal is refused before the window opens.
     */
    public Portal create(CreatePortal body, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/portals", null, body, true), options, Portal.class);
    }

    /**
     * Get a portal
     *
     * A portal and where it is: open, completed with its new account, abandoned, cancelled, or ended.
     */
    public Portal get(String portalId) {
        return get(portalId, null);
    }

    /**
     * Get a portal
     *
     * A portal and where it is: open, completed with its new account, abandoned, cancelled, or ended.
     */
    public Portal get(String portalId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("GET", "/v1/portals/" + ApiClient.segment(portalId), null, null, false), options, Portal.class);
    }

    /**
     * Cancel a portal
     *
     * End an open portal. Nothing it would have shared is shared.
     */
    public Portal cancel(String portalId) {
        return cancel(portalId, null);
    }

    /**
     * Cancel a portal
     *
     * End an open portal. Nothing it would have shared is shared.
     */
    public Portal cancel(String portalId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/portals/" + ApiClient.segment(portalId) + "/cancel", null, null, true), options, Portal.class);
    }

    /**
     * Confirm a portal
     *
     * For a `phone` or `page` portal: the share takes effect only when the app's server confirms it, with the receipt the window added to the return link and, for `phone`, the one-time value the phone app kept. Both go in the body, never in an address. A share not confirmed within 10 minutes is undone.
     */
    public Portal confirm(String portalId, ConfirmPortal body) {
        return confirm(portalId, body, null);
    }

    /**
     * Confirm a portal
     *
     * For a `phone` or `page` portal: the share takes effect only when the app's server confirms it, with the receipt the window added to the return link and, for `phone`, the one-time value the phone app kept. Both go in the body, never in an address. A share not confirmed within 10 minutes is undone.
     */
    public Portal confirm(String portalId, ConfirmPortal body, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/portals/" + ApiClient.segment(portalId) + "/confirm", null, body, true), options, Portal.class);
    }
}
