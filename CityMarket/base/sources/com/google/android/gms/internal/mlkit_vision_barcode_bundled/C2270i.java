package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2270i extends AbstractC2272i1 implements O1 {
    private static final C2270i zzb;
    private int zzd;
    private i4 zzj;
    private V3 zzk;
    private byte zzl = 2;
    private String zze = "";
    private String zzf = "";
    private InterfaceC2302o1 zzg = C2277j1.f19252d;
    private String zzh = "";
    private String zzi = "";

    static {
        C2270i c2270i = new C2270i();
        zzb = c2270i;
        AbstractC2272i1.j(C2270i.class, c2270i);
        new C2267h1(V3.v(), c2270i, c2270i, new C2262g1(null, 308676116, zzhf.zzk, false, false), C2270i.class);
    }

    private C2270i() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ࠞ\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", C2265h.f19247a, "zzh", "zzi", "zzk", "zzj"});
        }
        if (i11 == 3) {
            return new C2270i();
        }
        C2255f c2255f = null;
        if (i11 == 4) {
            return new C2260g(c2255f);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzl = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
