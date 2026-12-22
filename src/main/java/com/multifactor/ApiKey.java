package com.multifactor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * An API key as the SDK holds it. Every call sends {@code mf_<id>.<sent half>}
 * and nothing more: the kept half never leaves the developer's server, and a whole key is never
 * sent.
 */
public final class ApiKey {
    private static final Pattern WHOLE =
            Pattern.compile("^mf_([a-z2-7]{12})\\.([A-Za-z0-9_-]{43})\\.([A-Za-z0-9_-]{43})$");
    private static final Pattern SENT = Pattern.compile("^mf_([a-z2-7]{12})\\.([A-Za-z0-9_-]{43})$");

    private final String id;
    private final String sent;
    private final String kept;

    private ApiKey(String id, String sent, String kept) {
        this.id = id;
        this.sent = sent;
        this.kept = kept;
    }

    /** Reads a key as given. The message never repeats the key. */
    public static ApiKey parse(String value) {
        String key = value.trim();
        Matcher whole = WHOLE.matcher(key);
        if (whole.matches()) {
            return new ApiKey(whole.group(1), "mf_" + whole.group(1) + "." + whole.group(2), whole.group(3));
        }
        Matcher sent = SENT.matcher(key);
        if (sent.matches()) {
            return new ApiKey(sent.group(1), "mf_" + sent.group(1) + "." + sent.group(2), null);
        }
        throw new IllegalArgumentException(
                "That is not a Multifactor API key. A key starts with mf_; copy it again from the console's API keys page.");
    }

    /** The key's short id, safe to show. */
    public String id() {
        return id;
    }

    /** What every call sends: {@code mf_<id>.<sent half>}. */
    public String sent() {
        return sent;
    }

    /** Whether the SDK holds the whole key, which opens the app's secret. */
    public boolean hasKeptHalf() {
        return kept != null;
    }

    String kept() {
        return kept;
    }

    @Override
    public String toString() {
        return "mf_" + id + ".…";
    }
}
