package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC1692i6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f18062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f18064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f18065d;

    public AbstractRunnableC1692i6(C1860s6 c1860s6, boolean z10) {
        Objects.requireNonNull(c1860s6);
        this.f18065d = c1860s6;
        p370x5.b bVar = c1860s6.f18336a;
        bVar.getClass();
        this.f18062a = System.currentTimeMillis();
        bVar.getClass();
        this.f18063b = SystemClock.elapsedRealtime();
        this.f18064c = z10;
    }

    public abstract void a();

    public void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1860s6 c1860s6 = this.f18065d;
        if (c1860s6.f18341f) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e10) {
            c1860s6.b(e10, false, this.f18064c);
            b();
        }
    }
}
