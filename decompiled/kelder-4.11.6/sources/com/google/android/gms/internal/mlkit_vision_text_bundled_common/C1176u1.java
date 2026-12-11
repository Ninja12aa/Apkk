package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.u1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1176u1 extends AbstractC1208y5 {
    private static final C1176u1 zbb;
    private int zbd;
    private C1169t1 zbe;
    private C1183v1 zbf;
    private C1190w1 zbg;

    static {
        C1176u1 c1176u1 = new C1176u1();
        zbb = c1176u1;
        AbstractC1208y5.d(C1176u1.class, c1176u1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new C1176u1();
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
