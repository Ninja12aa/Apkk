package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class N3 extends AbstractC2272i1 implements O1 {
    private static final N3 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";

    static {
        N3 n10 = new N3();
        zzb = n10;
        AbstractC2272i1.j(N3.class, n10);
    }

    private N3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new N3();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new M3(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
