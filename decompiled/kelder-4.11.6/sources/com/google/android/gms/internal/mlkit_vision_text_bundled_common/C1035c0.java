package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.c0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1035c0 extends AbstractC1208y5 {
    private static final C1035c0 zbb;
    private B5 zbd;
    private B5 zbe;
    private B5 zbf;
    private B5 zbg;
    private B5 zbh;
    private B5 zbi;

    static {
        C1035c0 c1035c0 = new C1035c0();
        zbb = c1035c0;
        AbstractC1208y5.d(C1035c0.class, c1035c0);
    }

    public C1035c0() {
        C1152q5 c1152q5 = C1152q5.f7950V;
        this.zbd = c1152q5;
        this.zbe = c1152q5;
        this.zbf = c1152q5;
        this.zbg = c1152q5;
        this.zbh = c1152q5;
        this.zbi = c1152q5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0006\u0000\u0001\u0013\u0002\u0013\u0003\u0013\u0004\u0013\u0005\u0013\u0006\u0013", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i6 == 3) {
            return new C1035c0();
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
