package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class K2 extends AbstractC1208y5 {
    private static final K2 zbb;
    private int zbd;
    private int zbe;
    private long zbf;
    private long zbg;

    static {
        K2 k22 = new K2();
        zbb = k22;
        AbstractC1208y5.d(K2.class, k22);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new K2();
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
