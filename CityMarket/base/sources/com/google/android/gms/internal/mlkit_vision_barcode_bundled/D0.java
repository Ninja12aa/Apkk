package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D0 extends G0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19135e;

    public D0(byte[] bArr, int i10, int i11) {
        super(bArr);
        H0.w(i10, i10 + i11, bArr.length);
        this.f19134d = i10;
        this.f19135e = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G0
    public final int C() {
        return this.f19134d;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final byte b(int i10) {
        H0.A(i10, this.f19135e);
        return this.f19145c[this.f19134d + i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final byte c(int i10) {
        return this.f19145c[this.f19134d + i10];
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final int e() {
        return this.f19135e;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.G0, com.google.android.gms.internal.mlkit_vision_barcode_bundled.H0
    public final void f(int i10, byte[] bArr, int i11, int i12) {
        System.arraycopy(this.f19145c, this.f19134d + i10, bArr, i11, i12);
    }
}
