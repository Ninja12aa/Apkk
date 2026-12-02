package com.google.android.gms.internal.auth;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t0 extends v0 {
    @Override // com.google.android.gms.internal.auth.v0
    public final double a(long j, Object obj) {
        return Double.longBitsToDouble(this.f6669a.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.auth.v0
    public final float b(long j, Object obj) {
        return Float.intBitsToFloat(this.f6669a.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.auth.v0
    public final void c(Object obj, long j, boolean z3) {
        if (w0.f6678f) {
            w0.f(obj, j, z3);
        } else {
            w0.g(obj, j, z3);
        }
    }

    @Override // com.google.android.gms.internal.auth.v0
    public final void d(Object obj, long j, double d6) {
        this.f6669a.putLong(obj, j, Double.doubleToLongBits(d6));
    }

    @Override // com.google.android.gms.internal.auth.v0
    public final void e(Object obj, long j, float f2) {
        this.f6669a.putInt(obj, j, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.auth.v0
    public final boolean f(long j, Object obj) {
        if (w0.f6678f) {
            return w0.k(j, obj);
        }
        return w0.l(j, obj);
    }
}
