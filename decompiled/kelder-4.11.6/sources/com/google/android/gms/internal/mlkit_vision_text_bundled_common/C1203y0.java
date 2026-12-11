package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.y0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1203y0 extends AbstractC1208y5 {
    private static final C1203y0 zbb;
    private Object zbe;
    private int zbf;
    private int zbg;
    private int zbh;
    private int zbd = 0;
    private E5 zbi = V5.f7786V;

    static {
        C1203y0 c1203y0 = new C1203y0();
        zbb = c1203y0;
        AbstractC1208y5.d(C1203y0.class, c1203y0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001\f\u0002<\u0000\u0003\u0004\u0004\u001b\u00057\u0000\u0006\u0004", new Object[]{"zbe", "zbd", "zbf", C1196x0.class, "zbg", "zbi", C1056e5.class, "zbh"});
        }
        if (i6 == 3) {
            return new C1203y0();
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
