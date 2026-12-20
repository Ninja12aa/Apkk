package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class R2 extends AbstractC2272i1 implements O1 {
    private static final R2 zzb;
    private int zzd;
    private String zze = "";
    private int zzf = 1;
    private boolean zzg;
    private int zzh;

    static {
        R2 r10 = new R2();
        zzb = r10;
        AbstractC2272i1.j(R2.class, r10);
    }

    private R2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", Q2.f19176a, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new R2();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new P2(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
