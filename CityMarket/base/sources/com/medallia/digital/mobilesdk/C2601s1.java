package com.medallia.digital.mobilesdk;

import android.util.Base64;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2601s1 {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            return b(str.split("\\.")[0]);
        } catch (Exception e10) {
            J1.f(e10.getMessage());
            return null;
        }
    }

    private static String b(String str) {
        try {
            return new String(Base64.decode(str, 8), "UTF-8");
        } catch (Exception e10) {
            J1.f(e10.getMessage());
            return null;
        }
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        try {
            return b(str.split("\\.")[1]);
        } catch (Exception e10) {
            J1.f(e10.getMessage());
            return null;
        }
    }
}
