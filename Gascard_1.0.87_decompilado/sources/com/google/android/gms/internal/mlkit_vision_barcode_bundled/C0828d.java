package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0828d extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final C0828d zzb;
    private int zzd;
    private C1 zzj;
    private x1 zzk;
    private byte zzl = 2;
    private String zze = "";
    private String zzf = "";
    private InterfaceC0847m0 zzg = C0839i0.f6840Q;
    private String zzh = "";
    private String zzi = "";

    static {
        C0828d c0828d = new C0828d();
        zzb = c0828d;
        AbstractC0837h0.h(C0828d.class, c0828d);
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
                            this.zzl = b6;
                            return null;
                        }
                        return zzb;
                    }
                    return new w1(2, zzb);
                }
                return new C0828d();
            }
            return new F0(zzb, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ࠞ\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", C0825c.f6795b, "zzh", "zzi", "zzk", "zzj"});
        }
        return Byte.valueOf(this.zzl);
    }
}
