package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.x1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1197x1 extends AbstractC1208y5 {
    private static final C1197x1 zbb;
    private int zbd;
    private int zbe;
    private float zbf = 1.0f;

    static {
        C1197x1 c1197x1 = new C1197x1();
        zbb = c1197x1;
        AbstractC1208y5.d(C1197x1.class, c1197x1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", C1026b.f7824s, "zbf"});
        }
        if (i6 == 3) {
            return new C1197x1();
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
