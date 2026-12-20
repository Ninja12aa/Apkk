package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class i4 extends AbstractC2272i1 implements O1 {
    private static final i4 zzb;
    private int zzd;
    private C2235b zze;

    static {
        i4 i4Var = new i4();
        zzb = i4Var;
        AbstractC2272i1.j(i4.class, i4Var);
    }

    private i4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0001\u0000\u0001\u000f\u000f\u0001\u0000\u0000\u0000\u000fဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i11 == 3) {
            return new i4();
        }
        g4 g4Var = null;
        if (i11 == 4) {
            return new h4(g4Var);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
