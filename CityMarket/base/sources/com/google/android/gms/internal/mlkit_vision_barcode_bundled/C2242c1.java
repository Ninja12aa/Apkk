package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2242c1 implements L1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2242c1 f19224a = new C2242c1();

    private C2242c1() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1
    public final K1 a(Class cls) {
        if (!AbstractC2272i1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (K1) AbstractC2272i1.f(cls.asSubclass(AbstractC2272i1.class)).q(3, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.L1
    public final boolean b(Class cls) {
        return AbstractC2272i1.class.isAssignableFrom(cls);
    }
}
