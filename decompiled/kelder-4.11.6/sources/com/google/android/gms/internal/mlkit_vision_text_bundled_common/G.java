package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class G extends AbstractC1208y5 {
    private static final G zbb;
    private int zbd;
    private int zbe;
    private AbstractC1096j5 zbf = AbstractC1096j5.f7893T;
    private float zbg;

    static {
        G g2 = new G();
        zbb = g2;
        AbstractC1208y5.d(G.class, g2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001\u0003ခ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new G();
        }
        if (i6 == 4) {
            return new C1042d(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
