package com.medallia.digital.mobilesdk;

import android.os.Build;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class q5 extends w5<String> {
    protected q5(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private String s() {
        return Build.VERSION.RELEASE;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24296g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String s10 = s();
        z3.b(String.format(Locale.US, "Collectors > Os version : %s", s10));
        return s10;
    }
}
