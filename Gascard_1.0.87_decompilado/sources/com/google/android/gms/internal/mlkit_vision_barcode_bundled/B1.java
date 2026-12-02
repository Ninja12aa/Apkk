package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class B1 extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final B1 zzb;
    private int zzd;
    private long zze;
    private long zzf;
    private x1 zzg;
    private byte zzh = 2;

    static {
        B1 b1 = new B1();
        zzb = b1;
        AbstractC0837h0.h(B1.class, b1);
        x1 n6 = x1.n();
        W0 w02 = W0.zza;
        if (n6 != null) {
        } else {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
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
                            this.zzh = b6;
                            return null;
                        }
                        return zzb;
                    }
                    return new AbstractC0829d0(zzb);
                }
                return new B1();
            }
            return new F0(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0003\u0001ᔅ\u0000\u0002ᔅ\u0001\u0003ᐉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        return Byte.valueOf(this.zzh);
    }
}
