package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2250e extends AbstractC2272i1 implements O1 {
    private static final C2250e zzb;
    private int zzd;
    private int zze = 4369;
    private String zzf = "";

    static {
        C2250e c2250e = new C2250e();
        zzb = c2250e;
        AbstractC2272i1.j(C2250e.class, c2250e);
    }

    private C2250e() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", c4.f19226a, "zzf"});
        }
        if (i11 == 3) {
            return new C2250e();
        }
        C2240c c2240c = null;
        if (i11 == 4) {
            return new C2245d(c2240c);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
