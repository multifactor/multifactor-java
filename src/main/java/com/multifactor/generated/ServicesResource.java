// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.multifactor.ApiClient;
import com.multifactor.Page;
import com.multifactor.RequestOptions;

/** The calls of {@code services}. */
public class ServicesResource {
    protected final ApiClient api;

    public ServicesResource(ApiClient api) {
        this.api = api;
    }

    /**
     * List services
     *
     * The sites Multifactor lists, a page at a time, with the access levels each has. Search with `q`, by name or domain.
     */
    public Page<Service> list(ServicesListParams params) {
        return list(params, null);
    }

    /**
     * List services
     *
     * The sites Multifactor lists, a page at a time, with the access levels each has. Search with `q`, by name or domain.
     */
    public Page<Service> list(ServicesListParams params, RequestOptions options) {
        return api.list(new ApiClient.RequestSpec("GET", "/v1/services", params == null ? null : params.query(), null, false), options, Service.class);
    }

    /**
     * Get a service
     *
     * One service, with its access levels, sign-in methods, and, where it has Custom, its groups and actions.
     */
    public Service get(String serviceId) {
        return get(serviceId, null);
    }

    /**
     * Get a service
     *
     * One service, with its access levels, sign-in methods, and, where it has Custom, its groups and actions.
     */
    public Service get(String serviceId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("GET", "/v1/services/" + ApiClient.segment(serviceId), null, null, false), options, Service.class);
    }
}
