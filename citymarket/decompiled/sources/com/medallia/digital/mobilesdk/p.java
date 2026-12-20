package com.medallia.digital.mobilesdk;

import android.content.pm.ApplicationInfo;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class p extends w5<String> {
    protected p(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private String s() {
        ApplicationInfo a10 = this.f24722g.a();
        if (a10 == null) {
            z3.c("Context is null");
            return null;
        }
        int i10 = a10.labelRes;
        if (i10 != 0) {
            return g4.c().b().getString(i10);
        }
        CharSequence charSequence = a10.nonLocalizedLabel;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24304o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String s10 = s();
        z3.b(String.format(Locale.US, "Collectors > App name : %s", s10));
        return s10;
    }
}
