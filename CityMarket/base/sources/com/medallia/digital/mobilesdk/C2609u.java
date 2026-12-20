package com.medallia.digital.mobilesdk;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2609u extends R2<String> {
    public C2609u(Q2 q10, M m10) {
        super(q10, m10);
    }

    private String s() {
        try {
            PackageManager packageManagerI = this.f24278g.i();
            PackageInfo packageInfo = packageManagerI != null ? packageManagerI.getPackageInfo(S1.c().b().getPackageName(), 0) : null;
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            J1.c(e10.getMessage());
        }
        J1.c("Context is null");
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24370q;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strS = s();
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > App version : ", strS));
        return strS;
    }
}
