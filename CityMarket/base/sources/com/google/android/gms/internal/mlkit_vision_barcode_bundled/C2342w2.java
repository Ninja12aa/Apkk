package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.w2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2342w2 extends AbstractC2352y2 {
    public C2342w2(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2352y2
    public final double a(long j10, Object obj) {
        return Double.longBitsToDouble(this.f19359a.getLong(obj, j10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2352y2
    public final float b(long j10, Object obj) {
        return Float.intBitsToFloat(this.f19359a.getInt(obj, j10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2352y2
    public final void c(Object obj, long j10, boolean z10) {
        if (C2357z2.f19381g) {
            C2357z2.b(obj, j10, z10 ? (byte) 1 : (byte) 0);
        } else {
            C2357z2.c(obj, j10, z10 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2352y2
    public final void d(Object obj, long j10, byte b10) {
        if (C2357z2.f19381g) {
            C2357z2.b(obj, j10, b10);
        } else {
            C2357z2.c(obj, j10, b10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2352y2
    public final void e(Object obj, long j10, double d10) {
        this.f19359a.putLong(obj, j10, Double.doubleToLongBits(d10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2352y2
    public final void f(Object obj, long j10, float f10) {
        this.f19359a.putInt(obj, j10, Float.floatToIntBits(f10));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2352y2
    public final boolean g(long j10, Object obj) {
        return C2357z2.f19381g ? C2357z2.q(j10, obj) : C2357z2.r(j10, obj);
    }
}
