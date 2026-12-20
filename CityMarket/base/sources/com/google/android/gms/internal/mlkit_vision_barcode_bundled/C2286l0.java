package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2286l0 extends AbstractC2272i1 implements O1 {
    private static final C2286l0 zzb;
    private int zzd;
    private int zze;
    private A1 zzg;
    private byte zzh = 2;
    private InterfaceC2307p1 zzf = W1.f19202d;

    static {
        C2286l0 c2286l0 = new C2286l0();
        zzb = c2286l0;
        AbstractC2272i1.j(C2286l0.class, c2286l0);
    }

    private C2286l0() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001᠌\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zzd", "zze", C2281k0.f19258a, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new C2286l0();
        }
        C2271i0 c2271i0 = null;
        if (i11 == 4) {
            return new C2276j0(c2271i0);
        }
        if (i11 == 5) {
            return zzb;
        }
        this.zzh = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final InterfaceC2307p1 u() {
        return this.zzf;
    }

    public final int v() {
        int i10;
        int i11 = this.zze;
        if (i11 != 0) {
            i10 = 2;
            if (i11 != 1) {
                i10 = i11 != 2 ? 0 : 3;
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
