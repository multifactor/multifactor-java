// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** The query parameters of {@code sessions.log}. */
public class SessionsLogParams {
    /**
     * Only lines after this line's number.
     */
    public Long after;

    /**
     * How many to answer, 1 to 100.
     */
    public Long limit;

    /**
     * The `next_cursor` of the page before, to read the next one.
     */
    public String cursor;

    public SessionsLogParams after(Long value) {
        this.after = value;
        return this;
    }

    public SessionsLogParams limit(Long value) {
        this.limit = value;
        return this;
    }

    public SessionsLogParams cursor(String value) {
        this.cursor = value;
        return this;
    }

    /** The parameters as the address's query. */
    public Map<String, Object> query() {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("after", after);
        query.put("limit", limit);
        query.put("cursor", cursor);
        return query;
    }

}
