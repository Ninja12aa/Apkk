package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class P6 extends AbstractC1208y5 {
    private static final P6 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private B5 zbg = C1152q5.f7950V;
    private int zbh;

    static {
        P6 p6 = new P6();
        zbb = p6;
        AbstractC1208y5.d(P6.class, p6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003$\u0004᠌\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", Q3.f7733D});
        }
        if (i6 == 3) {
            return new P6();
        }
        if (i6 == 4) {
            return new I6(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
