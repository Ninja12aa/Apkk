package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m1 extends AbstractC0837h0 implements InterfaceC0870y0 {
    private static final m1 zzb;
    private int zzd;
    private InterfaceC0849n0 zzf;
    private int zzg;
    private B1 zzh;
    private z1 zzi;
    private x1 zzj;
    private int zzk;
    private InterfaceC0849n0 zzl;
    private byte zzm = 2;
    private int zze = 17;

    static {
        m1 m1Var = new m1();
        zzb = m1Var;
        AbstractC0837h0.h(m1.class, m1Var);
    }

    public m1() {
        E0 e02 = E0.f6714Q;
        this.zzf = e02;
        this.zzl = e02;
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
                            this.zzm = b6;
                            return null;
                        }
                        return zzb;
                    }
                    return new w1(8, zzb);
                }
                return new m1();
            }
            return new F0(zzb, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0002\u0004\u0001᠌\u0000\u0003Л\u0004င\u0001\u0005ᐉ\u0002\u0006ᐉ\u0003\u0007င\u0005\b\u001b\u000fᐉ\u0004", new Object[]{"zzd", "zze", C0825c.f6802i, "zzf", C0828d.class, "zzg", "zzh", "zzi", "zzk", "zzl", C0830e.class, "zzj"});
        }
        return Byte.valueOf(this.zzm);
    }
}
