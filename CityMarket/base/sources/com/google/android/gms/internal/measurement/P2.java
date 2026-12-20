package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class P2 extends R2 {
    public P2(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.R2
    public final boolean a(long j10, Object obj) {
        return T2.f17709e ? T2.p(j10, obj) : T2.q(j10, obj);
    }

    @Override // com.google.android.gms.internal.measurement.R2
    public final void b(Object obj, long j10, boolean z10) {
        if (T2.f17709e) {
            T2.r(obj, j10, z10);
        } else {
            T2.s(obj, j10, z10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.R2
    public final float c(long j10, Object obj) {
        return Float.intBitsToFloat(this.f17663a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.measurement.R2
    public final void d(Object obj, long j10, float f10) {
        this.f17663a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.measurement.R2
    public final double e(long j10, Object obj) {
        return Double.longBitsToDouble(this.f17663a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.measurement.R2
    public final void f(Object obj, long j10, double d10) {
        this.f17663a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }
}
