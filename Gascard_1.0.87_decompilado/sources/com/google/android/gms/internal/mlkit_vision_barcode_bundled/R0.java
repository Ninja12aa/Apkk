package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class R0 extends S0 {
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S0
    public final double a(long j, Object obj) {
        return Double.longBitsToDouble(this.f6767a.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S0
    public final float b(long j, Object obj) {
        return Float.intBitsToFloat(this.f6767a.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S0
    public final void c(Object obj, long j, boolean z3) {
        if (T0.f6776g) {
            T0.c(obj, j, z3 ? (byte) 1 : (byte) 0);
        } else {
            T0.d(obj, j, z3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S0
    public final void d(Object obj, long j, byte b6) {
        if (T0.f6776g) {
            T0.c(obj, j, b6);
        } else {
            T0.d(obj, j, b6);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S0
    public final void e(Object obj, long j, double d6) {
        this.f6767a.putLong(obj, j, Double.doubleToLongBits(d6));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S0
    public final void f(Object obj, long j, float f2) {
        this.f6767a.putInt(obj, j, Float.floatToIntBits(f2));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S0
    public final boolean g(long j, Object obj) {
        if (T0.f6776g) {
            return T0.m(j, obj);
        }
        return T0.n(j, obj);
    }
}
