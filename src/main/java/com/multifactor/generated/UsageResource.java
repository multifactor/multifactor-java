// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.multifactor.ApiClient;
import com.multifactor.Page;
import com.multifactor.RequestOptions;

/** The calls of {@code usage}. */
public class UsageResource {
    protected final ApiClient api;

    public UsageResource(ApiClient api) {
        this.api = api;
    }

    /**
     * Get usage
     *
     * The organization's developer plan, and its three counts against it, counted across all of its apps: connected accounts, bandwidth this month, and sessions at a time, each with this app's part. And the stop in force, if any.
     */
    public Usage get() {
        return get(null);
    }

    /**
     * Get usage
     *
     * The organization's developer plan, and its three counts against it, counted across all of its apps: connected accounts, bandwidth this month, and sessions at a time, each with this app's part. And the stop in force, if any.
     */
    public Usage get(RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("GET", "/v1/usage", null, null, false), options, Usage.class);
    }
}
