package com.google.android.gms.internal.measurement;

import S5.C1042a3;
import S5.C1080f1;
import S5.C1178s3;
import S5.C1198v2;
import android.os.Bundle;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.a7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1557a7 extends C1080f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f17876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17877c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z6 f17878d;

    public C1557a7(C1178s3 c1178s3) {
        super(c1178s3);
        this.f17878d = new Z6(this, this.f7124a);
        this.f7124a.f7585k.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f17876b = jElapsedRealtime;
        this.f17877c = jElapsedRealtime;
    }

    public final boolean h(long j10, boolean z10, boolean z11) {
        g();
        C1178s3 c1178s3 = this.f7124a;
        if (c1178s3.g()) {
            C1042a3 c1042a3 = c1178s3.f7579e;
            C1178s3.k(c1042a3);
            c1178s3.f7585k.getClass();
            c1042a3.f7200o.b(System.currentTimeMillis());
        }
        long j11 = j10 - this.f17876b;
        S5.N2 n10 = c1178s3.f7580f;
        if (!z10 && j11 < 1000) {
            C1178s3.m(n10);
            n10.f7003n.b(Long.valueOf(j11), "Screen exposed for less than 1000 ms. Event not sent. time");
            return false;
        }
        if (!z11) {
            j11 = j10 - this.f17877c;
            this.f17877c = j10;
        }
        C1178s3.m(n10);
        n10.f7003n.b(Long.valueOf(j11), "Recording user engagement, ms");
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j11);
        boolean z12 = !c1178s3.f7578d.u();
        C1693i7 c1693i7 = c1178s3.f7586l;
        C1178s3.l(c1693i7);
        S5.z6.i0(c1693i7.n(z12), bundle, true);
        if (!z11) {
            S5.R4 r10 = c1178s3.f7587m;
            C1178s3.l(r10);
            r10.r("auto", "_e", bundle);
        }
        this.f17876b = j10;
        Z6 z13 = this.f17878d;
        z13.d();
        z13.b(((Long) C1198v2.f7771v0.a(null)).longValue());
        return true;
    }
}
