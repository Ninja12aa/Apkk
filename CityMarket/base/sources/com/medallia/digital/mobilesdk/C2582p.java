package com.medallia.digital.mobilesdk;

import android.content.pm.ApplicationInfo;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2582p extends R2<String> {
    public C2582p(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String s() {
        ApplicationInfo applicationInfoA = this.f24278g.a();
        if (applicationInfoA == null) {
            J1.c("Context is null");
            return null;
        }
        int i10 = applicationInfoA.labelRes;
        if (i10 != 0) {
            return S1.c().b().getString(i10);
        }
        CharSequence charSequence = applicationInfoA.nonLocalizedLabel;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24368o;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strS = s();
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > App name : ", strS));
        return strS;
    }
}
