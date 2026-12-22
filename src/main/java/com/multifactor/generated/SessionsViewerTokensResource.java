// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.multifactor.ApiClient;
import com.multifactor.Page;
import com.multifactor.RequestOptions;

/** The calls of {@code sessions.viewerTokens}. */
public class SessionsViewerTokensResource {
    protected final ApiClient api;

    public SessionsViewerTokensResource(ApiClient api) {
        this.api = api;
    }

    /**
     * Create a viewer token
     *
     * A token for one view of this session: its live view while it runs, or its replay for 14 days after. Spent on its first use, within 5 minutes. Who may watch is your call.
     */
    public ViewerToken create(String sessionId) {
        return create(sessionId, null);
    }

    /**
     * Create a viewer token
     *
     * A token for one view of this session: its live view while it runs, or its replay for 14 days after. Spent on its first use, within 5 minutes. Who may watch is your call.
     */
    public ViewerToken create(String sessionId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/sessions/" + ApiClient.segment(sessionId) + "/viewer_tokens", null, null, true), options, ViewerToken.class);
    }
}
