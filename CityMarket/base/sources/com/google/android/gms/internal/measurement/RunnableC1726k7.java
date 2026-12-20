package com.google.android.gms.internal.measurement;

import S5.C1178s3;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1726k7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1743l7 f18117b;

    public RunnableC1726k7(C1743l7 c1743l7, long j10) {
        this.f18116a = j10;
        Objects.requireNonNull(c1743l7);
        this.f18117b = c1743l7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1743l7 c1743l7 = this.f18117b;
        c1743l7.g();
        c1743l7.k();
        C1178s3 c1178s3 = c1743l7.f7124a;
        S5.N2 n10 = c1178s3.f7580f;
        C1178s3.m(n10);
        long j10 = this.f18116a;
        n10.f7003n.b(Long.valueOf(j10), "Activity paused, time");
        Y6 y10 = c1743l7.f18139g;
        C1178s3 c1178s4 = y10.f7124a;
        c1178s4.f7585k.getClass();
        y10.f17836b = new X6(y10, System.currentTimeMillis(), j10);
        C1743l7 c1743l8 = c1178s4.f7582h;
        C1178s3.l(c1743l8);
        c1743l8.g();
        c1743l8.k();
        c1743l8.f18135c.postDelayed(y10.f17836b, 2000L);
        if (c1178s3.f7578d.u()) {
            c1743l7.f18138f.f17878d.d();
        }
    }
}
