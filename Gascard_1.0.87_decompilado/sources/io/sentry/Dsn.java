package io.sentry;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Dsn {

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f8499e = Pattern.compile("^o(\\d+)\\.");

    /* renamed from: a, reason: collision with root package name */
    public final String f8500a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8501b;

    /* renamed from: c, reason: collision with root package name */
    public final URI f8502c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8503d;

    public Dsn(String str) {
        String substring;
        String substring2;
        String substring3;
        int indexOf;
        String substring4;
        int parseInt;
        io.sentry.util.a.s("The DSN is required.", str);
        String trim = str.trim();
        if (!trim.isEmpty()) {
            try {
                int indexOf2 = trim.indexOf("://");
                if (indexOf2 >= 0) {
                    String substring5 = trim.substring(0, indexOf2);
                    if (!"http".equalsIgnoreCase(substring5) && !"https".equalsIgnoreCase(substring5)) {
                        throw new IllegalArgumentException("Invalid DSN: Invalid scheme '" + substring5 + "'.");
                    }
                    int i6 = indexOf2 + 3;
                    int indexOf3 = trim.indexOf(64, i6);
                    if (indexOf3 >= 0) {
                        String substring6 = trim.substring(i6, indexOf3);
                        int indexOf4 = substring6.indexOf(58);
                        if (indexOf4 < 0) {
                            substring = substring6;
                        } else {
                            substring = substring6.substring(0, indexOf4);
                        }
                        this.f8501b = substring;
                        if (indexOf4 < 0) {
                            substring2 = null;
                        } else {
                            substring2 = substring6.substring(indexOf4 + 1);
                        }
                        this.f8500a = substring2;
                        if (!substring.isEmpty()) {
                            int i7 = indexOf3 + 1;
                            int indexOf5 = trim.indexOf(63, i7);
                            int indexOf6 = trim.indexOf(35, i7);
                            if (indexOf6 >= 0 && (indexOf5 < 0 || indexOf6 < indexOf5)) {
                                indexOf5 = indexOf6;
                            }
                            if (indexOf5 < 0) {
                                substring3 = trim.substring(i7);
                            } else {
                                substring3 = trim.substring(i7, indexOf5);
                            }
                            int indexOf7 = substring3.indexOf(47);
                            if (indexOf7 >= 0) {
                                String substring7 = substring3.substring(0, indexOf7);
                                if (substring7.startsWith("[")) {
                                    indexOf = substring7.indexOf(58, substring7.indexOf(93));
                                } else {
                                    indexOf = substring7.indexOf(58);
                                }
                                if (indexOf < 0) {
                                    substring4 = substring7;
                                } else {
                                    substring4 = substring7.substring(0, indexOf);
                                }
                                if (indexOf < 0) {
                                    parseInt = -1;
                                } else {
                                    String substring8 = substring7.substring(indexOf + 1);
                                    try {
                                        parseInt = Integer.parseInt(substring8);
                                    } catch (NumberFormatException e5) {
                                        throw new IllegalArgumentException("Invalid DSN: Invalid port '" + substring8 + "'.", e5);
                                    }
                                }
                                int i8 = parseInt;
                                String substring9 = substring3.substring(indexOf7);
                                if (substring9.contains("//")) {
                                    StringBuilder sb = new StringBuilder(substring9.length());
                                    char c6 = 0;
                                    for (int i9 = 0; i9 < substring9.length(); i9++) {
                                        char charAt = substring9.charAt(i9);
                                        if (charAt != '/' || c6 != '/') {
                                            sb.append(charAt);
                                            c6 = charAt;
                                        }
                                    }
                                    substring9 = sb.toString();
                                }
                                substring9 = substring9.endsWith("/") ? substring9.substring(0, substring9.length() - 1) : substring9;
                                int lastIndexOf = substring9.lastIndexOf(47) + 1;
                                String substring10 = substring9.substring(0, lastIndexOf);
                                if (!substring10.endsWith("/")) {
                                    substring10 = substring10.concat("/");
                                }
                                String substring11 = substring9.substring(lastIndexOf);
                                if (!substring11.isEmpty()) {
                                    String str2 = substring4;
                                    this.f8502c = new URI(substring5, null, str2, i8, substring10 + "api/" + substring11, null, null);
                                    Matcher matcher = f8499e.matcher(str2);
                                    this.f8503d = matcher.find() ? matcher.group(1) : null;
                                    return;
                                }
                                throw new IllegalArgumentException("Invalid DSN: A Project Id is required.");
                            }
                            throw new IllegalArgumentException("Invalid DSN: A Project Id is required.");
                        }
                        throw new IllegalArgumentException("Invalid DSN: No public key provided.");
                    }
                    throw new IllegalArgumentException("Invalid DSN: No public key provided.");
                }
                throw new IllegalArgumentException("Invalid DSN: Missing scheme.");
            } catch (URISyntaxException e6) {
                throw new IllegalArgumentException("Invalid DSN: " + e6.getMessage(), e6);
            }
        }
        throw new IllegalArgumentException("The DSN is empty.");
    }
}
