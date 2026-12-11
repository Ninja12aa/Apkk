package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class E6 extends AbstractC1208y5 {
    private static final E6 zbb;
    private int zbd;
    private E5 zbe = V5.f7786V;
    private G6 zbf;
    private C1153q6 zbg;

    static {
        E6 e6 = new E6();
        zbb = e6;
        AbstractC1208y5.d(E6.class, e6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zbd", "zbe", N6.class, "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new E6();
        }
        if (i6 == 4) {
            return new U4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
