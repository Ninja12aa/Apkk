package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2328t3 extends AbstractC2272i1 implements O1 {
    private static final C2328t3 zzb;
    private int zzd;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zze = -1;
    private H0 zzh = H0.f19146b;
    private String zzi = "";
    private boolean zzk = true;
    private boolean zzl = true;

    static {
        C2328t3 c2328t3 = new C2328t3();
        zzb = c2328t3;
        AbstractC2272i1.j(C2328t3.class, c2328t3);
    }

    private C2328t3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            C2318r3 c2318r3 = C2318r3.f19315a;
            C2323s3 c2323s3 = C2323s3.f19320a;
            return new X1(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\t᠌\b\n᠌\t\u000bဇ\n", new Object[]{"zzd", "zze", "zzf", "zzg", c2318r3, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", c2323s3, "zzn", c2323s3, "zzo"});
        }
        if (i11 == 3) {
            return new C2328t3();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new C2314q3(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
