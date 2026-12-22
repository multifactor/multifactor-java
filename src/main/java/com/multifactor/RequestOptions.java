package com.multifactor;

/** Options of one call. */
public record RequestOptions(String idempotencyKey) {
    /** The retry key of a call that makes something. One is made when it is left out. */
    public static RequestOptions idempotencyKey(String key) {
        return new RequestOptions(key);
    }
}
