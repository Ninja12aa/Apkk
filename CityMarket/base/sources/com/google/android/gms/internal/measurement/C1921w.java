package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1921w extends AbstractC1870t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1887u f18435d = new C1887u();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1904v f18436e = new C1904v();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f18437c = new AtomicInteger();

    @Override // com.google.android.gms.internal.measurement.AbstractC1870t
    public final void a() {
        this.f18437c.decrementAndGet();
    }
}
