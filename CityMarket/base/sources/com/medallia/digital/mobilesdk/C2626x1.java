package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2626x1 extends R2<String> {
    public C2626x1(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String s() {
        N n10 = this.f24278g;
        if (n10 != null) {
            return n10.g().toString();
        }
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24363j;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strS = s();
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > Language : ", strS));
        return strS;
    }
}
