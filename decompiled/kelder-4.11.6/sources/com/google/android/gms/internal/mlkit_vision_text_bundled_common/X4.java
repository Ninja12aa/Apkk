package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class X4 extends AbstractC1208y5 {
    private static final X4 zbb;
    private int zbd;
    private E5 zbe;
    private E5 zbf;
    private int zbg;

    static {
        X4 x42 = new X4();
        zbb = x42;
        AbstractC1208y5.d(X4.class, x42);
    }

    public X4() {
        V5 v52 = V5.f7786V;
        this.zbe = v52;
        this.zbf = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002\u001b\u0003င\u0000", new Object[]{"zbd", "zbe", Y4.class, "zbf", V4.class, "zbg"});
        }
        if (i6 == 3) {
            return new X4();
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
