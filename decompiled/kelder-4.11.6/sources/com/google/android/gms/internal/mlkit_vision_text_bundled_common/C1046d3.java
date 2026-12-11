package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.d3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1046d3 extends AbstractC1208y5 {
    private static final C1046d3 zbb;
    private int zbd;
    private B5 zbe = C1152q5.f7950V;
    private AbstractC1096j5 zbf = AbstractC1096j5.f7893T;

    static {
        C1046d3 c1046d3 = new C1046d3();
        zbb = c1046d3;
        AbstractC1208y5.d(C1046d3.class, c1046d3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001$\u0002ည\u0000", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new C1046d3();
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
