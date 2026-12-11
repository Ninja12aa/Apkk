package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class V2 extends AbstractC1208y5 {
    private static final V2 zbb;
    private int zbd;
    private E5 zbe = V5.f7786V;
    private int zbf;

    static {
        V2 v22 = new V2();
        zbb = v22;
        AbstractC1208y5.d(V2.class, v22);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002င\u0000", new Object[]{"zbd", "zbe", F2.class, "zbf"});
        }
        if (i6 == 3) {
            return new V2();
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
