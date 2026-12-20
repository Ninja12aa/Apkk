package com.medallia.digital.mobilesdk;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class v extends w5<String> {
    protected v(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private String s() {
        try {
            PackageManager h10 = this.f24722g.h();
            PackageInfo packageInfo = h10 != null ? h10.getPackageInfo(g4.c().b().getPackageName(), 0) : null;
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            z3.c(e10.getMessage());
        }
        z3.c("Context is null");
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24306q;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String s10 = s();
        z3.b(String.format(Locale.US, "Collectors > App version : %s", s10));
        return s10;
    }
}
