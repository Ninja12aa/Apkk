package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class L0 extends AbstractC1208y5 {
    private static final L0 zbb;
    private E5 zbd;
    private E5 zbe;
    private E5 zbf;
    private E5 zbg;

    static {
        L0 l02 = new L0();
        zbb = l02;
        AbstractC1208y5.d(L0.class, l02);
    }

    public L0() {
        V5 v52 = V5.f7786V;
        this.zbd = v52;
        this.zbe = v52;
        this.zbf = v52;
        this.zbg = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b", new Object[]{"zbd", E0.class, "zbe", C1203y0.class, "zbf", N0.class, "zbg", K0.class});
        }
        if (i6 == 3) {
            return new L0();
        }
        if (i6 == 4) {
            return new C1189w0(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
