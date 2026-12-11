package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class Z0 extends AbstractC1208y5 {
    private static final Z0 zbb;
    private int zbd;
    private Y0 zbe;
    private C1124n1 zbf;

    static {
        Z0 z02 = new Z0();
        zbb = z02;
        AbstractC1208y5.d(Z0.class, z02);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new Z0();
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
