package com.medallia.digital.mobilesdk;

import android.app.ActivityManager;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class o1 extends w5<Long> {

    /* renamed from: k, reason: collision with root package name */
    private static final int f23975k = 100;

    protected o1(v5 v5Var, n0 n0Var) {
        super(v5Var, n0Var);
    }

    private long s() {
        ActivityManager.MemoryInfo g10 = this.f24722g.g();
        if (g10 == null) {
            z3.c("MemoryInfo is null");
            return 0L;
        }
        long j10 = g10.totalMem;
        long j11 = j10 - g10.availMem;
        if (j11 == 0) {
            return 0L;
        }
        return (long) ((j11 / j10) * 100.0d);
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24293d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.w5
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public Long j() {
        long s10 = s();
        z3.b(String.format(Locale.US, "Collectors > Used memory: %d%%", Long.valueOf(s10)));
        return Long.valueOf(s10);
    }
}
