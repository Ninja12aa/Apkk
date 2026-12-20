package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1625e7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1693i7 f17980a;

    public RunnableC1625e7(C1693i7 c1693i7) {
        Objects.requireNonNull(c1693i7);
        this.f17980a = c1693i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1693i7 c1693i7 = this.f17980a;
        c1693i7.f18068e = c1693i7.f18073j;
    }
}
