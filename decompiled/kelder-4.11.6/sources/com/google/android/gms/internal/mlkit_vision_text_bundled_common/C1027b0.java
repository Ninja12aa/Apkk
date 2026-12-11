package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1027b0 extends AbstractC1208y5 {
    private static final C1027b0 zbb;
    private int zbd;
    private float zbe = 0.01f;

    static {
        C1027b0 c1027b0 = new C1027b0();
        zbb = c1027b0;
        AbstractC1208y5.d(C1027b0.class, c1027b0);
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
            return new C1027b0();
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
