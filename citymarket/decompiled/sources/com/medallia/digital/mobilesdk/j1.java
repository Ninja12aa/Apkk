package com.medallia.digital.mobilesdk;

import android.app.ActivityManager;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class j1 extends w5<String> {
    protected j1(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private double s() {
        ActivityManager.MemoryInfo g10 = this.f24722g.g();
        if (g10 == null) {
            z3.c("MemoryInfo is null");
            return 0.0d;
        }
        long j10 = g10.availMem;
        if (j10 == 0) {
            return 0.0d;
        }
        return j10;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24290a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String b10 = l1.b(s());
        z3.b(String.format(Locale.US, "Collectors > Device free memory: %s", b10));
        return b10;
    }
}
