package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.b2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1029b2 extends AbstractC1208y5 {
    private static final C1029b2 zbb;
    private int zbd;
    private float zbe = 1.0f;
    private int zbf;

    static {
        C1029b2 c1029b2 = new C1029b2();
        zbb = c1029b2;
        AbstractC1208y5.d(C1029b2.class, c1029b2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ခ\u0000\u0002င\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new C1029b2();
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
