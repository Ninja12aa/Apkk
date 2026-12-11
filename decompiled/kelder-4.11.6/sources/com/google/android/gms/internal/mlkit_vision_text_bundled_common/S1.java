package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class S1 extends AbstractC1208y5 {
    private static final S1 zbb;
    private int zbd;
    private N1 zbe;
    private B5 zbf = C1152q5.f7950V;

    static {
        S1 s1 = new S1();
        zbb = s1;
        AbstractC1208y5.d(S1.class, s1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u0013", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new S1();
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
