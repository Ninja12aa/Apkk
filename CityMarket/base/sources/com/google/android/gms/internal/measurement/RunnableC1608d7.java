package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1608d7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1574b7 f17961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1574b7 f17962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f17963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f17964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1693i7 f17965e;

    public RunnableC1608d7(C1693i7 c1693i7, C1574b7 c1574b7, C1574b7 c1574b8, long j10, boolean z10) {
        this.f17961a = c1574b7;
        this.f17962b = c1574b8;
        this.f17963c = j10;
        this.f17964d = z10;
        Objects.requireNonNull(c1693i7);
        this.f17965e = c1693i7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17965e.o(this.f17961a, this.f17962b, this.f17963c, this.f17964d, null);
    }
}
