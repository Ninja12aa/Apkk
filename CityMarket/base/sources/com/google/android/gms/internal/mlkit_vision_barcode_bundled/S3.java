package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class S3 extends AbstractC2272i1 implements O1 {
    private static final S3 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private String zzg = "";

    static {
        S3 s10 = new S3();
        zzb = s10;
        AbstractC2272i1.j(S3.class, s10);
    }

    private S3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", Q3.f19177a, "zzg"});
        }
        if (i11 == 3) {
            return new S3();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new R3(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
