package com.usdk.android;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.usdk.android.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2664k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f26222d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f26223e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f26225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26226c;

    private C2664k(String str, String str2, String str3, String str4) {
        this.f26224a = str;
        this.f26225b = str2;
        this.f26226c = str3;
    }

    public static C2664k a(String str) {
        Matcher matcher = f26222d.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String strGroup = matcher.group(1);
        Locale locale = Locale.US;
        String lowerCase = strGroup.toLowerCase(locale);
        String lowerCase2 = matcher.group(2).toLowerCase(locale);
        Matcher matcher2 = f26223e.matcher(str);
        String str2 = null;
        for (int iEnd = matcher.end(); iEnd < str.length(); iEnd = matcher2.end()) {
            matcher2.region(iEnd, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            String strGroup2 = matcher2.group(1);
            if (strGroup2 != null && strGroup2.equalsIgnoreCase("charset")) {
                String strGroup3 = matcher2.group(2);
                if (strGroup3 == null) {
                    strGroup3 = matcher2.group(3);
                } else if (strGroup3.startsWith("'") && strGroup3.endsWith("'") && strGroup3.length() > 2) {
                    strGroup3 = strGroup3.substring(1, strGroup3.length() - 1);
                }
                if (str2 != null && !strGroup3.equalsIgnoreCase(str2)) {
                    return null;
                }
                str2 = strGroup3;
            }
        }
        return new C2664k(str, lowerCase, lowerCase2, str2);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2664k) && ((C2664k) obj).f26224a.equals(this.f26224a);
    }

    public final int hashCode() {
        return this.f26224a.hashCode();
    }

    public final String toString() {
        return this.f26224a;
    }
}
