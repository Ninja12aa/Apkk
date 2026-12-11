package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1174u extends AbstractC1208y5 {
    private static final C1174u zbb;
    private int zbd;
    private B5 zbe;
    private B5 zbf;
    private int zbg;
    private int zbh;
    private int zbi;
    private int zbj;

    static {
        C1174u c1174u = new C1174u();
        zbb = c1174u;
        AbstractC1208y5.d(C1174u.class, c1174u);
    }

    public C1174u() {
        C1152q5 c1152q5 = C1152q5.f7950V;
        this.zbe = c1152q5;
        this.zbf = c1152q5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj"});
        }
        if (i6 == 3) {
            return new C1174u();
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
