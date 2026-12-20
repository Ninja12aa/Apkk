package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.n3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2299n3 extends AbstractC2272i1 implements O1 {
    private static final C2299n3 zzb;
    private int zzd;
    private boolean zze;
    private int zzf;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private boolean zzg = true;
    private String zzl = "";
    private String zzm = "";

    static {
        C2299n3 c2299n3 = new C2299n3();
        zzb = c2299n3;
        AbstractC2272i1.j(C2299n3.class, c2299n3);
    }

    private C2299n3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            C2309p3 c2309p3 = C2309p3.f19291a;
            C2289l3 c2289l3 = C2289l3.f19263a;
            C2304o3 c2304o3 = C2304o3.f19275a;
            return new X1(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006\bဈ\u0007\tဈ\b", new Object[]{"zzd", "zze", "zzf", c2309p3, "zzg", "zzh", c2289l3, "zzi", c2304o3, "zzj", c2304o3, "zzk", c2304o3, "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new C2299n3();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new C2294m3(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
