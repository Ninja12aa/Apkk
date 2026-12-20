package com.medallia.digital.mobilesdk;

import android.text.TextUtils;
import com.fasterxml.jackson.core.JsonFactory;
import org.apache.commons.io.IOUtils;
import org.json.JSONObject;

/* loaded from: classes3.dex */
final class j3 {

    /* renamed from: a, reason: collision with root package name */
    public static final int f23709a = 2;

    /* renamed from: b, reason: collision with root package name */
    public static final int f23710b = 4095;

    /* renamed from: c, reason: collision with root package name */
    public static final int f23711c = 255;

    /* renamed from: d, reason: collision with root package name */
    public static final int f23712d = 127;

    /* renamed from: e, reason: collision with root package name */
    public static final int f23713e = 32;

    /* renamed from: f, reason: collision with root package name */
    public static final int f23714f = 15;

    j3() {
    }

    protected static Object a(Object obj) {
        return obj != null ? obj : JSONObject.NULL;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0035. Please report as an issue. */
    protected static String b(String str) {
        String str2;
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length * 2);
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt > 4095) {
                str2 = "\\u";
            } else if (charAt > 255) {
                str2 = "\\u0";
            } else {
                if (charAt <= 127) {
                    if (charAt < ' ') {
                        switch (charAt) {
                            case '\b':
                                sb2.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                                charAt = 'b';
                                break;
                            case '\t':
                                sb2.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                                charAt = 't';
                                break;
                            case '\n':
                                sb2.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                                charAt = 'n';
                                break;
                            case 11:
                            default:
                                if (charAt <= 15) {
                                    str2 = "\\u000";
                                    break;
                                }
                                break;
                            case '\f':
                                sb2.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                                charAt = 'f';
                                break;
                            case '\r':
                                sb2.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                                charAt = 'r';
                                break;
                        }
                    } else {
                        char c10 = JsonFactory.DEFAULT_QUOTE_CHAR;
                        if (charAt != '\"') {
                            c10 = '\'';
                            if (charAt != '\'') {
                                if (charAt == '\\') {
                                    sb2.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                                    sb2.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                                }
                            }
                        }
                        sb2.append(IOUtils.DIR_SEPARATOR_WINDOWS);
                        sb2.append(c10);
                    }
                    sb2.append(charAt);
                }
                str2 = "\\u00";
            }
            sb2.append(str2);
            sb2.append(Integer.toHexString(charAt));
        }
        return sb2.toString();
    }

    protected static String c(String str) {
        if (str != null) {
            str = str.replace(IOUtils.LINE_SEPARATOR_UNIX, "\\n");
        }
        if (str == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        return "\"" + str + "\"";
    }

    protected static String d(String str) {
        if (str != null) {
            str = b(str);
        }
        if (str == null) {
            return com.google.maps.android.BuildConfig.TRAVIS;
        }
        return "\"" + str + "\"";
    }

    protected static String e(String str) {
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

    protected static String a(String str) {
        return str != null ? str.replace("\"", "\\\"") : str;
    }

    protected static String a(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str.replace(z10 ? "'" : "%27", z10 ? "%27" : "'");
    }
}
