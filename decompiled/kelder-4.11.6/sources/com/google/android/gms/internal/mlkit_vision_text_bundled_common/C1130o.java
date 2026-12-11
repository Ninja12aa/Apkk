package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1130o extends AbstractC1208y5 {
    private static final C1130o zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private int zbh;
    private int zbi;
    private E5 zbj;
    private E5 zbk;

    static {
        C1130o c1130o = new C1130o();
        zbb = c1130o;
        AbstractC1208y5.d(C1130o.class, c1130o);
    }

    public C1130o() {
        V5 v52 = V5.f7786V;
        this.zbj = v52;
        this.zbk = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006\u001b\u0007\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", C1122n.class, "zbk", C1122n.class});
        }
        if (i6 == 3) {
            return new C1130o();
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
