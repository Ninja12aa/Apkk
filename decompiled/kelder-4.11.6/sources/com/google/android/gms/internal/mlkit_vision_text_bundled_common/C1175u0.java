package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.u0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1175u0 extends AbstractC1208y5 {
    private static final C1175u0 zbb;
    private int zbd;
    private float zbe;
    private AbstractC1096j5 zbf = AbstractC1096j5.f7893T;

    static {
        C1175u0 c1175u0 = new C1175u0();
        zbb = c1175u0;
        AbstractC1208y5.d(C1175u0.class, c1175u0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ခ\u0000\u0002ည\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new C1175u0();
        }
        if (i6 == 4) {
            return new O(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
