package io.sentry;

import io.sentry.util.Objects;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
final class Dsn {
    private static final Pattern ORG_ID_PATTERN = Pattern.compile("^o(\\d+)\\.");
    private final String orgId;
    private final String path;
    private final String projectId;
    private final String publicKey;
    private final String secretKey;
    private final URI sentryUri;

    public String getProjectId() {
        return this.projectId;
    }

    public String getPath() {
        return this.path;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public String getPublicKey() {
        return this.publicKey;
    }

    public String getOrgId() {
        return this.orgId;
    }

    URI getSentryUri() {
        return this.sentryUri;
    }

    Dsn(String str) throws IllegalArgumentException {
        String trim = ((String) Objects.requireNonNull(str, "The DSN is required.")).trim();
        if (trim.isEmpty()) {
            throw new IllegalArgumentException("The DSN is empty.");
        }
        try {
            int indexOf = trim.indexOf("://");
            if (indexOf < 0) {
                throw new IllegalArgumentException("Invalid DSN: Missing scheme.");
            }
            String substring = trim.substring(0, indexOf);
            if (!"http".equalsIgnoreCase(substring) && !"https".equalsIgnoreCase(substring)) {
                throw new IllegalArgumentException("Invalid DSN: Invalid scheme '" + substring + "'.");
            }
            int i = indexOf + 3;
            int indexOf2 = trim.indexOf(64, i);
            if (indexOf2 < 0) {
                throw new IllegalArgumentException("Invalid DSN: No public key provided.");
            }
            String substring2 = trim.substring(i, indexOf2);
            int indexOf3 = substring2.indexOf(58);
            String substring3 = indexOf3 < 0 ? substring2 : substring2.substring(0, indexOf3);
            this.publicKey = substring3;
            this.secretKey = indexOf3 < 0 ? null : substring2.substring(indexOf3 + 1);
            if (substring3.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: No public key provided.");
            }
            String stripQueryAndFragment = stripQueryAndFragment(trim, indexOf2 + 1);
            int indexOf4 = stripQueryAndFragment.indexOf(47);
            if (indexOf4 < 0) {
                throw new IllegalArgumentException("Invalid DSN: A Project Id is required.");
            }
            String substring4 = stripQueryAndFragment.substring(0, indexOf4);
            int portSeparatorIndex = portSeparatorIndex(substring4);
            String substring5 = portSeparatorIndex < 0 ? substring4 : substring4.substring(0, portSeparatorIndex);
            int parsePort = portSeparatorIndex < 0 ? -1 : parsePort(substring4.substring(portSeparatorIndex + 1));
            String stripTrailingSlash = stripTrailingSlash(collapseSlashes(stripQueryAndFragment.substring(indexOf4)));
            int lastIndexOf = stripTrailingSlash.lastIndexOf(47) + 1;
            String ensureTrailingSlash = ensureTrailingSlash(stripTrailingSlash.substring(0, lastIndexOf));
            this.path = ensureTrailingSlash;
            String substring6 = stripTrailingSlash.substring(lastIndexOf);
            this.projectId = substring6;
            if (substring6.isEmpty()) {
                throw new IllegalArgumentException("Invalid DSN: A Project Id is required.");
            }
            String str2 = substring5;
            this.sentryUri = new URI(substring, null, str2, parsePort, ensureTrailingSlash + "api/" + substring6, null, null);
            this.orgId = extractOrgId(str2);
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Invalid DSN: " + e.getMessage(), e);
        }
    }

    private static int parsePort(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid DSN: Invalid port '" + str + "'.", e);
        }
    }

    private static String stripQueryAndFragment(String str, int i) {
        int indexOf = str.indexOf(63, i);
        int indexOf2 = str.indexOf(35, i);
        if (indexOf2 >= 0 && (indexOf < 0 || indexOf2 < indexOf)) {
            indexOf = indexOf2;
        }
        return indexOf < 0 ? str.substring(i) : str.substring(i, indexOf);
    }

    private static int portSeparatorIndex(String str) {
        if (str.startsWith("[")) {
            return str.indexOf(58, str.indexOf(93));
        }
        return str.indexOf(58);
    }

    private static String collapseSlashes(String str) {
        if (!str.contains("//")) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        char c = 0;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt != '/' || c != '/') {
                sb.append(charAt);
                c = charAt;
            }
        }
        return sb.toString();
    }

    private static String stripTrailingSlash(String str) {
        return str.endsWith("/") ? str.substring(0, str.length() - 1) : str;
    }

    private static String ensureTrailingSlash(String str) {
        return str.endsWith("/") ? str : str + "/";
    }

    private static String extractOrgId(String str) {
        Matcher matcher = ORG_ID_PATTERN.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }
}
