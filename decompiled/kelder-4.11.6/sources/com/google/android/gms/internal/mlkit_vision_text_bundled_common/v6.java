package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class v6 extends AbstractC1208y5 {
    private static final v6 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private E5 zbg = V5.f7786V;
    private int zbh;

    static {
        v6 v6Var = new v6();
        zbb = v6Var;
        AbstractC1208y5.d(v6.class, v6Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002င\u0001\u0003\u001a\u0004င\u0002", new Object[]{"zbd", "zbe", Q3.f7746o, "zbf", "zbg", "zbh"});
        }
        if (i6 == 3) {
            return new v6();
        }
        if (i6 == 4) {
            return new U4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
