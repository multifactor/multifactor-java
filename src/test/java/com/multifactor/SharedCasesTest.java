package com.multifactor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

/** Every case of the shared file, read from that file (never copied), through the SDK's own cryptography. */
class SharedCasesTest {
    private static final ObjectMapper JSON = new ObjectMapper();
    private static final JsonNodeFactory NODES = JsonNodeFactory.instance;
    private static final List<String> GROUPS = List.of("api_key", "authorization", "app_secret", "portal", "parallax_link",
            "session_link", "session_code", "start_token", "envelope", "confirm", "webhook", "encoding");

    static JsonNode cases() throws Exception {
        return JSON.readTree(new File("../../packages/shared/lib/crypto/platform/cases.json")).path("cases");
    }

    static Stream<Arguments> every() throws Exception {
        List<Arguments> out = new ArrayList<>();
        Iterator<Map.Entry<String, JsonNode>> groups = cases().fields();
        while (groups.hasNext()) {
            Map.Entry<String, JsonNode> group = groups.next();
            int index = 0;
            for (JsonNode c : group.getValue()) {
                out.add(Arguments.of(group.getKey() + ": " + c.path("name").asText(), group.getKey(), index++, c));
            }
        }
        return out.stream();
    }

    @Test
    void everyGroupHasACheck() throws Exception {
        TreeSet<String> found = new TreeSet<>();
        cases().fieldNames().forEachRemaining(found::add);
        assertEquals(new TreeSet<>(GROUPS), found);
    }

    private static String s(JsonNode node) {
        return node.asText();
    }

    private static byte[] raw(JsonNode node) {
        return Crypto.fromBase64Url(node.asText());
    }

    private static Crypto.Envelope envelope(JsonNode node) {
        return new Crypto.Envelope(node.path("m").asText(null), node.path("iv").asText(null), node.path("ct").asText(null));
    }

    private static JsonNode envelopeJson(Crypto.Envelope envelope) {
        return JSON.valueToTree(envelope.toMap());
    }

    private static Crypto.StartLink link(JsonNode node) {
        return new Crypto.StartLink(s(node.path("id")), s(node.path("verifier")), envelope(node.path("wrapped")));
    }

    /** A step's result, or the code of its refusal. */
    private static JsonNode outcome(Supplier<Object> step) {
        ObjectNode out = NODES.objectNode();
        try {
            out.set("result", JSON.valueToTree(step.get()));
        } catch (Crypto.CryptoException error) {
            out.put("error", error.code());
        }
        return out;
    }

    private static JsonNode expected(JsonNode c) {
        ObjectNode out = NODES.objectNode();
        if (c.has("error")) {
            out.set("error", c.path("error"));
        } else {
            out.set("result", c.path("result"));
        }
        return out;
    }

    private static JsonNode result(Object value) {
        ObjectNode out = NODES.objectNode();
        out.set("result", JSON.valueToTree(value));
        return out;
    }

    /** Compares as JSON text reads back, so an int and a long of one value are the same. */
    private static void same(String what, Object got, Object want) {
        try {
            assertEquals(JSON.readTree(JSON.writeValueAsString(want)), JSON.readTree(JSON.writeValueAsString(got)), what);
        } catch (java.io.IOException error) {
            throw new IllegalStateException(error);
        }
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("every")
    void sharedCase(String name, String group, int index, JsonNode c) {
        JsonNode i = c.path("input");
        JsonNode st = c.path("steps");
        JsonNode r = c.path("result");
        Executable check = switch (group) {
            case "api_key" -> () -> {
                String key = Crypto.formatApiKey(s(i.path("key_id")), s(i.path("sent_half")), s(i.path("kept_half")));
                ApiKey parsed = ApiKey.parse(key);
                same("key", key, st.path("key"));
                same("length", key.length(), st.path("length"));
                same("sent part", parsed.sent(), st.path("sent_part"));
                same("authorization", "Bearer " + parsed.sent(), st.path("authorization"));
                same("kept half", parsed.kept(), i.path("kept_half"));
                same("fingerprint", Crypto.fingerprint(s(i.path("sent_half"))), r.path("sent_half_fingerprint"));
            };
            case "authorization" -> () -> {
                Crypto.Credential credential = Crypto.readCredential(s(i.path("header")));
                ObjectNode got = NODES.objectNode();
                if (credential == null) {
                    got.put("error", "unauthorized");
                } else if (credential.whole()) {
                    got.put("error", "key_sent_whole");
                    got.putObject("result").put("key_id", credential.keyId());
                } else {
                    got.putObject("result").put("key_id", credential.keyId()).put("sent_half", credential.sent());
                }
                ObjectNode want = (ObjectNode) expected(c);
                if (c.has("error") && c.has("result")) {
                    want.set("result", r);
                }
                same("credential", got, want);
            };
            case "app_secret" -> index == 0
                    ? () -> {
                        Crypto.Envelope locked = Crypto.lockAppSecret(s(i.path("app_id")), s(i.path("key_id")), s(i.path("kept_half")), raw(i.path("secret")), raw(i.path("iv")));
                        same("lock", envelopeJson(locked), r.path("lock"));
                        same("lock key", Crypto.toBase64Url(Crypto.appSecretLockKey(s(i.path("kept_half")), s(i.path("key_id")))), st.path("lock_key"));
                        same("associated data", new String(Crypto.appSecretAd(s(i.path("app_id")), s(i.path("key_id")))), st.path("associated_data"));
                        same("opened", Crypto.toBase64Url(Crypto.openAppSecret(s(i.path("app_id")), s(i.path("key_id")), s(i.path("kept_half")), envelope(r.path("lock")))), r.path("opened"));
                    }
                    : () -> same("open", outcome(() -> Crypto.toBase64Url(Crypto.openAppSecret(s(i.path("app_id")), s(i.path("key_id")), s(i.path("kept_half")), envelope(i.path("lock"))))), expected(c));
            case "envelope" -> () -> same("open", outcome(() -> Crypto.toBase64Url(Crypto.openAppSecret(s(i.path("app_id")), s(i.path("key_id")), s(i.path("kept_half")), envelope(i.path("lock"))))), expected(c));
            case "portal" -> index == 0
                    ? () -> {
                        Crypto.Halves halves = Crypto.portalHalves(raw(i.path("secret")), s(i.path("n")));
                        same("halves", List.of(halves.pageHalf(), halves.apiHalf()), List.of(s(st.path("page_half")), s(st.path("api_half"))));
                        byte[] shareKey = Crypto.grantWrapKey(s(i.path("grant_key")), s(i.path("grant_link_id")));
                        same("share key", Crypto.toBase64Url(shareKey), st.path("share_key"));
                        same("share lock key", Crypto.toBase64Url(Crypto.shareLockKey(halves)), st.path("share_lock_key"));
                        same("session code key", Crypto.toBase64Url(Crypto.sessionCodeKey(halves)), st.path("session_code_key"));
                        same("share lock", envelopeJson(Crypto.lockShareKey(halves, shareKey, raw(i.path("iv")))), r.path("share_lock"));
                        same("opened", Crypto.toBase64Url(Crypto.openShareKey(halves, envelope(r.path("share_lock")))), r.path("opened"));
                    }
                    : () -> {
                        Crypto.Halves halves = i.has("secret")
                                ? Crypto.portalHalves(raw(i.path("secret")), s(i.path("n")))
                                : new Crypto.Halves(s(i.path("page_half")), s(i.path("api_half")));
                        same("open", outcome(() -> Crypto.toBase64Url(Crypto.openShareKey(halves, envelope(i.path("share_lock"))))), expected(c));
                    };
            case "parallax_link" -> () -> {
                byte[] key = Crypto.fromHex(s(i.path("key")));
                List<byte[]> keys = Crypto.parallaxLinkKeys(key, s(i.path("link_id")));
                same("salt", st.path("salt"), "parallax-session-sync/v1:link-salt:" + s(i.path("link_id")));
                same("wrap", Crypto.toBase64Url(keys.get(0)), st.path("wrap"));
                same("auth", Crypto.toBase64Url(keys.get(1)), st.path("auth"));
                same("verifier", Crypto.parallaxVerifier(key, s(i.path("link_id"))), r.path("verifier"));
            };
            case "session_link" -> index == 0
                    ? () -> {
                        byte[] key = Crypto.fromHex(s(i.path("key")));
                        Crypto.SessionLink made = Crypto.newSessionLink(raw(i.path("share_key")), s(i.path("link_id")), key, raw(i.path("iv")));
                        same("link", Map.of("id", made.id(), "key", made.key(), "verifier", made.verifier(), "wrapped", made.wrapped().toMap()), r);
                        List<byte[]> keys = Crypto.parallaxLinkKeys(key, s(i.path("link_id")));
                        same("link wrap", Crypto.toBase64Url(keys.get(0)), st.path("link_wrap"));
                        same("link auth", Crypto.toBase64Url(keys.get(1)), st.path("link_auth"));
                        same("associated data", new String(Crypto.sessionWrapAd(s(i.path("link_id")))), st.path("associated_data"));
                        same("opened", Crypto.toBase64Url(Crypto.openSessionLink(made.id(), made.key(), made.wrapped())), i.path("share_key"));
                    }
                    : () -> same("open", outcome(() -> Crypto.toBase64Url(Crypto.openSessionLink(s(i.path("link_id")), s(i.path("key")), envelope(i.path("wrapped"))))), expected(c));
            case "session_code" -> () -> {
                byte[] codeKey = raw(i.path("code_key"));
                Crypto.StartLink start = link(i.path("link"));
                String mode = s(i.path("mode"));
                String account = s(i.path("account"));
                long at = i.path("at").asLong();
                String nonce = s(i.path("nonce"));
                if (index == 0) {
                    same("body text", Crypto.startBodyText(start, mode), st.path("body_text"));
                    same("body hash", Crypto.startBodyHash(start, mode), st.path("body_hash"));
                    same("message", Crypto.sessionCodeMessage(account, start, mode, at, nonce), st.path("message"));
                    Crypto.KeyedCode code = Crypto.sessionCode(codeKey, account, start, mode, at, nonce);
                    same("code", Map.of("at", code.at(), "nonce", code.nonce(), "mac", code.mac()), r);
                    same("checks", Crypto.checkSessionCode(codeKey, account, start, mode, code), true);
                } else {
                    boolean passes = Crypto.checkSessionCode(codeKey, account, start, mode, new Crypto.KeyedCode(at, nonce, s(i.path("mac"))));
                    same("check", passes ? Map.of("result", true) : Map.of("error", "mismatch"), Map.of("error", s(c.path("error"))));
                }
            };
            case "start_token" -> () -> {
                if (!i.has("current_version") && !c.has("error")) {
                    String token = Crypto.startToken(raw(i.path("secret")), s(i.path("app_id")));
                    same("token", token, r.path("start_token"));
                    same("fingerprint", Crypto.fingerprint(token), r.path("fingerprint"));
                } else {
                    String token = i.has("start_token") ? s(i.path("start_token")) : Crypto.startToken(raw(i.path("secret")), s(i.path("app_id")));
                    same("check", outcome(() -> {
                        Crypto.checkStartToken(i.path("current_version").asLong(2), s(i.path("current_fingerprint")), i.path("secret_version").asLong(2), token);
                        return Map.of("accepted", true);
                    }), expected(c));
                }
            };
            case "confirm" -> () -> {
                String value = i.has("app_value") ? s(i.path("app_value")) : s(i.path("receipt"));
                JsonNode print = i.has("app_value_fingerprint") ? i.path("app_value_fingerprint") : i.path("receipt_fingerprint");
                if (!print.isMissingNode()) {
                    Object got = Crypto.matchesFingerprint(value, s(print)) ? Map.of("result", Map.of("confirmed", true)) : Map.of("error", "mismatch");
                    same("confirm", got, expected(c));
                } else if (c.has("error")) {
                    same("fingerprint", outcome(() -> Crypto.fingerprint(value)), expected(c));
                } else {
                    JsonNode want = r.has("app_value_fingerprint") ? r.path("app_value_fingerprint") : r.path("receipt_fingerprint");
                    same("fingerprint", outcome(() -> Crypto.fingerprint(value)), result(want));
                }
            };
            case "webhook" -> () -> {
                String timestamp = i.path("timestamp").asText();
                if (i.has("secret")) {
                    same("signed", st.path("signed"), s(i.path("id")) + "." + timestamp + "." + s(i.path("body")));
                    same("signature", Crypto.signWebhook(s(i.path("secret")), s(i.path("id")), timestamp, s(i.path("body"))), r.path("signature"));
                } else {
                    List<String> secrets = new ArrayList<>();
                    i.path("secrets").forEach(secret -> secrets.add(secret.asText()));
                    same("verify", outcome(() -> {
                        Crypto.verifyWebhook(secrets, s(i.path("id")), timestamp, s(i.path("signature")), s(i.path("body")), i.path("now").asLong());
                        return Map.of("verified", true);
                    }), expected(c));
                }
            };
            case "encoding" -> () -> same("decode", outcome(() -> Crypto.toHex(Crypto.fromBase64Url(s(i.path("text"))))), expected(c));
            default -> () -> fail("the SDK has no check for the group " + group);
        };
        try {
            check.execute();
        } catch (Throwable error) {
            if (error instanceof AssertionError assertion) {
                throw assertion;
            }
            fail(name + " threw " + error, error);
        }
    }
}
