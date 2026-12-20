package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2284k3 extends AbstractC2272i1 implements O1 {
    private static final C2284k3 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        C2284k3 c2284k3 = new C2284k3();
        zzb = c2284k3;
        AbstractC2272i1.j(C2284k3.class, c2284k3);
    }

    private C2284k3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဇ\u0000\u0006ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2284k3();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new C2279j3(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
