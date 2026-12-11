package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.a2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1021a2 extends AbstractC1208y5 {
    private static final C1021a2 zbb;
    private int zbd;
    private Y1 zbe;
    private Z1 zbf;
    private J2 zbg;
    private J2 zbh;

    static {
        C1021a2 c1021a2 = new C1021a2();
        zbb = c1021a2;
        AbstractC1208y5.d(C1021a2.class, c1021a2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        }
        if (i6 == 3) {
            return new C1021a2();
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
