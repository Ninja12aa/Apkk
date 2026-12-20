package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.y3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2353y3 extends AbstractC2272i1 implements O1 {
    private static final C2353y3 zzb;
    private int zzd;
    private int zze;

    static {
        C2353y3 c2353y3 = new C2353y3();
        zzb = c2353y3;
        AbstractC2272i1.j(C2353y3.class, c2353y3);
    }

    private C2353y3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new C2353y3();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new C2348x3(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
