package com.medallia.digital.mobilesdk;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
class X3 extends R2<String> {
    public X3(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String s() {
        try {
            return this.f24278g.b().getTimeZone().getDisplayName(false, 0);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24364k;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strS = s();
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > Timezone : ", strS));
        return strS;
    }
}
