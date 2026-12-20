package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2598r3 extends R2<String> {
    public C2598r3(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String s() {
        return "4.11.3";
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24371r;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strS = s();
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > SDK version : ", strS));
        return strS;
    }
}
