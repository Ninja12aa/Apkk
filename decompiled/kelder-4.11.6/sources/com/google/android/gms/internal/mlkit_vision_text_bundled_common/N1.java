package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class N1 extends AbstractC1208y5 {
    private static final N1 zbb;
    private int zbd;
    private E5 zbe = V5.f7786V;
    private L1 zbf;

    static {
        N1 n12 = new N1();
        zbb = n12;
        AbstractC1208y5.d(N1.class, n12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zbd", "zbe", C2.class, "zbf"});
        }
        if (i6 == 3) {
            return new N1();
        }
        if (i6 == 4) {
            return new M1(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
