package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class b4 extends AbstractC2272i1 implements O1 {
    private static final b4 zzb;
    private int zzd;
    private V3 zzj;
    private byte zzk = 2;
    private InterfaceC2302o1 zze = C2277j1.f19252d;
    private InterfaceC2297n1 zzf = C2232a1.f19220d;
    private boolean zzg = true;
    private String zzh = "";
    private String zzi = "";

    static {
        b4 b4Var = new b4();
        zzb = b4Var;
        AbstractC2272i1.j(b4.class, b4Var);
    }

    private b4() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0006\u0000\u0001\u0001\u000f\u0006\u0000\u0002\u0001\u0001\u0016\u0002\u0013\u0003ဇ\u0000\u0004ဈ\u0001\u0005ဈ\u0002\u000fᐉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new b4();
        }
        Z3 z10 = null;
        if (i11 == 4) {
            return new a4(z10);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzk = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
