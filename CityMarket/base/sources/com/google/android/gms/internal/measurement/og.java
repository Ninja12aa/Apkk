package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class og extends AbstractC1870t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final mg f18216d = new mg();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f18217c = new AtomicLong(-1);

    @Override // com.google.android.gms.internal.measurement.AbstractC1870t
    public final void a() {
        AtomicLong atomicLong = this.f18217c;
        atomicLong.set(Math.max(-atomicLong.get(), 0L));
    }
}
