package com.google.android.gms.internal.measurement;

import S5.C1178s3;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1642f7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f18007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1693i7 f18008b;

    public RunnableC1642f7(C1693i7 c1693i7, long j10) {
        this.f18007a = j10;
        Objects.requireNonNull(c1693i7);
        this.f18008b = c1693i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1693i7 c1693i7 = this.f18008b;
        S5.E0 e10 = c1693i7.f7124a.f7588n;
        C1178s3.j(e10);
        e10.j(this.f18007a);
        c1693i7.f18068e = null;
    }
}
