package com.medallia.digital.mobilesdk;

import android.content.pm.ApplicationInfo;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class o extends w5<String> {
    protected o(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private String s() {
        ApplicationInfo a10 = this.f24722g.a();
        if (a10 != null) {
            return a10.packageName;
        }
        z3.c("ApplicationInfo is null");
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24305p;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String s10 = s();
        z3.b(String.format(Locale.US, "Collectors > App id : %s", s10));
        return s10;
    }
}
