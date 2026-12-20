package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class R2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Unsafe f17663a;

    public R2(Unsafe unsafe) {
        this.f17663a = unsafe;
    }

    public abstract boolean a(long j10, Object obj);

    public abstract void b(Object obj, long j10, boolean z10);

    public abstract float c(long j10, Object obj);

    public abstract void d(Object obj, long j10, float f10);

    public abstract double e(long j10, Object obj);

    public abstract void f(Object obj, long j10, double d10);
}
