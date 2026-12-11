package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.r2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1156r2 extends AbstractC1208y5 {
    private static final C1156r2 zbb;
    private int zbd;
    private float zbe;
    private boolean zbf;
    private AbstractC1096j5 zbg = AbstractC1096j5.f7893T;

    static {
        C1156r2 c1156r2 = new C1156r2();
        zbb = c1156r2;
        AbstractC1208y5.d(C1156r2.class, c1156r2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ခ\u0000\u0002ဇ\u0001\u0003ည\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new C1156r2();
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
