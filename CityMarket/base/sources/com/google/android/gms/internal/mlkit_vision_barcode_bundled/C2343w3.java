package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2343w3 extends AbstractC2272i1 implements O1 {
    private static final C2343w3 zzb;
    private int zzd;
    private int zze;
    private int zzf = 100;
    private int zzg;

    static {
        C2343w3 c2343w3 = new C2343w3();
        zzb = c2343w3;
        AbstractC2272i1.j(C2343w3.class, c2343w3);
    }

    private C2343w3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", C2333u3.f19338a, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2343w3();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new C2338v3(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
