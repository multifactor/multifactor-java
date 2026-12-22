package com.multifactor;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.Cookie;
import com.microsoft.playwright.options.SameSiteAttribute;
import com.microsoft.playwright.options.WaitUntilState;
import com.multifactor.generated.Session;
import com.multifactor.generated.SessionsResource;
import java.net.URI;
import java.util.List;
import java.util.Map;

/**
 * A started session: the session as the API answered it, and its key, which is not
 * in its JSON, so a log of the session holds no key. It offers the cookie a browser tool sets
 * before it opens the address, the one header a tool that keeps no cookies sends, and the key a
 * tool that can only open an address and type types on the session's own key page. The address
 * alone opens nothing. With Playwright for Java, {@link #attach(Page)} does it in one line.
 */
public class StartedSession extends Session {
    /** Parallax's key cookie: {@code __Host-}, so Secure, Path=/, and no Domain; HttpOnly; SameSite=Lax. */
    public static final String SESSION_COOKIE = "__Host-plx-session-sync-key";

    /** The header a tool that keeps no cookies sends. */
    public static final String SESSION_HEADER = "x-multifactor-session-key";

    /** Parallax's page that a session's first visit opens on: it puts the account's stored data in the browser, then moves on to the site. */
    private static final String RESTORE_PATH = "/_parallax/plugin/session-sync/restore";

    /** How long that page may take: it moves on after two minutes at most. */
    private static final double RESTORE_TIMEOUT_MS = 150_000;

    @JsonIgnore
    private transient String key;

    @JsonIgnore
    private transient SessionsResource sessions;

    static StartedSession of(Session session, String key, SessionsResource sessions) {
        StartedSession started = ApiClient.JSON.convertValue(session, StartedSession.class);
        started.key = key;
        started.sessions = sessions;
        return started;
    }

    /** The cookie a browser tool sets before it opens the address, on {@code host} only. */
    public record SessionCookie(String name, String value, String host, String path, boolean secure, boolean httpOnly, String sameSite) {}

    /** The session's key, 64 hex: the cookie's value, the header's, and what a tool types. Our API never saw it. */
    public String key() {
        return key;
    }

    /** The session's own host, from the address our API answered: never a fixed domain. */
    public String host() {
        URI uri = URI.create(address);
        return uri.getPort() == -1 ? uri.getHost() : uri.getHost() + ":" + uri.getPort();
    }

    public SessionCookie cookie() {
        return new SessionCookie(SESSION_COOKIE, key, host(), "/", true, true, "Lax");
    }

    /** The one header a tool that keeps no cookies sends. It opens only a session started with mode "header". */
    public Map<String, String> header() {
        return Map.of(SESSION_HEADER, key);
    }

    /** End the session now ({@code ended_by_app}). */
    public Session end() {
        return sessions.end(id);
    }

    /** The session as the API has it now. */
    public Session refresh() {
        return sessions.get(id);
    }

    /** Someone else opened the session first: the SDK ended it. */
    public static final class SessionClaimedException extends RuntimeException {
        private final String ip;
        private final String browser;

        SessionClaimedException(String sessionId, String ip, String browser) {
            super("Session " + sessionId + " was already claimed by " + browser + " at " + ip + ", so the SDK ended it. Start a new session.");
            this.ip = ip;
            this.browser = browser;
        }

        public String ip() {
            return ip;
        }

        public String browser() {
            return browser;
        }
    }

    /**
     * Set the session's cookie on a Playwright page's browser, and open the address.
     * It returns once the site's own page has loaded, signed in.
     * Closing that browser ends the session. If someone else claimed the session
     * first, the SDK ends it and throws {@link SessionClaimedException} with their IP address and
     * browser.
     */
    public Response attach(Page page) {
        endIfClaimed();
        BrowserContext context = page.context();
        // By address, not domain: a `__Host-` cookie has no Domain.
        context.addCookies(List.of(new Cookie(SESSION_COOKIE, key)
                .setUrl("https://" + host() + "/")
                .setSecure(true)
                .setHttpOnly(true)
                .setSameSite(SameSiteAttribute.LAX)));
        context.onClose(closed -> endQuietly());
        Response response = page.navigate(address);
        if (response != null && List.of(401, 403, 409, 410).contains(response.status())) {
            endIfClaimed();
        }
        // The first visit opens on the restore page: wait for the site's own.
        page.waitForURL(url -> !RESTORE_PATH.equals(URI.create(url).getPath()),
                new Page.WaitForURLOptions().setWaitUntil(WaitUntilState.COMMIT).setTimeout(RESTORE_TIMEOUT_MS));
        page.waitForLoadState();
        return response;
    }

    /** Ends the session and throws when the API says someone claimed it. */
    public void endIfClaimed() {
        Session now = refresh();
        if (now.claimedBy != null) {
            endQuietly();
            throw new SessionClaimedException(id, now.claimedBy.ip, now.claimedBy.browser);
        }
    }

    private void endQuietly() {
        try {
            Session ended = end();
            status = ended.status;
        } catch (RuntimeException ignored) {
            // The session may have ended already.
        }
    }
}
