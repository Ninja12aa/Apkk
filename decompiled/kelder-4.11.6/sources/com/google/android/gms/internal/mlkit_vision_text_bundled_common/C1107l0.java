package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1107l0 extends AbstractC1208y5 {
    private static final C1107l0 zbb;
    private int zbd;
    private C1115m0 zbe;
    private C1035c0 zbf;
    private C1067g0 zbg;

    static {
        C1107l0 c1107l0 = new C1107l0();
        zbb = c1107l0;
        AbstractC1208y5.d(C1107l0.class, c1107l0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new C1107l0();
        }
        if (i6 == 4) {
            return new O(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
