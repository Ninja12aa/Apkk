package com.google.android.gms.internal.measurement;

import S5.C1042a3;
import S5.C1080f1;
import S5.C1178s3;
import android.app.ActivityManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1760m7 extends C1080f1 {
    public C1760m7(C1178s3 c1178s3) {
        super(c1178s3);
    }

    public final void h() {
        g();
        C1178s3 c1178s3 = this.f7124a;
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        p370x5.b bVar = c1178s3.f7585k;
        bVar.getClass();
        if (c1042a3.p(System.currentTimeMillis())) {
            C1042a3 c1042a4 = c1178s3.f7579e;
            C1178s3.k(c1042a4);
            c1042a4.f7197l.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                S5.N2 n10 = c1178s3.f7580f;
                C1178s3.m(n10);
                n10.f7003n.a("Detected application was in foreground");
                bVar.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                bVar.getClass();
                j(jCurrentTimeMillis, SystemClock.elapsedRealtime());
            }
        }
    }

    public final void i(long j10, long j11, boolean z10) {
        g();
        C1178s3 c1178s3 = this.f7124a;
        C1743l7 c1743l7 = c1178s3.f7582h;
        C1178s3.l(c1743l7);
        c1743l7.k();
        C1042a3 c1042a3 = c1178s3.f7579e;
        C1178s3.k(c1042a3);
        if (c1042a3.p(j10)) {
            C1178s3.k(c1042a3);
            c1042a3.f7197l.a(true);
            c1178s3.s().l();
        }
        C1178s3.k(c1042a3);
        c1042a3.f7200o.b(j10);
        S5.V2 v10 = c1042a3.f7197l;
        if (!v10.f7121c) {
            v10.f7121c = true;
            v10.f7122d = v10.f7123e.l().getBoolean(v10.f7119a, v10.f7120b);
        }
        if (v10.f7122d) {
            j(j10, j11);
        }
    }

    public final void j(long j10, long j11) {
        g();
        C1178s3 c1178s3 = this.f7124a;
        if (c1178s3.g()) {
            C1042a3 c1042a3 = c1178s3.f7579e;
            C1178s3.k(c1042a3);
            c1042a3.f7200o.b(j10);
            c1178s3.f7585k.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            S5.N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f7003n.b(Long.valueOf(jElapsedRealtime), "Session started, time");
            long j12 = j10 / 1000;
            Long lValueOf = Long.valueOf(j12);
            S5.R4 r10 = c1178s3.f7587m;
            C1178s3.l(r10);
            r10.v("auto", j10, lValueOf, "_sid");
            C1178s3.k(c1042a3);
            c1042a3.f7201p.b(j12);
            c1042a3.f7197l.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j12);
            C1178s3.l(r10);
            r10.s("auto", "_s", bundle, j10, j11);
            String strA = c1042a3.f7205t.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strA);
            C1178s3.l(r10);
            r10.s("auto", "_ssr", bundle2, j10, j11);
        }
    }
}
