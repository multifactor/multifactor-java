package com.multifactor;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * The developer platform's cryptography, by hand: the same steps as the shared
 * module, which its shared cases pin and every SDK runs unchanged. Symmetric only,
 * from {@code javax.crypto}: AES-256-GCM, HMAC-SHA-384 and SHA-384, with SHA-256 where an older
 * format fixes it (Parallax's link format, Standard Webhooks). HKDF (RFC 5869) is written here,
 * since Java before 25 has none. No public-key code.
 */
public final class Crypto {
    private Crypto() {}

    static final String PLATFORM_V1 = "multifactor.platform.v1";
    static final String SESSION_CODE_V1 = "multifactor.session.v1";
    static final String METHOD_AES256GCM = "mf.v1.aes256gcm";
    static final int SECRET_BYTES = 32;
    static final int CODE_KEY_BYTES = 48;
    static final int IV_BYTES = 12;
    static final long WEBHOOK_TOLERANCE_SECONDS = 5 * 60;
    static final String PARALLAX_DOMAIN = "parallax-session-sync/v1";
    private static final String BASE32_LOWER = "abcdefghijklmnopqrstuvwxyz234567";
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final Pattern BASE64URL = Pattern.compile("^[A-Za-z0-9_-]*$");
    private static final Pattern LOWER_HEX = Pattern.compile("^(?:[0-9a-f]{2})*$");
    private static final Pattern KEY_ID = Pattern.compile("^[a-z2-7]{12}$");
    private static final Pattern HALF = Pattern.compile("^[A-Za-z0-9_-]{43}$");
    private static final Pattern LINK_ID = Pattern.compile("^[a-z2-7]{16}$");

    static String label(String name) {
        return PLATFORM_V1 + " " + name;
    }

    /** Why a step refused: malformed, unknown_method, wrong_key, key_sent_whole, mismatch, secret_replaced or too_old. */
    public static final class CryptoException extends RuntimeException {
        private final String code;

        CryptoException(String code, String message) {
            super(message);
            this.code = code;
        }

        public String code() {
            return code;
        }
    }

    static CryptoException refuse(String code, String message) {
        return new CryptoException(code, message);
    }

    /** A locked value: the method, the IV, and the ciphertext followed by GCM's tag, base64url. */
    public record Envelope(String m, String iv, String ct) {
        public Map<String, String> toMap() {
            return Map.of("m", m, "iv", iv, "ct", ct);
        }
    }

    // ---------------------------------------------------------------- encoding

    public static String toBase64Url(byte[] data) {
        return Base64.getUrlEncoder().withoutPadding().encodeToString(data);
    }

    /** Strict: padding, {@code +}, {@code /}, white space, a length no encoding gives, or unused bits set are refused. */
    public static byte[] fromBase64Url(String text) {
        if (text == null || !BASE64URL.matcher(text).matches() || text.length() % 4 == 1) {
            throw refuse("malformed", "Not base64url.");
        }
        byte[] data;
        try {
            data = Base64.getUrlDecoder().decode(text);
        } catch (IllegalArgumentException error) {
            throw refuse("malformed", "Not base64url.");
        }
        if (!toBase64Url(data).equals(text)) {
            throw refuse("malformed", "Not base64url.");
        }
        return data;
    }

    public static String toHex(byte[] data) {
        return HexFormat.of().formatHex(data);
    }

    /** Lower-case hex only, as Parallax writes its keys. */
    public static byte[] fromHex(String text) {
        if (!LOWER_HEX.matcher(text).matches()) {
            throw refuse("malformed", "Not lower-case hex.");
        }
        return HexFormat.of().parseHex(text);
    }

    static byte[] decodeSecret(String text, int length) {
        byte[] data = fromBase64Url(text);
        if (data.length != length) {
            throw refuse("malformed", "Expected " + length + " bytes, got " + data.length + ".");
        }
        return data;
    }

    /** Equal in time that depends only on the lengths. */
    public static boolean constantTimeEquals(String a, String b) {
        return MessageDigest.isEqual(a.getBytes(StandardCharsets.UTF_8), b.getBytes(StandardCharsets.UTF_8));
    }

    static byte[] randomBytes(int length) {
        byte[] bytes = new byte[length];
        RANDOM.nextBytes(bytes);
        return bytes;
    }

    static String randomBase32(int length) {
        StringBuilder out = new StringBuilder();
        for (byte b : randomBytes(length)) {
            out.append(BASE32_LOWER.charAt((b & 0xff) % 32));
        }
        return out.toString();
    }

    private static byte[] utf8(String text) {
        return text.getBytes(StandardCharsets.UTF_8);
    }

    private static byte[] concat(byte[] a, byte[] b) {
        byte[] out = new byte[a.length + b.length];
        System.arraycopy(a, 0, out, 0, a.length);
        System.arraycopy(b, 0, out, a.length, b.length);
        return out;
    }

    // ---------------------------------------------------------------- primitives

    static byte[] hmac(String algorithm, byte[] key, byte[] message) {
        try {
            Mac mac = Mac.getInstance(algorithm);
            // HMAC pads a short key with zeros, so an empty key (an HKDF with no salt) is HashLen
            // zero bytes, as RFC 5869 says; SecretKeySpec takes no empty key.
            mac.init(new SecretKeySpec(key.length == 0 ? new byte[mac.getMacLength()] : key, algorithm));
            return mac.doFinal(message);
        } catch (GeneralSecurityException error) {
            throw new IllegalStateException(error);
        }
    }

    /** HKDF (RFC 5869): extract, then expand. */
    static byte[] hkdf(String algorithm, byte[] ikm, byte[] salt, String info, int length) {
        byte[] prk = hmac(algorithm, salt, ikm);
        byte[] out = new byte[length];
        byte[] block = new byte[0];
        int filled = 0;
        for (int counter = 1; filled < length; counter++) {
            byte[] input = concat(concat(block, utf8(info)), new byte[] {(byte) counter});
            block = hmac(algorithm, prk, input);
            int take = Math.min(block.length, length - filled);
            System.arraycopy(block, 0, out, filled, take);
            filled += take;
        }
        return out;
    }

    static byte[] hkdfSha384(byte[] ikm, byte[] salt, String info, int length) {
        return hkdf("HmacSHA384", ikm, salt, info, length);
    }

    static byte[] digest(String algorithm, byte[] data) {
        try {
            return MessageDigest.getInstance(algorithm).digest(data);
        } catch (GeneralSecurityException error) {
            throw new IllegalStateException(error);
        }
    }

    /** base64url of the SHA-384 of a 32-byte value's bytes. */
    public static String fingerprint(String value) {
        return toBase64Url(digest("SHA-384", decodeSecret(value, SECRET_BYTES)));
    }

    public static boolean matchesFingerprint(String value, String expected) {
        try {
            return constantTimeEquals(fingerprint(value), expected);
        } catch (CryptoException error) {
            return false;
        }
    }

    // ---------------------------------------------------------------- envelopes

    public static Envelope lock(byte[] key, byte[] plaintext, byte[] ad, byte[] iv) {
        byte[] nonce = iv == null ? randomBytes(IV_BYTES) : iv;
        if (key.length != SECRET_BYTES || nonce.length != IV_BYTES) {
            throw refuse("malformed", "A 32-byte key, a 12-byte IV.");
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, nonce));
            cipher.updateAAD(ad);
            return new Envelope(METHOD_AES256GCM, toBase64Url(nonce), toBase64Url(cipher.doFinal(plaintext)));
        } catch (GeneralSecurityException error) {
            throw new IllegalStateException(error);
        }
    }

    /** Opens a locked value, refusing an unknown method before anything else. */
    public static byte[] unlock(byte[] key, Envelope envelope, byte[] ad) {
        if (envelope == null || envelope.m() == null || envelope.iv() == null || envelope.ct() == null) {
            throw refuse("malformed", "Not a locked value.");
        }
        if (!envelope.m().equals(METHOD_AES256GCM)) {
            throw refuse("unknown_method", "Unknown method \"" + envelope.m() + "\".");
        }
        byte[] iv = fromBase64Url(envelope.iv());
        byte[] ct = fromBase64Url(envelope.ct());
        if (key.length != SECRET_BYTES || iv.length != IV_BYTES || ct.length < 16) {
            throw refuse("malformed", "Not a locked value.");
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.DECRYPT_MODE, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, iv));
            cipher.updateAAD(ad);
            return cipher.doFinal(ct);
        } catch (AEADBadTagException error) {
            throw refuse("wrong_key", "The locked value did not open.");
        } catch (GeneralSecurityException error) {
            throw new IllegalStateException(error);
        }
    }

    // ---------------------------------------------------------------- the API key

    public static String formatApiKey(String keyId, String sent, String kept) {
        if (!KEY_ID.matcher(keyId).matches() || !HALF.matcher(sent).matches() || !HALF.matcher(kept).matches()) {
            throw refuse("malformed", "Not an API key's parts.");
        }
        decodeSecret(sent, SECRET_BYTES);
        decodeSecret(kept, SECRET_BYTES);
        return "mf_" + keyId + "." + sent + "." + kept;
    }

    /** An Authorization header as our API reads it: null when it does not parse. */
    public record Credential(boolean whole, String keyId, String sent) {}

    public static Credential readCredential(String header) {
        if (header == null || !header.startsWith("Bearer mf_")) {
            return null;
        }
        String rest = header.substring("Bearer mf_".length());
        if (rest.chars().anyMatch(Character::isWhitespace)) {
            return null;
        }
        String[] parts = rest.split("\\.", -1);
        if (!KEY_ID.matcher(parts[0]).matches()) {
            return null;
        }
        if (parts.length >= 3) {
            return new Credential(true, parts[0], null);
        }
        if (parts.length != 2 || !HALF.matcher(parts[1]).matches()) {
            return null;
        }
        try {
            decodeSecret(parts[1], SECRET_BYTES);
        } catch (CryptoException error) {
            return null;
        }
        return new Credential(false, parts[0], parts[1]);
    }

    // ---------------------------------------------------------------- the app's secret

    public static byte[] appSecretLockKey(String kept, String keyId) {
        return hkdfSha384(decodeSecret(kept, SECRET_BYTES), utf8(keyId), label("app-secret"), SECRET_BYTES);
    }

    public static byte[] appSecretAd(String appId, String keyId) {
        return utf8(appId + "\n" + keyId);
    }

    public static Envelope lockAppSecret(String appId, String keyId, String kept, byte[] secret, byte[] iv) {
        if (secret.length != SECRET_BYTES) {
            throw refuse("malformed", "An app's secret is 32 bytes.");
        }
        return lock(appSecretLockKey(kept, keyId), secret, appSecretAd(appId, keyId), iv);
    }

    public static byte[] openAppSecret(String appId, String keyId, String kept, Envelope locked) {
        byte[] secret = unlock(appSecretLockKey(kept, keyId), locked, appSecretAd(appId, keyId));
        if (secret.length != SECRET_BYTES) {
            throw refuse("malformed", "An app's secret is 32 bytes.");
        }
        return secret;
    }

    // ---------------------------------------------------------------- a portal's halves

    /** A portal's two one-time halves, base64url: the page's and our API's. */
    public record Halves(String pageHalf, String apiHalf) {}

    public static String newPortalSalt() {
        return toBase64Url(randomBytes(SECRET_BYTES));
    }

    public static Halves portalHalves(byte[] secret, String n) {
        if (secret.length != SECRET_BYTES) {
            throw refuse("malformed", "An app's secret is 32 bytes.");
        }
        byte[] salt = decodeSecret(n, SECRET_BYTES);
        return new Halves(
                toBase64Url(hkdfSha384(secret, salt, label("page-half"), SECRET_BYTES)),
                toBase64Url(hkdfSha384(secret, salt, label("api-half"), SECRET_BYTES)));
    }

    private static byte[] joined(Halves halves) {
        return concat(decodeSecret(halves.pageHalf(), SECRET_BYTES), decodeSecret(halves.apiHalf(), SECRET_BYTES));
    }

    public static byte[] shareLockKey(Halves halves) {
        return hkdfSha384(joined(halves), new byte[0], label("share-lock"), SECRET_BYTES);
    }

    public static Envelope lockShareKey(Halves halves, byte[] shareKey, byte[] iv) {
        if (shareKey.length != SECRET_BYTES) {
            throw refuse("malformed", "A share's key is 32 bytes.");
        }
        return lock(shareLockKey(halves), shareKey, new byte[0], iv);
    }

    public static byte[] openShareKey(Halves halves, Envelope locked) {
        byte[] shareKey = unlock(shareLockKey(halves), locked, new byte[0]);
        if (shareKey.length != SECRET_BYTES) {
            throw refuse("malformed", "A share's key is 32 bytes.");
        }
        return shareKey;
    }

    // ---------------------------------------------------------------- Parallax's link format

    /** Parallax's deriveLinkKeys: HKDF-SHA-256 into a wrap key and an auth key. */
    public static List<byte[]> parallaxLinkKeys(byte[] key, String linkId) {
        if (key.length != SECRET_BYTES) {
            throw refuse("malformed", "A link's key is 32 bytes.");
        }
        byte[] salt = utf8(PARALLAX_DOMAIN + ":link-salt:" + linkId);
        return List.of(
                hkdf("HmacSHA256", key, salt, PARALLAX_DOMAIN + ":link-wrap", SECRET_BYTES),
                hkdf("HmacSHA256", key, salt, PARALLAX_DOMAIN + ":link-auth", SECRET_BYTES));
    }

    public static String parallaxVerifier(byte[] key, String linkId) {
        return toHex(digest("SHA-256", parallaxLinkKeys(key, linkId).get(1)));
    }

    public static byte[] grantWrapKey(String grantKeyHex, String grantLinkId) {
        byte[] key = fromHex(grantKeyHex);
        if (key.length != SECRET_BYTES) {
            throw refuse("malformed", "A link's key is 64 hex.");
        }
        return parallaxLinkKeys(key, grantLinkId).get(0);
    }

    public static byte[] sessionWrapAd(String linkId) {
        return utf8(PARALLAX_DOMAIN + ":wrapped-grant:" + linkId);
    }

    /** A session's link: its id, its key (64 hex, never sent to our API), the verifier, and the wrapped share key. */
    public record SessionLink(String id, String key, String verifier, Envelope wrapped) {
        @Override
        public String toString() {
            return "SessionLink(" + id + ")";
        }
    }

    public static SessionLink newSessionLink(byte[] shareKey, String linkId, byte[] key, byte[] iv) {
        if (shareKey.length != SECRET_BYTES) {
            throw refuse("malformed", "A share's key is 32 bytes.");
        }
        String id = linkId == null ? randomBase32(16) : linkId;
        if (!LINK_ID.matcher(id).matches()) {
            throw refuse("malformed", "Not a link id.");
        }
        byte[] linkKey = key == null ? randomBytes(SECRET_BYTES) : key;
        Envelope wrapped = lock(parallaxLinkKeys(linkKey, id).get(0), shareKey, sessionWrapAd(id), iv);
        return new SessionLink(id, toHex(linkKey), parallaxVerifier(linkKey, id), wrapped);
    }

    public static byte[] openSessionLink(String linkId, String keyHex, Envelope wrapped) {
        return unlock(parallaxLinkKeys(fromHex(keyHex), linkId).get(0), wrapped, sessionWrapAd(linkId));
    }

    // ---------------------------------------------------------------- the keyed code

    public static byte[] sessionCodeKey(Halves halves) {
        return hkdfSha384(joined(halves), new byte[0], label("session-code"), CODE_KEY_BYTES);
    }

    /** The link as a start sends it: everything but its key. */
    public record StartLink(String id, String verifier, Envelope wrapped) {}

    public static String startBodyText(StartLink link, String mode) {
        return String.join("\n", link.id(), link.verifier(), link.wrapped().m(), link.wrapped().iv(), link.wrapped().ct(), mode);
    }

    public static String startBodyHash(StartLink link, String mode) {
        return toBase64Url(digest("SHA-384", utf8(startBodyText(link, mode))));
    }

    public static String sessionCodeMessage(String account, StartLink link, String mode, long at, String nonce) {
        if (at < 0) {
            throw refuse("malformed", "A time in whole seconds.");
        }
        return String.join("\n", SESSION_CODE_V1, account, link.id(), startBodyHash(link, mode), Long.toString(at), nonce);
    }

    /** The code that proves a start: when, a nonce, and the HMAC-SHA-384 of the message. */
    public record KeyedCode(long at, String nonce, String mac) {}

    public static KeyedCode sessionCode(byte[] codeKey, String account, StartLink link, String mode, Long at, String nonce) {
        long when = at == null ? System.currentTimeMillis() / 1000 : at;
        String once = nonce == null ? toBase64Url(randomBytes(16)) : nonce;
        String message = sessionCodeMessage(account, link, mode, when, once);
        return new KeyedCode(when, once, toBase64Url(hmac("HmacSHA384", codeKey, utf8(message))));
    }

    public static boolean checkSessionCode(byte[] codeKey, String account, StartLink link, String mode, KeyedCode code) {
        try {
            return constantTimeEquals(sessionCode(codeKey, account, link, mode, code.at(), code.nonce()).mac(), code.mac());
        } catch (CryptoException error) {
            return false;
        }
    }

    // ---------------------------------------------------------------- the start token

    public static String startToken(byte[] secret, String appId) {
        if (secret.length != SECRET_BYTES) {
            throw refuse("malformed", "An app's secret is 32 bytes.");
        }
        return toBase64Url(hkdfSha384(secret, utf8(appId), label("start-token"), SECRET_BYTES));
    }

    public static void checkStartToken(long currentVersion, String currentFingerprint, long secretVersion, String token) {
        if (secretVersion != currentVersion) {
            throw refuse("secret_replaced", "This app's secret was replaced. Start sessions with the current secret.");
        }
        if (!matchesFingerprint(token, currentFingerprint)) {
            throw refuse("mismatch", "The start token does not match.");
        }
    }

    // ---------------------------------------------------------------- Standard Webhooks

    private static byte[] webhookKey(String secret) {
        if (!secret.startsWith("whsec_")) {
            throw refuse("malformed", "A webhook secret starts whsec_.");
        }
        byte[] key;
        try {
            key = Base64.getDecoder().decode(secret.substring("whsec_".length()));
        } catch (IllegalArgumentException error) {
            throw refuse("malformed", "Not base64.");
        }
        if (key.length < 24 || key.length > 64) {
            throw refuse("malformed", "A webhook secret is 24 to 64 bytes.");
        }
        return key;
    }

    public static String signWebhook(String secret, String id, String timestamp, String body) {
        return "v1," + Base64.getEncoder().encodeToString(hmac("HmacSHA256", webhookKey(secret), utf8(id + "." + timestamp + "." + body)));
    }

    public static void verifyWebhook(List<String> secrets, String id, String timestamp, String signature, String body, long now) {
        if (!timestamp.matches("\\d+") || timestamp.length() > 18 || Math.abs(now - Long.parseLong(timestamp)) > WEBHOOK_TOLERANCE_SECONDS) {
            throw refuse("too_old", "The webhook's timestamp is too old or too new.");
        }
        for (String secret : secrets) {
            String expected = signWebhook(secret, id, timestamp, body);
            for (String candidate : signature.split(" ")) {
                if (!candidate.isEmpty() && constantTimeEquals(candidate, expected)) {
                    return;
                }
            }
        }
        throw refuse("mismatch", "No webhook signature matched.");
    }
}
