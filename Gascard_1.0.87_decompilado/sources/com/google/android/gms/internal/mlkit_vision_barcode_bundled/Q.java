package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Q extends S {

    /* renamed from: Q, reason: collision with root package name */
    public final int f6764Q;

    /* renamed from: X, reason: collision with root package name */
    public final int f6765X;

    public Q(byte[] bArr, int i6, int i7) {
        super(bArr);
        T.s(i6, i6 + i7, bArr.length);
        this.f6764Q = i6;
        this.f6765X = i7;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S, com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final byte d(int i6) {
        T.x(i6, this.f6765X);
        return this.f6766M[this.f6764Q + i6];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S, com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final byte e(int i6) {
        return this.f6766M[this.f6764Q + i6];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S, com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final int g() {
        return this.f6765X;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S, com.google.android.gms.internal.mlkit_vision_barcode_bundled.T
    public final void h(int i6, int i7, int i8, byte[] bArr) {
        System.arraycopy(this.f6766M, this.f6764Q + i6, bArr, i7, i8);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.S
    public final int y() {
        return this.f6764Q;
    }
}
