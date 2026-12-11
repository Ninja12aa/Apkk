package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.m2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1117m2 extends AbstractC1208y5 {
    private static final C1117m2 zbb;
    private int zbd;
    private boolean zbe;
    private float zbf = 0.2f;
    private E5 zbg = V5.f7786V;

    static {
        C1117m2 c1117m2 = new C1117m2();
        zbb = c1117m2;
        AbstractC1208y5.d(C1117m2.class, c1117m2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0001\u0000\u0001ဇ\u0000\u0002ခ\u0001\u0004\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", C1125n2.class});
        }
        if (i6 == 3) {
            return new C1117m2();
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
