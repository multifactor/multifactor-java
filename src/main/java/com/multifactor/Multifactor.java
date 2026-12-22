package com.multifactor;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.multifactor.generated.Account;
import com.multifactor.generated.AccountsResource;
import com.multifactor.generated.CreatePortal;
import com.multifactor.generated.Locked;
import com.multifactor.generated.MultifactorBase;
import com.multifactor.generated.Portal;
import com.multifactor.generated.PortalsResource;
import com.multifactor.generated.SecretLocks;
import com.multifactor.generated.SecretLocksLock;
import com.multifactor.generated.Session;
import com.multifactor.generated.SessionsResource;
import com.multifactor.generated.StartSession;
import com.multifactor.generated.StartSessionLink;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * The SDK's one class. It has every call of the API ({@link MultifactorBase}, made from the
 * document), and makes by itself what only the API key's kept half can: a portal's two halves,
 * and a session's link, keyed code, and start token. An app never needs the command to do any
 * of it.
 *
 * <p>{@code new Multifactor()} reads {@code MULTIFACTOR_API_KEY}, and calls
 * {@code https://api.multifactor.com/v1} or {@code MULTIFACTOR_API_URL}.
 */
public class Multifactor extends MultifactorBase {
    /** How a client is made. */
    public static final class Options {
        String apiKey;
        String baseUrl;
        int maxRetries = 2;
        Duration timeout = Duration.ofSeconds(60);
        HttpClient httpClient;

        /** The app's API key. Without it, {@code MULTIFACTOR_API_KEY}. */
        public Options apiKey(String value) {
            apiKey = value;
            return this;
        }

        /** The API's address, with or without its {@code /v1}. Without it, {@code MULTIFACTOR_API_URL}. */
        public Options baseUrl(String value) {
            baseUrl = value;
            return this;
        }

        /** How often a call that failed on the way, or was asked to wait, is sent again: 2 by default. */
        public Options maxRetries(int value) {
            maxRetries = value;
            return this;
        }

        /** How long one try may take: 60 seconds by default. */
        public Options timeout(Duration value) {
            timeout = value;
            return this;
        }

        /** The HTTP client the calls go through. */
        public Options httpClient(HttpClient value) {
            httpClient = value;
            return this;
        }
    }

    /** Portals, made with their halves by the SDK. */
    public final Portals portals;
    /** Sessions, started by the SDK alone. */
    public final Sessions sessions;

    public Multifactor() {
        this(new Options());
    }

    public Multifactor(String apiKey) {
        this(new Options().apiKey(apiKey));
    }

    public Multifactor(Options options) {
        super(new ApiClient(options));
        AppSecrets secrets = new AppSecrets(api, accounts);
        this.portals = new Portals(api, secrets);
        this.sessions = new Sessions(api, secrets, accounts);
    }

    static Crypto.Envelope envelopeOf(Locked locked) {
        return new Crypto.Envelope(locked.m, locked.iv, locked.ct);
    }

    private static boolean secretReplaced(MultifactorException error) {
        return "secret_replaced".equals(error.code());
    }

    /** The app's secret, opened with the key's kept half and kept in memory only. */
    static final class AppSecrets {
        private final ApiClient api;
        private final AccountsResource accounts;
        private SecretLocks locks;
        private final Map<Long, byte[]> opened = new HashMap<>();

        AppSecrets(ApiClient api, AccountsResource accounts) {
            this.api = api;
            this.accounts = accounts;
        }

        synchronized void forget() {
            locks = null;
            opened.clear();
        }

        synchronized SecretLocks read(boolean again) {
            if (locks == null || again) {
                locks = accounts.secretLocks();
            }
            return locks;
        }

        synchronized byte[] version(long version) {
            byte[] secret = opened.get(version);
            if (secret != null) {
                return secret;
            }
            if (!api.apiKey().hasKeptHalf()) {
                throw new IllegalStateException(
                        "This call needs the whole API key, with its kept half: the SDK uses that half to open the app's secret, and never sends it.");
            }
            SecretLocks current = read(false);
            SecretLocksLock entry = find(current, version);
            if (entry == null) {
                // A version made since the locks were read: read them once more.
                current = read(true);
                entry = find(current, version);
            }
            if (entry == null) {
                throw Crypto.refuse("malformed", "This key holds no lock for version " + version + " of the app's secret.");
            }
            secret = Crypto.openAppSecret(current.app, current.key, api.apiKey().kept(), envelopeOf(entry.lock));
            opened.put(version, secret);
            return secret;
        }

        private static SecretLocksLock find(SecretLocks locks, long version) {
            for (SecretLocksLock lock : locks.locks) {
                if (lock.version == version) {
                    return lock;
                }
            }
            return null;
        }
    }

    /** A portal, and the page's half for the developer's page to hand the window. A phone portal has none. */
    public static class CreatedPortal extends Portal {
        @JsonProperty("page_half")
        public String pageHalf;
    }

    /** The portal calls; {@code create} makes a portal with its halves. */
    public static final class Portals extends PortalsResource {
        private final AppSecrets secrets;

        Portals(ApiClient api, AppSecrets secrets) {
            super(api);
            this.secrets = secrets;
        }

        @Override
        public CreatedPortal create(CreatePortal body) {
            return create(body, null);
        }

        /**
         * Make a portal: the SDK picks its {@code n}, derives its two halves from the app's current
         * secret, and sends our API its half (both, for a {@code phone} portal). It fills
         * {@code n}, {@code api_half}, {@code page_half} and {@code secret_version} itself.
         */
        @Override
        public CreatedPortal create(CreatePortal body, RequestOptions options) {
            boolean phone = body != null && "phone".equals(body.form);
            for (int attempt = 0; ; attempt++) {
                SecretLocks locks = secrets.read(false);
                byte[] secret = secrets.version(locks.secretVersion);
                String n = Crypto.newPortalSalt();
                Crypto.Halves halves = Crypto.portalHalves(secret, n);
                CreatePortal sent = body == null ? new CreatePortal() : ApiClient.JSON.convertValue(body, CreatePortal.class);
                sent.n = n;
                sent.apiHalf = halves.apiHalf();
                sent.pageHalf = phone ? halves.pageHalf() : null;
                sent.secretVersion = locks.secretVersion;
                try {
                    // A new body is a new call: it carries a retry key of its own.
                    Portal portal = super.create(sent, attempt == 0 ? options : null);
                    CreatedPortal created = ApiClient.JSON.convertValue(portal, CreatedPortal.class);
                    created.pageHalf = phone ? null : halves.pageHalf();
                    return created;
                } catch (MultifactorException error) {
                    if (attempt > 0 || !secretReplaced(error)) {
                        throw error;
                    }
                    secrets.forget();
                }
            }
        }
    }

    /** The session calls; {@code start} starts a session by itself. */
    public static final class Sessions extends SessionsResource {
        private final AppSecrets secrets;
        private final AccountsResource accounts;

        Sessions(ApiClient api, AppSecrets secrets, AccountsResource accounts) {
            super(api);
            this.secrets = secrets;
            this.accounts = accounts;
        }

        @Override
        public StartedSession start(StartSession body) {
            return start(body, null);
        }

        /**
         * Start a session on a connected account: one visit, by one browser. The SDK
         * opens the share with the halves of its own version of the app's secret, makes the
         * session's link and key itself (our API never sees the key), proves the start
         * with the share's keyed code, and sends the start token of the app's current secret.
         */
        @Override
        public StartedSession start(StartSession body, RequestOptions options) {
            Account account = accounts.get(body.account);
            Crypto.Halves halves = Crypto.portalHalves(secrets.version(account.secretVersion), account.n);
            byte[] shareKey = Crypto.openShareKey(halves, envelopeOf(account.shareKey));
            byte[] codeKey = Crypto.sessionCodeKey(halves);
            String mode = body.mode != null ? body.mode : "browser";
            for (int attempt = 0; ; attempt++) {
                Crypto.SessionLink link = Crypto.newSessionLink(shareKey, null, null, null);
                Crypto.StartLink start = new Crypto.StartLink(link.id(), link.verifier(), link.wrapped());
                Crypto.KeyedCode code = Crypto.sessionCode(codeKey, account.id, start, mode, null, null);
                SecretLocks locks = secrets.read(false);
                byte[] secret = secrets.version(locks.secretVersion);
                StartSession sent = ApiClient.JSON.convertValue(body, StartSession.class);
                sent.mode = mode;
                sent.link = new StartSessionLink().id(start.id()).verifier(start.verifier()).wrapped(
                        new Locked().m(start.wrapped().m()).iv(start.wrapped().iv()).ct(start.wrapped().ct()));
                sent.code = new com.multifactor.generated.KeyedCode().at(code.at()).nonce(code.nonce()).mac(code.mac());
                sent.secretVersion = locks.secretVersion;
                sent.startToken = Crypto.startToken(secret, locks.app);
                try {
                    Session session = super.start(sent, attempt == 0 ? options : null);
                    return StartedSession.of(session, link.key(), this);
                } catch (MultifactorException error) {
                    if (attempt > 0 || !secretReplaced(error)) {
                        throw error;
                    }
                    secrets.forget();
                }
            }
        }
    }
}
