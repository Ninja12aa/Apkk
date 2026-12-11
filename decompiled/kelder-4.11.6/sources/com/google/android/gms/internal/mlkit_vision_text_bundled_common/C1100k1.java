package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.k1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1100k1 extends AbstractC1208y5 {
    private static final C1100k1 zbb;
    private int zbd;
    private C1116m1 zbe;
    private C1155r1 zbf;
    private C1092j1 zbg;
    private C1028b1 zbh;
    private X0 zbi;
    private C1140p1 zbj;
    private C1052e1 zbk;

    static {
        C1100k1 c1100k1 = new C1100k1();
        zbb = c1100k1;
        AbstractC1208y5.d(C1100k1.class, c1100k1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk"});
        }
        if (i6 == 3) {
            return new C1100k1();
        }
        if (i6 == 4) {
            return new C1044d1(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
