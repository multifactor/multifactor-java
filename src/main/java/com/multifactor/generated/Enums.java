// Generated from apps/api/public/openapi.json by sdks/generator. Do not edit.

package com.multifactor.generated;

/** The values each of the document's enums takes, as constants. */
public final class Enums {
    private Enums() {}

    /**
     * Every error code, each with its own entry at https://multifactor.com/docs/api/errors#<code>.
     */
    public static final class ErrorCode {
        private ErrorCode() {}

        public static final String INVALID_REQUEST = "invalid_request";
        public static final String LEVEL_NOT_OFFERED = "level_not_offered";
        public static final String UNAUTHORIZED = "unauthorized";
        public static final String KEY_SENT_WHOLE = "key_sent_whole";
        public static final String KEY_REVOKED = "key_revoked";
        public static final String SECRET_REPLACED = "secret_replaced";
        public static final String APP_SUSPENDED = "app_suspended";
        public static final String OPENER_NOT_ALLOWED = "opener_not_allowed";
        public static final String APP_CANNOT_CONNECT = "app_cannot_connect";
        public static final String NOT_FOUND = "not_found";
        public static final String ACCOUNT_LIMIT = "account_limit";
        public static final String BANDWIDTH_LIMIT = "bandwidth_limit";
        public static final String ACCOUNT_NEEDS_REPAIR = "account_needs_repair";
        public static final String ACCOUNT_ARCHIVED = "account_archived";
        public static final String ACCOUNT_ENDED = "account_ended";
        public static final String PORTAL_ENDED = "portal_ended";
        public static final String IDEMPOTENCY_CONFLICT = "idempotency_conflict";
        public static final String WEBHOOK_ENDPOINT_LIMIT = "webhook_endpoint_limit";
        public static final String NO_LIVE_VIEW = "no_live_view";
        public static final String REPLAY_PAST_PERIOD = "replay_past_period";
        public static final String RATE_LIMITED = "rate_limited";
        public static final String INTERNAL_ERROR = "internal_error";
    }

    /**
     * An access level: Read only, Read and write, Full access, or Custom (the actions in `custom`).
     */
    public static final class Access {
        private Access() {}

        public static final String READ_ONLY = "read_only";
        public static final String READ_WRITE = "read_write";
        public static final String FULL = "full";
        public static final String CUSTOM = "custom";
    }

    /**
     * A kind of event an endpoint may choose.
     */
    public static final class EventType {
        private EventType() {}

        public static final String ACCOUNT_CONNECTED = "account.connected";
        public static final String ACCOUNT_ACCESS_CHANGED = "account.access_changed";
        public static final String ACCOUNT_NEEDS_REPAIR = "account.needs_repair";
        public static final String ACCOUNT_REPAIRED = "account.repaired";
        public static final String ACCOUNT_DISCONNECTED = "account.disconnected";
        public static final String PORTAL_COMPLETED = "portal.completed";
        public static final String PORTAL_ABANDONED = "portal.abandoned";
        public static final String SESSION_STARTED = "session.started";
        public static final String SESSION_ENDED = "session.ended";
        public static final String APP_SUSPENDED = "app.suspended";
        public static final String APP_UNSUSPENDED = "app.unsuspended";
    }

    public static final class WebhookAccountDisconnectedReason {
        private WebhookAccountDisconnectedReason() {}

        public static final String DISCONNECTED_BY_APP = "disconnected_by_app";
        public static final String STOPPED_BY_PERSON = "stopped_by_person";
        public static final String EXPIRED = "expired";
        public static final String DISCONNECTED_BY_MULTIFACTOR = "disconnected_by_multifactor";
        public static final String APP_DELETED = "app_deleted";
        public static final String ACCOUNT_DELETED = "account_deleted";
        public static final String UNCONFIRMED = "unconfirmed";
    }

    public static final class WebhookPortalAbandonedReason {
        private WebhookPortalAbandonedReason() {}

        public static final String DECLINED = "declined";
        public static final String CANCELLED = "cancelled";
        public static final String EXPIRED = "expired";
        public static final String ACCOUNT_LIMIT = "account_limit";
        public static final String UNCONFIRMED = "unconfirmed";
    }

    public static final class WebhookSessionEndedReason {
        private WebhookSessionEndedReason() {}

        public static final String TAB_CLOSED = "tab_closed";
        public static final String IDLE = "idle";
        public static final String ENDED_BY_APP = "ended_by_app";
        public static final String TIME_RAN_OUT = "time_ran_out";
        public static final String UNUSED = "unused";
        public static final String ENDED_BY_PERSON = "ended_by_person";
        public static final String SHARE_STOPPED = "share_stopped";
        public static final String SHARE_EXPIRED = "share_expired";
        public static final String ACCESS_LOWERED = "access_lowered";
        public static final String NEEDS_REPAIR = "needs_repair";
        public static final String ACCOUNT_ARCHIVED = "account_archived";
        public static final String ACCOUNT_DELETED = "account_deleted";
        public static final String APP_DELETED = "app_deleted";
        public static final String KEY_REVOKED = "key_revoked";
        public static final String APP_SUSPENDED = "app_suspended";
        public static final String BANDWIDTH_USED_UP = "bandwidth_used_up";
    }

    /**
     * `full`: every level it lists works. `partial`: it works with Full access only, or with limits.
     */
    public static final class ServiceSupport {
        private ServiceSupport() {}

        public static final String FULL = "full";
        public static final String PARTIAL = "partial";
    }

    /**
     * `connect` a new account (the default), `repair` an account whose sign-in stopped working, or `change` an account to more access or a later end.
     */
    public static final class PortalPurpose {
        private PortalPurpose() {}

        public static final String CONNECT = "connect";
        public static final String REPAIR = "repair";
        public static final String CHANGE = "change";
    }

    /**
     * `popup` from a listed page (the default); `phone` for a phone app, opened in the phone's own browser sheet; `page` where no popup can open, as a whole page from a form a listed page posts.
     */
    public static final class PortalForm {
        private PortalForm() {}

        public static final String POPUP = "popup";
        public static final String PHONE = "phone";
        public static final String PAGE = "page";
    }

    /**
     * Where the portal is.
     */
    public static final class PortalStatus {
        private PortalStatus() {}

        public static final String OPEN = "open";
        public static final String COMPLETED = "completed";
        public static final String ABANDONED = "abandoned";
        public static final String CANCELLED = "cancelled";
        public static final String ENDED = "ended";
    }

    /**
     * Why it did not complete; null otherwise.
     */
    public static final class PortalReason {
        private PortalReason() {}

        public static final String DECLINED = "declined";
        public static final String CANCELLED = "cancelled";
        public static final String EXPIRED = "expired";
        public static final String ACCOUNT_LIMIT = "account_limit";
        public static final String UNCONFIRMED = "unconfirmed";
    }

    /**
     * `connect` a new account (the default), `repair` an account whose sign-in stopped working, or `change` an account to more access or a later end.
     */
    public static final class CreatePortalPurpose {
        private CreatePortalPurpose() {}

        public static final String CONNECT = "connect";
        public static final String REPAIR = "repair";
        public static final String CHANGE = "change";
    }

    /**
     * `popup` from a listed page (the default); `phone` for a phone app, opened in the phone's own browser sheet; `page` where no popup can open, as a whole page from a form a listed page posts.
     */
    public static final class CreatePortalForm {
        private CreatePortalForm() {}

        public static final String POPUP = "popup";
        public static final String PHONE = "phone";
        public static final String PAGE = "page";
    }

    /**
     * `working`; `needs_repair`, when its sign-in stopped working; `archived`, while the person keeps it archived; `ended`, at its end date; `stopped`, when sharing was stopped.
     */
    public static final class AccountStatus {
        private AccountStatus() {}

        public static final String WORKING = "working";
        public static final String NEEDS_REPAIR = "needs_repair";
        public static final String ARCHIVED = "archived";
        public static final String ENDED = "ended";
        public static final String STOPPED = "stopped";
    }

    /**
     * Why it ended or was stopped; null otherwise.
     */
    public static final class AccountReason {
        private AccountReason() {}

        public static final String DISCONNECTED_BY_APP = "disconnected_by_app";
        public static final String STOPPED_BY_PERSON = "stopped_by_person";
        public static final String EXPIRED = "expired";
        public static final String DISCONNECTED_BY_MULTIFACTOR = "disconnected_by_multifactor";
        public static final String APP_DELETED = "app_deleted";
        public static final String ACCOUNT_DELETED = "account_deleted";
        public static final String UNCONFIRMED = "unconfirmed";
    }

    /**
     * `waiting` to be claimed, `live`, or `ended`.
     */
    public static final class SessionStatus {
        private SessionStatus() {}

        public static final String WAITING = "waiting";
        public static final String LIVE = "live";
        public static final String ENDED = "ended";
    }

    /**
     * `browser` (the default): entered by a cookie or a typed key, with a live view and a replay. `header`: for a tool that keeps no cookies, entered by a request header, with no live view and no replay.
     */
    public static final class SessionMode {
        private SessionMode() {}

        public static final String BROWSER = "browser";
        public static final String HEADER = "header";
    }

    /**
     * Why it ended; null until it ends.
     */
    public static final class SessionEndedReason {
        private SessionEndedReason() {}

        public static final String TAB_CLOSED = "tab_closed";
        public static final String IDLE = "idle";
        public static final String ENDED_BY_APP = "ended_by_app";
        public static final String TIME_RAN_OUT = "time_ran_out";
        public static final String UNUSED = "unused";
        public static final String ENDED_BY_PERSON = "ended_by_person";
        public static final String SHARE_STOPPED = "share_stopped";
        public static final String SHARE_EXPIRED = "share_expired";
        public static final String ACCESS_LOWERED = "access_lowered";
        public static final String NEEDS_REPAIR = "needs_repair";
        public static final String ACCOUNT_ARCHIVED = "account_archived";
        public static final String ACCOUNT_DELETED = "account_deleted";
        public static final String APP_DELETED = "app_deleted";
        public static final String KEY_REVOKED = "key_revoked";
        public static final String APP_SUSPENDED = "app_suspended";
        public static final String BANDWIDTH_USED_UP = "bandwidth_used_up";
    }

    /**
     * `browser` (the default): entered by a cookie or a typed key, with a live view and a replay. `header`: for a tool that keeps no cookies, entered by a request header, with no live view and no replay.
     */
    public static final class StartSessionMode {
        private StartSessionMode() {}

        public static final String BROWSER = "browser";
        public static final String HEADER = "header";
    }

    public static final class LogLineOutcome {
        private LogLineOutcome() {}

        public static final String ALLOWED = "allowed";
        public static final String BLOCKED = "blocked";
        public static final String ENDED = "ended";
    }

    public static final class WebhookDeliveryStatus {
        private WebhookDeliveryStatus() {}

        public static final String PENDING = "pending";
        public static final String DELIVERED = "delivered";
        public static final String FAILED = "failed";
    }

    public static final class EventEvent {
        private EventEvent() {}

        public static final String ACCOUNT_CONNECTED = "account.connected";
        public static final String ACCOUNT_ACCESS_CHANGED = "account.access_changed";
        public static final String ACCOUNT_NEEDS_REPAIR = "account.needs_repair";
        public static final String ACCOUNT_REPAIRED = "account.repaired";
        public static final String ACCOUNT_DISCONNECTED = "account.disconnected";
        public static final String PORTAL_COMPLETED = "portal.completed";
        public static final String PORTAL_ABANDONED = "portal.abandoned";
        public static final String SESSION_STARTED = "session.started";
        public static final String SESSION_ENDED = "session.ended";
        public static final String APP_SUSPENDED = "app.suspended";
        public static final String APP_UNSUSPENDED = "app.unsuspended";
        public static final String TEST = "test";
    }

    /**
     * The organization's developer plan.
     */
    public static final class UsagePlan {
        private UsagePlan() {}

        public static final String FREE = "free";
        public static final String STARTER = "starter";
        public static final String GROWTH = "growth";
        public static final String SCALE = "scale";
        public static final String ENTERPRISE = "enterprise";
    }

    /**
     * Which limit.
     */
    public static final class LimitErrorErrorLimit {
        private LimitErrorErrorLimit() {}

        public static final String API_CALLS_PER_MINUTE = "api_calls_per_minute";
        public static final String NEW_SESSIONS_PER_MINUTE = "new_sessions_per_minute";
        public static final String ACCOUNT_SESSIONS_PER_MINUTE = "account_sessions_per_minute";
        public static final String SESSIONS_AT_A_TIME = "sessions_at_a_time";
        public static final String CONNECTED_ACCOUNTS = "connected_accounts";
        public static final String BANDWIDTH = "bandwidth";
    }

    public static final class UsageStopLimit {
        private UsageStopLimit() {}

        public static final String CONNECTED_ACCOUNTS = "connected_accounts";
        public static final String BANDWIDTH = "bandwidth";
    }

    /**
     * `waiting` to be claimed, `live`, or `ended`.
     */
    public static final class SessionsStatus {
        private SessionsStatus() {}

        public static final String WAITING = "waiting";
        public static final String LIVE = "live";
        public static final String ENDED = "ended";
    }
}
