package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class D2 extends AbstractC1208y5 {
    private static final D2 zbb;
    private int zbd;
    private float zbe;
    private float zbf;

    static {
        D2 d22 = new D2();
        zbb = d22;
        AbstractC1208y5.d(D2.class, d22);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ခ\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new D2();
        }
        if (i6 == 4) {
            return new C1170t2(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
