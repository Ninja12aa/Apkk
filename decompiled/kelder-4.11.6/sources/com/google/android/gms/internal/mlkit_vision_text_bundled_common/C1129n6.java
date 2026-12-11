package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.n6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1129n6 extends AbstractC1208y5 {
    private static final C1129n6 zbb;
    private int zbd;
    private int zbe;
    private N6 zbf;
    private D6 zbg;
    private E6 zbh;

    static {
        C1129n6 c1129n6 = new C1129n6();
        zbb = c1129n6;
        AbstractC1208y5.d(C1129n6.class, c1129n6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0005ဉ\u0003", new Object[]{"zbd", "zbe", Q3.f7751t, "zbf", "zbg", "zbh"});
        }
        if (i6 == 3) {
            return new C1129n6();
        }
        if (i6 == 4) {
            return new U4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
