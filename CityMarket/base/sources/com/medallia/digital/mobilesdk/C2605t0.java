package com.medallia.digital.mobilesdk;

import android.app.ActivityManager;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2605t0 extends R2<Long> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f25306k = 100;

    public C2605t0(Q2 q10, M m10) {
        super(q10, m10);
    }

    private long s() {
        ActivityManager.MemoryInfo memoryInfoH = this.f24278g.h();
        if (memoryInfoH == null) {
            J1.c("MemoryInfo is null");
            return 0L;
        }
        long j10 = memoryInfoH.totalMem;
        long j11 = j10 - memoryInfoH.availMem;
        if (j11 == 0) {
            return 0L;
        }
        return (long) ((j11 / j10) * 100.0d);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24357d;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Long j() {
        long jS = s();
        Locale locale = Locale.US;
        J1.b("Collectors > Used memory: " + jS + "%");
        return Long.valueOf(jS);
    }
}
