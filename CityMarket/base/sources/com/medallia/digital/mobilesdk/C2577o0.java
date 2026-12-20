package com.medallia.digital.mobilesdk;

import android.app.ActivityManager;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2577o0 extends R2<String> {
    public C2577o0(Q2 q10, M m10) {
        super(q10, m10);
    }

    private double s() {
        ActivityManager.MemoryInfo memoryInfoH = this.f24278g.h();
        if (memoryInfoH == null) {
            J1.c("MemoryInfo is null");
            return 0.0d;
        }
        long j10 = memoryInfoH.availMem;
        if (j10 == 0) {
            return 0.0d;
        }
        return j10;
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24354a;
    }

    @Override // com.medallia.digital.mobilesdk.R2
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public String j() {
        String strB = C2589q0.b(s());
        Locale locale = Locale.US;
        J1.b(B.l.k("Collectors > Device free memory: ", strB));
        return strB;
    }
}
