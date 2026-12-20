package com.medallia.digital.mobilesdk;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2595r0 extends R2<String> {
    public C2595r0(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (char c10 : charArray) {
            if (z10 && Character.isLetter(c10)) {
                sb2.append(Character.toUpperCase(c10));
                z10 = false;
            } else {
                if (Character.isWhitespace(c10)) {
                    z10 = true;
                }
                sb2.append(c10);
            }
        }
        return sb2.toString();
    }

    private String s() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return str2.startsWith(str) ? a(str2) : Dc.a.m(new StringBuilder(), a(str), " ", str2);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24355b;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strS = s();
        J1.b(B.l.k("Collectors > Model: ", strS));
        return strS;
    }
}
