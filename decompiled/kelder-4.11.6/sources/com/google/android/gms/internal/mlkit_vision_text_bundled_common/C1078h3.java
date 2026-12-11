package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.h3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1078h3 extends AbstractC1208y5 {
    private static final C1078h3 zbb;
    private int zbd;
    private int zbf;
    private int zbe = 1;
    private int zbg = 4;
    private int zbh = 240;
    private C5 zbi = C1215z5.f7965V;

    static {
        C1078h3 c1078h3 = new C1078h3();
        zbb = c1078h3;
        AbstractC1208y5.d(C1078h3.class, c1078h3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0005\u0000\u0001\u0003\n\u0005\u0000\u0001\u0000\u0003᠌\u0000\u0007င\u0001\bင\u0002\tင\u0003\nࠬ", new Object[]{"zbd", "zbe", C1026b.f7807E, "zbf", "zbg", "zbh", "zbi", C1026b.f7806D});
        }
        if (i6 == 3) {
            return new C1078h3();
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
