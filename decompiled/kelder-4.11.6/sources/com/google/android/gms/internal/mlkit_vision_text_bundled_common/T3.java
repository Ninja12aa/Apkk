package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class T3 extends AbstractC1208y5 {
    private static final T3 zbb;
    private int zbd;
    private E5 zbe = V5.f7786V;
    private int zbf;
    private int zbg;

    static {
        T3 t3 = new T3();
        zbb = t3;
        AbstractC1208y5.d(T3.class, t3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002᠌\u0000\u0003᠌\u0001", new Object[]{"zbd", "zbe", S3.class, "zbf", Q3.f7736d, "zbg", Q3.f7735c});
        }
        if (i6 == 3) {
            return new T3();
        }
        if (i6 == 4) {
            return new C1022a3(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
