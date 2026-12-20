package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
class K2 extends R2<String> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f23921k = "Android";

    public K2(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String s() {
        return f23921k;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24359f;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strS = s();
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > Os name: ", strS));
        return strS;
    }
}
