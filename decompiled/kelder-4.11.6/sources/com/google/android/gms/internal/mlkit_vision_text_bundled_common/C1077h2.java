package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.h2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1077h2 extends AbstractC1208y5 {
    private static final C1077h2 zbb;
    private int zbd;
    private float zbe;

    static {
        C1077h2 c1077h2 = new C1077h2();
        zbb = c1077h2;
        AbstractC1208y5.d(C1077h2.class, c1077h2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ခ\u0000", new Object[]{"zbd", "zbe"});
        }
        if (i6 == 3) {
            return new C1077h2();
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
