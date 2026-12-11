package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.w4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1193w4 extends AbstractC1208y5 {
    private static final C1193w4 zbb;
    private int zbd;
    private int zbe = -1;
    private int zbf = -1;
    private B5 zbg;
    private C5 zbh;
    private B5 zbi;

    static {
        C1193w4 c1193w4 = new C1193w4();
        zbb = c1193w4;
        AbstractC1208y5.d(C1193w4.class, c1193w4);
    }

    public C1193w4() {
        C1152q5 c1152q5 = C1152q5.f7950V;
        this.zbg = c1152q5;
        this.zbh = C1215z5.f7965V;
        this.zbi = c1152q5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0003\u0000\u0001င\u0000\u0002င\u0001\u0003\u0013\u0004\u0016\u0006\u0013", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i6 == 3) {
            return new C1193w4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
