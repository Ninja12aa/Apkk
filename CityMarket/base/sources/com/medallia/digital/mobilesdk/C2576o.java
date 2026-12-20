package com.medallia.digital.mobilesdk;

import android.content.pm.ApplicationInfo;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2576o extends R2<String> {
    public C2576o(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String s() {
        ApplicationInfo applicationInfoA = this.f24278g.a();
        if (applicationInfoA != null) {
            return applicationInfoA.packageName;
        }
        J1.c("ApplicationInfo is null");
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24369p;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strS = s();
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > App id : ", strS));
        return strS;
    }
}
