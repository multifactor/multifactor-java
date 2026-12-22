// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.multifactor.ApiClient;
import com.multifactor.Page;
import com.multifactor.RequestOptions;

/** The calls of {@code sessions}. */
public class SessionsResource {
    protected final ApiClient api;
    public final SessionsViewerTokensResource viewerTokens;
    public final SessionsViewersResource viewers;

    public SessionsResource(ApiClient api) {
        this.api = api;
        this.viewerTokens = new SessionsViewerTokensResource(api);
        this.viewers = new SessionsViewersResource(api);
    }

    /**
     * List sessions
     *
     * The app's sessions, newest first, kept for 30 days after they end. Narrow it to one account or one status.
     */
    public Page<Session> list(SessionsListParams params) {
        return list(params, null);
    }

    /**
     * List sessions
     *
     * The app's sessions, newest first, kept for 30 days after they end. Narrow it to one account or one status.
     */
    public Page<Session> list(SessionsListParams params, RequestOptions options) {
        return api.list(new ApiClient.RequestSpec("GET", "/v1/sessions", params == null ? null : params.query(), null, false), options, Session.class);
    }

    /**
     * Start a session
     *
     * Start one visit by the app's agent to one account. The SDK makes the session's address and key itself, proves the start with the share's keyed code, and sends the current secret's start token; our API never sees the session's key. One hour unless asked, 24 hours at most, and never past the share's end. An account can have several sessions at a time, and each counts by itself toward the plan. One at a time is best: they share one sign-in, and some sites sign out an account that two browsers use at once.
     */
    public Session start(StartSession body) {
        return start(body, null);
    }

    /**
     * Start a session
     *
     * Start one visit by the app's agent to one account. The SDK makes the session's address and key itself, proves the start with the share's keyed code, and sends the current secret's start token; our API never sees the session's key. One hour unless asked, 24 hours at most, and never past the share's end. An account can have several sessions at a time, and each counts by itself toward the plan. One at a time is best: they share one sign-in, and some sites sign out an account that two browsers use at once.
     */
    public Session start(StartSession body, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/sessions", null, body, true), options, Session.class);
    }

    /**
     * Get a session
     *
     * One session: its state, its times, its two counts, and why it ended.
     */
    public Session get(String sessionId) {
        return get(sessionId, null);
    }

    /**
     * Get a session
     *
     * One session: its state, its times, its two counts, and why it ended.
     */
    public Session get(String sessionId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("GET", "/v1/sessions/" + ApiClient.segment(sessionId), null, null, false), options, Session.class);
    }

    /**
     * End a session
     *
     * End a session at once. Only this session ends: the account's others go on. Never refused by a limit, so an app at its cap can always free a place.
     */
    public Session end(String sessionId) {
        return end(sessionId, null);
    }

    /**
     * End a session
     *
     * End a session at once. Only this session ends: the account's others go on. Never refused by a limit, so an app at its cap can always free a place.
     */
    public Session end(String sessionId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/sessions/" + ApiClient.segment(sessionId) + "/end", null, null, true), options, Session.class);
    }

    /**
     * Read a session's log
     *
     * One line for each thing the agent did, allowed or blocked and why, with the requests behind it. Read on from any line with `after`, while the session runs. Kept for 30 days.
     */
    public Page<LogLine> log(String sessionId, SessionsLogParams params) {
        return log(sessionId, params, null);
    }

    /**
     * Read a session's log
     *
     * One line for each thing the agent did, allowed or blocked and why, with the requests behind it. Read on from any line with `after`, while the session runs. Kept for 30 days.
     */
    public Page<LogLine> log(String sessionId, SessionsLogParams params, RequestOptions options) {
        return api.list(new ApiClient.RequestSpec("GET", "/v1/sessions/" + ApiClient.segment(sessionId) + "/log", params == null ? null : params.query(), null, false), options, LogLine.class);
    }
}
