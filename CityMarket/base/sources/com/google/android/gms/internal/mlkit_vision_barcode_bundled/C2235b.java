package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2235b extends AbstractC2272i1 implements O1 {
    private static final C2235b zzb;
    private int zzd;
    private C2250e zze;
    private boolean zzf;

    static {
        C2235b c2235b = new C2235b();
        zzb = c2235b;
        AbstractC2272i1.j(C2235b.class, c2235b);
    }

    private C2235b() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new C2235b();
        }
        j4 j4Var = null;
        if (i11 == 4) {
            return new k4(j4Var);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
