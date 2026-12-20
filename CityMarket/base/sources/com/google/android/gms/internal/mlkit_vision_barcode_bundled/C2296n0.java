package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2296n0 extends AbstractC2272i1 implements O1 {
    private static final C2296n0 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";

    static {
        C2296n0 c2296n0 = new C2296n0();
        zzb = c2296n0;
        AbstractC2272i1.j(C2296n0.class, c2296n0);
    }

    private C2296n0() {
    }

    public static C2296n0 u() {
        return zzb;
    }

    public final String A() {
        return this.zzf;
    }

    public final String B() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new C2296n0();
        }
        C2271i0 c2271i0 = null;
        if (i11 == 4) {
            return new C2291m0(c2271i0);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final String v() {
        return this.zzh;
    }

    public final String w() {
        return this.zze;
    }

    public final String x() {
        return this.zzj;
    }

    public final String y() {
        return this.zzi;
    }

    public final String z() {
        return this.zzg;
    }
}
