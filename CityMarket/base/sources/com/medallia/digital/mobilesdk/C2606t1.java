package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2606t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f25307a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f25308b = 4095;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f25309c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f25310d = 127;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f25311e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f25312f = 15;

    public static Object a(Object obj) {
        return obj != null ? obj : JSONObject.NULL;
    }

    public static String a(String str) {
        return str != null ? str.replace("\"", "\\\"") : str;
    }

    public static String a(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str.replace(z10 ? "'" : "%27", z10 ? "%27" : "'");
    }

    public static String b(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length * 2);
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt > 4095) {
                sb2.append("\\u");
                sb2.append(Integer.toHexString(cCharAt));
            } else if (cCharAt > 255) {
                sb2.append("\\u0");
                sb2.append(Integer.toHexString(cCharAt));
            } else if (cCharAt > 127) {
                sb2.append("\\u00");
                sb2.append(Integer.toHexString(cCharAt));
            } else if (cCharAt < ' ') {
                switch (cCharAt) {
                    case '\b':
                        sb2.append("\\b");
                        break;
                    case '\t':
                        sb2.append("\\t");
                        break;
                    case '\n':
                        sb2.append("\\n");
                        break;
                    case 11:
                    default:
                        if (cCharAt > 15) {
                            sb2.append("\\u00");
                            sb2.append(Integer.toHexString(cCharAt));
                        } else {
                            sb2.append("\\u000");
                            sb2.append(Integer.toHexString(cCharAt));
                        }
                        break;
                    case '\f':
                        sb2.append("\\f");
                        break;
                    case '\r':
                        sb2.append("\\r");
                        break;
                }
            } else if (cCharAt == '\"') {
                sb2.append("\\\"");
            } else if (cCharAt == '\'') {
                sb2.append("\\'");
            } else if (cCharAt != '\\') {
                sb2.append(cCharAt);
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static String c(String str) {
        if (str != null) {
            str = str.replace("\n", "\\n");
        }
        return str == null ? "null" : android.support.v4.media.session.c.k("\"", str, "\"");
    }

    public static String d(String str) {
        if (str != null) {
            str = b(str);
        }
        return str == null ? "null" : android.support.v4.media.session.c.k("\"", str, "\"");
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < length; i10++) {
            if (str.charAt(i10) != '\\') {
                sb2.append(str.charAt(i10));
            }
        }
        return sb2.toString();
    }
}
