// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** The query parameters of {@code sessions.list}. */
public class SessionsListParams {
    /**
     * Only this account's sessions.
     */
    public String account;

    /**
     * `waiting` to be claimed, `live`, or `ended`.
     */
    public String status;

    /**
     * How many to answer, 1 to 100.
     */
    public Long limit;

    /**
     * The `next_cursor` of the page before, to read the next one.
     */
    public String cursor;

    public SessionsListParams account(String value) {
        this.account = value;
        return this;
    }

    public SessionsListParams status(String value) {
        this.status = value;
        return this;
    }

    public SessionsListParams limit(Long value) {
        this.limit = value;
        return this;
    }

    public SessionsListParams cursor(String value) {
        this.cursor = value;
        return this;
    }

    /** The parameters as the address's query. */
    public Map<String, Object> query() {
        Map<String, Object> query = new LinkedHashMap<>();
        query.put("account", account);
        query.put("status", status);
        query.put("limit", limit);
        query.put("cursor", cursor);
        return query;
    }

}
