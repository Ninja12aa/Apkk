package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.b3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2239b3 extends AbstractC2272i1 implements O1 {
    private static final C2239b3 zzb;
    private int zzd;
    private int zze;
    private long zzf;

    static {
        C2239b3 c2239b3 = new C2239b3();
        zzb = c2239b3;
        AbstractC2272i1.j(C2239b3.class, c2239b3);
    }

    private C2239b3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", C2244c3.f19225a, "zzf"});
        }
        if (i11 == 3) {
            return new C2239b3();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new C2234a3(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
