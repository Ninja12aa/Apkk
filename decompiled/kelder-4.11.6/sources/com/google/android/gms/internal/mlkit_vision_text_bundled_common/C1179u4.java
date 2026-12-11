package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.u4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1179u4 extends AbstractC1208y5 {
    private static final C1179u4 zbb;
    private int zbd;
    private int zbe;
    private int zbg;
    private boolean zbh;
    private int zbi;
    private boolean zbk;
    private C1129n6 zbl;
    private E5 zbf = V5.f7786V;
    private int zbj = 1;

    static {
        C1179u4 c1179u4 = new C1179u4();
        zbb = c1179u4;
        AbstractC1208y5.d(C1179u4.class, c1179u4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002\u001b\u0003င\u0001\u0004ဇ\u0002\u0005င\u0003\u0006င\u0004\u0007ဇ\u0005\bဉ\u0006", new Object[]{"zbd", "zbe", "zbf", C1172t4.class, "zbg", "zbh", "zbi", "zbj", "zbk", "zbl"});
        }
        if (i6 == 3) {
            return new C1179u4();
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
