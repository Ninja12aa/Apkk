package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class G extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final G zzb;
    private int zzd;
    private int zze;
    private C0858s0 zzg;
    private byte zzh = 2;
    private InterfaceC0849n0 zzf = E0.f6714Q;

    static {
        G g6 = new G();
        zzb = g6;
        AbstractC0837h0.h(G.class, g6);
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
                    return new w1(4, zzb);
                }
                return new G();
            }
            return new F0(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001᠌\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zzd", "zze", C0825c.f6796c, "zzf", "zzg"});
        }
        return Byte.valueOf(this.zzh);
    }

    public final InterfaceC0849n0 n() {
        return this.zzf;
    }

    public final int o() {
        int i6;
        int i7 = this.zze;
        if (i7 != 0) {
            i6 = 2;
            if (i7 != 1) {
                if (i7 != 2) {
                    i6 = 0;
                } else {
                    i6 = 3;
                }
            }
        } else {
            i6 = 1;
        }
        if (i6 == 0) {
            return 1;
        }
        return i6;
    }
}
