package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E1 implements L1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L1[] f19140a;

    public E1(L1... l1Arr) {
        this.f19140a = l1Arr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1
    public final K1 a(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            L1 l9 = this.f19140a[i10];
            if (l9.b(cls)) {
                return l9.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1
    public final boolean b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f19140a[i10].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
