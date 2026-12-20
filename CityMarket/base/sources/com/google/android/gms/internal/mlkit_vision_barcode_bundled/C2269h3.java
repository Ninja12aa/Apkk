package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2269h3 extends AbstractC2272i1 implements O1 {
    private static final C2269h3 zzb;
    private int zzd;
    private int zze;
    private Z2 zzh;
    private int zzj;
    private int zzk;
    private int zzn;
    private InterfaceC2307p1 zzf = W1.f19202d;
    private int zzg = -1;
    private String zzi = "";
    private InterfaceC2302o1 zzl = C2277j1.f19252d;
    private String zzm = "";

    static {
        C2269h3 c2269h3 = new C2269h3();
        zzb = c2269h3;
        AbstractC2272i1.j(C2269h3.class, c2269h3);
    }

    private C2269h3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006᠌\u0004\u0007᠌\u0005\b'\tဈ\u0006\n᠌\u0007", new Object[]{"zzd", "zze", C2244c3.f19225a, "zzf", C2239b3.class, "zzg", "zzh", "zzi", "zzj", C2254e3.f19231a, "zzk", C2259f3.f19238a, "zzl", "zzm", "zzn", C2264g3.f19246a});
        }
        if (i11 == 3) {
            return new C2269h3();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new C2249d3(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
