package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class L1 extends AbstractC1208y5 {
    private static final L1 zbb;
    private int zbd;
    private int zbe;
    private int zbf;

    static {
        L1 l12 = new L1();
        zbb = l12;
        AbstractC1208y5.d(L1.class, l12);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new L1();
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
