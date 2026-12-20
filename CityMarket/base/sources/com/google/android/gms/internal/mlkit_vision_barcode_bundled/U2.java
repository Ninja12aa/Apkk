package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class U2 extends AbstractC2272i1 implements O1 {
    private static final U2 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh = 2;

    static {
        U2 u10 = new U2();
        zzb = u10;
        AbstractC2272i1.j(U2.class, u10);
    }

    private U2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", T2.f19186a, "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new U2();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new S2(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
