package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Y3 extends AbstractC2272i1 implements O1 {
    private static final Y3 zzb;
    private int zzd;
    private InterfaceC2307p1 zze = W1.f19202d;
    private String zzf = "";

    static {
        Y3 y10 = new Y3();
        zzb = y10;
        AbstractC2272i1.j(Y3.class, y10);
    }

    private Y3() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return new X1(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဈ\u0000", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new Y3();
        }
        W3 w10 = null;
        if (i11 == 4) {
            return new X3(w10);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}
