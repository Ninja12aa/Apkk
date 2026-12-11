package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1052e1 extends AbstractC1208y5 {
    private static final C1052e1 zbb;
    private int zbd = 0;
    private Object zbe;

    static {
        C1052e1 c1052e1 = new C1052e1();
        zbb = c1052e1;
        AbstractC1208y5.d(C1052e1.class, c1052e1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zbe", "zbd", C1060f1.class, C1076h1.class});
        }
        if (i6 == 3) {
            return new C1052e1();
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
