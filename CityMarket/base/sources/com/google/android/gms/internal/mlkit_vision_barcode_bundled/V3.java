package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V3 extends AbstractC2257f1 {
    private static final V3 zzd;
    private byte zze = 2;

    static {
        V3 v10 = new V3();
        zzd = v10;
        AbstractC2272i1.j(V3.class, v10);
    }

    private V3() {
    }

    public static V3 v() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC2272i1
    public final Object q(int i10, AbstractC2272i1 abstractC2272i1) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zze);
        }
        T3 t10 = null;
        if (i11 == 2) {
            return new X1(zzd, "\u0003\u0000", null);
        }
        if (i11 == 3) {
            return new V3();
        }
        if (i11 == 4) {
            return new U3(t10);
        }
        if (i11 == 5) {
            return zzd;
        }
        this.zze = abstractC2272i1 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
