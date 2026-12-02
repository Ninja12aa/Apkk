package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0858s0 extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final C0858s0 zzb;
    private int zzd;
    private InterfaceC0849n0 zzf;
    private InterfaceC0849n0 zzg;
    private InterfaceC0849n0 zzh;
    private x1 zzi;
    private C0858s0 zzj;
    private C1 zzk;
    private byte zzl = 2;
    private String zze = "";

    static {
        C0858s0 c0858s0 = new C0858s0();
        zzb = c0858s0;
        AbstractC0837h0.h(C0858s0.class, c0858s0);
        x1 n6 = x1.n();
        W0 w02 = W0.zza;
        if (n6 != null) {
        } else {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
    }

    public C0858s0() {
        E0 e02 = E0.f6714Q;
        this.zzf = e02;
        this.zzg = e02;
        this.zzh = e02;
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
                    return new w1(7, zzb);
                }
                return new C0858s0();
            }
            return new F0(zzb, "\u0001\u0007\u0000\u0001\u0002Ǵ\u0007\u0000\u0003\u0004\u0002Л\u0005Л\u0006\u001b\bᐉ\u0001\nဈ\u0000\u000bᐉ\u0002Ǵဉ\u0003", new Object[]{"zzd", "zzf", m1.class, "zzh", m1.class, "zzg", y1.class, "zzi", "zze", "zzj", "zzk"});
        }
        return Byte.valueOf(this.zzl);
    }
}
