package com.multifactor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.multifactor.generated.MultifactorBase;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

/** The package's own facts: no public-key code, Standard Webhooks' published vector, and the install line. */
class SdkTest {
    // Java's public-key classes and the usual packages that do the same.
    private static final Pattern PUBLIC_KEY = Pattern.compile(
            "^import\\s+(static\\s+)?(java\\.security\\.(KeyPair|PublicKey|PrivateKey|Signature|interfaces|spec\\.(EC|RSA|DSA|XEC|EdEC|NamedParameter))"
                    + "|javax\\.crypto\\.KeyAgreement|org\\.bouncycastle|com\\.google\\.crypto\\.tink|org\\.whispersystems|com\\.nimbusds)",
            Pattern.MULTILINE);
    private static final Pattern GET_INSTANCE = Pattern.compile("getInstance\\(\"(RSA|EC|DSA|DH|Ed25519|Ed448|X25519|X448|XDH|ECDH|ML-KEM|ML-DSA)");
    // A secret-named value compared with equals or ==, against anything but a literal.
    private static final Pattern PLAIN = Pattern.compile(
            "\\b(\\w*(?:[Ss]ecret|[Mm]ac|[Ss]ignature|[Tt]oken|[Kk]ey|[Hh]alf|[Ff]ingerprint|[Vv]erifier)\\w*)(?:\\(\\))?\\s*(?:\\.equals\\((?!\")|==\\s*+(?![\"\\d]|null))");

    private static List<String> plainComparisons(String source) {
        Matcher matcher = PLAIN.matcher(source);
        List<String> found = new java.util.ArrayList<>();
        while (matcher.find()) {
            String name = matcher.group(1);
            if (!name.matches("(?i).*(version|id|ids|length|bytes|name|kind|count)")) {
                found.add(matcher.group());
            }
        }
        return found;
    }

    @Test
    void theCheckFindsAPlantedImportAndComparison() {
        assertTrue(PUBLIC_KEY.matcher("import java.security.KeyPair;\n").find());
        assertTrue(PUBLIC_KEY.matcher("import org.bouncycastle.crypto.signers.Ed25519Signer;\n").find());
        assertTrue(GET_INSTANCE.matcher("KeyPairGenerator.getInstance(\"EC\")").find());
        assertEquals(1, plainComparisons("if (expectedMac.equals(mac)) {").size());
        assertEquals(1, plainComparisons("return token == given;").size());
        assertEquals(0, plainComparisons("if (secretVersion == currentVersion) {").size());
        assertEquals(0, plainComparisons("if (key == null) {").size());
    }

    @Test
    void noFileImportsAPublicKeyFunctionOrComparesASecretPlainly() throws IOException {
        try (Stream<Path> paths = Files.walk(Path.of("src/main/java"))) {
            List<Path> sources = paths.filter(path -> path.toString().endsWith(".java")).toList();
            assertFalse(sources.isEmpty());
            for (Path path : sources) {
                String source = Files.readString(path);
                assertFalse(PUBLIC_KEY.matcher(source).find(), path + " imports public-key code");
                assertFalse(GET_INSTANCE.matcher(source).find(), path + " asks for a public-key algorithm");
                assertEquals(List.of(), plainComparisons(source), path.toString());
            }
        }
        String pom = Files.readString(Path.of("pom.xml"));
        assertFalse(pom.contains("bouncycastle") || pom.contains("tink"), "pom.xml depends on public-key code");
    }

    @Test
    void standardWebhooksPublishedVector() throws IOException {
        JsonNode vectors = new ObjectMapper().readTree(new File("../standard-webhooks-vectors.json")).path("vectors");
        for (JsonNode v : vectors) {
            long at = Long.parseLong(v.path("timestamp").asText());
            Map<String, String> headers = Map.of(
                    "Webhook-Id", v.path("id").asText(),
                    "Webhook-Timestamp", v.path("timestamp").asText(),
                    "Webhook-Signature", v.path("signature").asText());
            String body = v.path("body").asText();
            String secret = v.path("secret").asText();
            Webhooks.verify(body, headers, at + 10, secret);
            Webhooks.verify(body, headers, at + 300, secret);
            assertEquals("too_old", assertThrows(Webhooks.WebhookVerificationException.class, () -> Webhooks.verify(body, headers, at + 301, secret)).code());
            assertEquals("too_old", assertThrows(Webhooks.WebhookVerificationException.class, () -> Webhooks.verify(body, headers, at - 301, secret)).code());
            assertEquals("mismatch", assertThrows(Webhooks.WebhookVerificationException.class, () -> Webhooks.verify(body + " ", headers, at, secret)).code());
            assertEquals("mismatch", assertThrows(Webhooks.WebhookVerificationException.class, () -> Webhooks.verify(body, headers, at, "whsec_" + "A".repeat(32))).code());
        }
        assertEquals("malformed", assertThrows(Webhooks.WebhookVerificationException.class, () -> Webhooks.verify("{}", Map.of(), "whsec_x")).code());
    }

    @Test
    void thePackage() throws IOException {
        assertEquals("Java: add com.multifactor:multifactor from Maven Central.", Files.readAllLines(Path.of("README.md")).get(0));
        String pom = Files.readString(Path.of("pom.xml"));
        assertTrue(pom.contains("<groupId>com.multifactor</groupId>") && pom.contains("<artifactId>multifactor</artifactId>"));
        assertTrue(pom.contains("Java: add com.multifactor:multifactor from Maven Central."));
        assertTrue(pom.contains("<maven.compiler.release>17</maven.compiler.release>"));
        String version = Files.readString(Path.of("../VERSION")).trim();
        assertEquals(version, MultifactorBase.VERSION);
        assertTrue(pom.contains("<version>" + version + "</version>"), "pom.xml's version is sdks/VERSION");
    }
}
