package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class V0 extends X0 {
    @Override // com.google.android.gms.internal.measurement.X0
    public final void b(Object obj, long j, byte b2) {
        if (Y0.f7205f) {
            Y0.a(obj, j, b2);
        } else {
            Y0.b(obj, j, b2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final boolean d(long j, Object obj) {
        return Y0.f7205f ? Y0.m(j, obj) : Y0.n(j, obj);
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final void g(Object obj, long j, boolean z2) {
        if (Y0.f7205f) {
            Y0.a(obj, j, z2 ? (byte) 1 : (byte) 0);
        } else {
            Y0.b(obj, j, z2 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final float h(long j, Object obj) {
        return Float.intBitsToFloat(((Unsafe) this.f7183a).getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final void j(Object obj, long j, float f6) {
        ((Unsafe) this.f7183a).putInt(obj, j, Float.floatToIntBits(f6));
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final double k(long j, Object obj) {
        return Double.longBitsToDouble(((Unsafe) this.f7183a).getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.measurement.X0
    public final void l(Object obj, long j, double d4) {
        ((Unsafe) this.f7183a).putLong(obj, j, Double.doubleToLongBits(d4));
    }
}
