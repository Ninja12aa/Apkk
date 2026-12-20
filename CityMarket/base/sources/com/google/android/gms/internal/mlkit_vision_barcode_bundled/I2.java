package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class I2 extends AbstractC2272i1 implements O1 {
    private static final I2 zzb;
    private int zzd;
    private int zze;
    private P3 zzf;
    private B3 zzg;
    private D3 zzh;

    static {
        I2 i10 = new I2();
        zzb = i10;
        AbstractC2272i1.j(I2.class, i10);
    }

    private I2() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0005ဉ\u0003", new Object[]{"zzd", "zze", C2274i3.f19251a, "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new I2();
        }
        G2 g10 = null;
        if (i11 == 4) {
            return new H2(g10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
