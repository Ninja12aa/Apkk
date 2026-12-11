package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.l2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1109l2 extends AbstractC1208y5 {
    private static final C1109l2 zbb;
    private int zbd;
    private AbstractC1096j5 zbe = AbstractC1096j5.f7893T;
    private float zbf;

    static {
        C1109l2 c1109l2 = new C1109l2();
        zbb = c1109l2;
        AbstractC1208y5.d(C1109l2.class, c1109l2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ည\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new C1109l2();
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
