// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.multifactor.ApiClient;
import com.multifactor.Page;
import com.multifactor.RequestOptions;

/** The calls of {@code sessions.viewers}. */
public class SessionsViewersResource {
    protected final ApiClient api;

    public SessionsViewersResource(ApiClient api) {
        this.api = api;
    }

    /**
     * End every view of a session
     *
     * Every open view of the session ends within 15 minutes.
     */
    public ViewerEnded end(String sessionId) {
        return end(sessionId, null);
    }

    /**
     * End every view of a session
     *
     * Every open view of the session ends within 15 minutes.
     */
    public ViewerEnded end(String sessionId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/sessions/" + ApiClient.segment(sessionId) + "/viewers/end", null, null, true), options, ViewerEnded.class);
    }
}
