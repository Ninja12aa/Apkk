package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.o2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1133o2 extends AbstractC1208y5 {
    private static final C1133o2 zbb;
    private int zbd;
    private float zbe = 0.3f;

    static {
        C1133o2 c1133o2 = new C1133o2();
        zbb = c1133o2;
        AbstractC1208y5.d(C1133o2.class, c1133o2);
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
            return new C1133o2();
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
