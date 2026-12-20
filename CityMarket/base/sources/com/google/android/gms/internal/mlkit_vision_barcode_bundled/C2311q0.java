package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2311q0 extends AbstractC2272i1 implements O1 {
    private static final C2311q0 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C2311q0 c2311q0 = new C2311q0();
        zzb = c2311q0;
        AbstractC2272i1.j(C2311q0.class, c2311q0);
    }

    private C2311q0() {
    }

    public static C2311q0 u() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C2306p0.f19283a, "zzf"});
        }
        if (i11 == 3) {
            return new C2311q0();
        }
        C2271i0 c2271i0 = null;
        if (i11 == 4) {
            return new C2301o0(c2271i0);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }

    public final String v() {
        return this.zzf;
    }

    public final int w() {
        int i10;
        int i11 = this.zze;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                if (i11 != 2) {
                    i10 = 4;
                    if (i11 != 3) {
                        i10 = i11 != 4 ? 0 : 5;
                    }
                } else {
                    i10 = 3;
                }
            }
        } else {
            i10 = 1;
        }
        if (i10 == 0) {
            return 1;
        }
        return i10;
    }
}
