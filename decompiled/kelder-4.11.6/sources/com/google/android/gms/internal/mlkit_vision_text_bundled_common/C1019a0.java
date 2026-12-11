package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1019a0 extends AbstractC1208y5 {
    private static final C1019a0 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private int zbh;
    private float zbi;
    private float zbj;
    private B5 zbk = C1152q5.f7950V;
    private C5 zbl;
    private C5 zbm;

    static {
        C1019a0 c1019a0 = new C1019a0();
        zbb = c1019a0;
        AbstractC1208y5.d(C1019a0.class, c1019a0);
    }

    public C1019a0() {
        C1215z5 c1215z5 = C1215z5.f7965V;
        this.zbl = c1215z5;
        this.zbm = c1215z5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0003\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007$\b'\t'", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", "zbm"});
        }
        if (i6 == 3) {
            return new C1019a0();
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
