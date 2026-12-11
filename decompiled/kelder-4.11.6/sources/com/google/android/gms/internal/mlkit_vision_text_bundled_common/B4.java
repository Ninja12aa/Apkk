package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class B4 extends AbstractC1208y5 {
    private static final B4 zbb;
    private int zbd;
    private A4 zbe;
    private double zbf;
    private boolean zbg;

    static {
        B4 b4 = new B4();
        zbb = b4;
        AbstractC1208y5.d(B4.class, b4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002က\u0001\u0003ဇ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new B4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
