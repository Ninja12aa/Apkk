package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D3 extends AbstractC2272i1 implements O1 {
    private static final D3 zzb;
    private int zzd;
    private InterfaceC2307p1 zze = W1.f19202d;
    private F3 zzf;
    private K2 zzg;

    static {
        D3 d10 = new D3();
        zzb = d10;
        AbstractC2272i1.j(D3.class, d10);
    }

    private D3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", P3.class, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new D3();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new C3(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
