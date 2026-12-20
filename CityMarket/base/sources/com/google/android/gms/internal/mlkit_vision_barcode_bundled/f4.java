package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class f4 extends AbstractC2272i1 implements O1 {
    private static final f4 zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private V3 zzg;
    private byte zzh = 2;

    static {
        f4 f4Var = new f4();
        zzb = f4Var;
        AbstractC2272i1.j(f4.class, f4Var);
        new C2267h1(V3.v(), f4Var, f4Var, new C2262g1(null, 13258261, zzhf.zzk, false, false), f4.class);
    }

    private f4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new f4();
        }
        d4 d4Var = null;
        if (i11 == 4) {
            return new e4(d4Var);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzh = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
