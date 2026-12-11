package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.f6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1065f6 extends AbstractC1081h6 {
    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1081h6
    public final double a(long j, Object obj) {
        return Double.longBitsToDouble(this.f7883a.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1081h6
    public final float b(long j, Object obj) {
        return Float.intBitsToFloat(this.f7883a.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1081h6
    public final void c(Object obj, long j, boolean z2) {
        if (AbstractC1089i6.f7892g) {
            AbstractC1089i6.b(obj, j, z2 ? (byte) 1 : (byte) 0);
        } else {
            AbstractC1089i6.c(obj, j, z2 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1081h6
    public final void d(Object obj, long j, byte b2) {
        if (AbstractC1089i6.f7892g) {
            AbstractC1089i6.b(obj, j, b2);
        } else {
            AbstractC1089i6.c(obj, j, b2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1081h6
    public final void e(Object obj, long j, double d4) {
        this.f7883a.putLong(obj, j, Double.doubleToLongBits(d4));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1081h6
    public final void f(Object obj, long j, float f6) {
        this.f7883a.putInt(obj, j, Float.floatToIntBits(f6));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1081h6
    public final boolean g(long j, Object obj) {
        return AbstractC1089i6.f7892g ? AbstractC1089i6.l(j, obj) : AbstractC1089i6.m(j, obj);
    }
}
