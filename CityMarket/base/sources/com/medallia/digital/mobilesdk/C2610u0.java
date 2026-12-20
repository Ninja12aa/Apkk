package com.medallia.digital.mobilesdk;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2610u0 extends R2<String> {
    public C2610u0(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String s() {
        return Build.MANUFACTURER;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24358e;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strS = s();
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > Device vendor : ", strS));
        return strS;
    }
}
