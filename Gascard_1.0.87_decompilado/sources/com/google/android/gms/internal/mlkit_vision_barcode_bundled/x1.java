package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class x1 extends AbstractC0831e0 {
    private static final x1 zzd;
    private byte zze;

    static {
        x1 x1Var = new x1();
        zzd = x1Var;
        AbstractC0837h0.h(x1.class, x1Var);
    }

    public x1() {
        this.zzb = Z.f6789c;
        this.zze = (byte) 2;
    }

    public static x1 n() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.AbstractC0837h0
    public final Object m(int i6, AbstractC0837h0 abstractC0837h0) {
        byte b6;
        int i7 = i6 - 1;
        if (i7 != 0) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 4) {
                        if (i7 != 5) {
                            if (abstractC0837h0 == null) {
                                b6 = 0;
                            } else {
                                b6 = 1;
                            }
                            this.zze = b6;
                            return null;
                        }
                        return zzd;
                    }
                    return new w1(0, zzd);
                }
                return new x1();
            }
            return new F0(zzd, "\u0003\u0000", null);
        }
        return Byte.valueOf(this.zze);
    }
}
