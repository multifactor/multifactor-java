// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

import com.multifactor.ApiClient;
import com.multifactor.Page;
import com.multifactor.RequestOptions;

/** The calls of {@code accounts}. */
public class AccountsResource {
    protected final ApiClient api;

    public AccountsResource(ApiClient api) {
        this.api = api;
    }

    /**
     * List accounts
     *
     * The app's connected accounts whose share has not ended, newest first. Keep each account's id beside your own user: it is the only way to know whose an account is.
     */
    public Page<Account> list(AccountsListParams params) {
        return list(params, null);
    }

    /**
     * List accounts
     *
     * The app's connected accounts whose share has not ended, newest first. Keep each account's id beside your own user: it is the only way to know whose an account is.
     */
    public Page<Account> list(AccountsListParams params, RequestOptions options) {
        return api.list(new ApiClient.RequestSpec("GET", "/v1/accounts", params == null ? null : params.query(), null, false), options, Account.class);
    }

    /**
     * Get an account
     *
     * One account: its service, its masked sign-in name, its access, its end, and whether it is working, needs repair, is archived, has ended, or was stopped.
     */
    public Account get(String accountId) {
        return get(accountId, null);
    }

    /**
     * Get an account
     *
     * One account: its service, its masked sign-in name, its access, its end, and whether it is working, needs repair, is archived, has ended, or was stopped.
     */
    public Account get(String accountId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("GET", "/v1/accounts/" + ApiClient.segment(accountId), null, null, false), options, Account.class);
    }

    /**
     * Update an account
     *
     * Lower the app's access, or bring the share's end forward. Every running session above the new level, or past the new end, ends at once. More access is a `change` portal.
     */
    public Account update(String accountId, UpdateAccount body) {
        return update(accountId, body, null);
    }

    /**
     * Update an account
     *
     * Lower the app's access, or bring the share's end forward. Every running session above the new level, or past the new end, ends at once. More access is a `change` portal.
     */
    public Account update(String accountId, UpdateAccount body, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("PATCH", "/v1/accounts/" + ApiClient.segment(accountId), null, body, false), options, Account.class);
    }

    /**
     * Disconnect an account
     *
     * Stop sharing: the app can no longer use the account, and its running sessions end.
     */
    public Account disconnect(String accountId) {
        return disconnect(accountId, null);
    }

    /**
     * Disconnect an account
     *
     * Stop sharing: the app can no longer use the account, and its running sessions end.
     */
    public Account disconnect(String accountId, RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("POST", "/v1/accounts/" + ApiClient.segment(accountId) + "/disconnect", null, null, true), options, Account.class);
    }

    /**
     * Get the app's secret, locked to this key
     *
     * Every version of the app's secret, each locked to the calling key's kept half, and the current version. The SDK reads it to open accounts and to make portals and sessions; you never call it yourself.
     */
    public SecretLocks secretLocks() {
        return secretLocks(null);
    }

    /**
     * Get the app's secret, locked to this key
     *
     * Every version of the app's secret, each locked to the calling key's kept half, and the current version. The SDK reads it to open accounts and to make portals and sessions; you never call it yourself.
     */
    public SecretLocks secretLocks(RequestOptions options) {
        return api.request(new ApiClient.RequestSpec("GET", "/v1/secret_locks", null, null, false), options, SecretLocks.class);
    }
}
