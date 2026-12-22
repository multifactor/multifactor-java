// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** The query parameters of {@code services.list}. */
public class ServicesListParams {
    /**
     * Part of a name or a domain.
     */
    public String q;

    /**
     * How many to answer, 1 to 100.
     */
    public Long limit;

    /**
     * The `next_cursor` of the page before, to read the next one.
     */
    public String cursor;

    public ServicesListParams q(String value) {
        this.q = value;
        return this;
    }

    public ServicesListParams limit(Long value) {
        this.limit = value;
        return this;
    }

    public ServicesListParams cursor(String value) {
        this.cursor = value;
        return this;
    }

    /** The parameters as the address's query. */
    public Map<String, Object> query() {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("q", q);
        query.put("limit", limit);
        query.put("cursor", cursor);
        return query;
    }

}
