package com.google.android.gms.internal.measurement;

import S5.RunnableC1116j5;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1659g7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1574b7 f18024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f18025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1693i7 f18026c;

    public RunnableC1659g7(C1693i7 c1693i7, C1574b7 c1574b7, long j10) {
        this.f18024a = c1574b7;
        this.f18025b = j10;
        Objects.requireNonNull(c1693i7);
        this.f18026c = c1693i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1574b7 c1574b7 = this.f18024a;
        long j10 = this.f18025b;
        C1693i7 c1693i7 = this.f18026c;
        c1693i7.l(c1574b7, false, j10);
        c1693i7.f18068e = null;
        S5.H5 h5Q = c1693i7.f7124a.q();
        h5Q.g();
        h5Q.h();
        h5Q.v(new RunnableC1116j5(h5Q, null));
    }
}
