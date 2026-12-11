package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.j2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1093j2 extends AbstractC1208y5 {
    private static final C1093j2 zbb;
    private int zbd;
    private C1184v2 zbe;
    private R3 zbf;
    private I1 zbg;
    private C1156r2 zbh;
    private C1109l2 zbi;
    private C1101k2 zbj;
    private C1141p2 zbk;
    private byte zbl = 2;

    static {
        C1093j2 c1093j2 = new C1093j2();
        zbb = c1093j2;
        AbstractC1208y5.d(C1093j2.class, c1093j2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbl);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0001\u0001ဉ\u0000\u0002ဉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk"});
        }
        if (i6 == 3) {
            return new C1093j2();
        }
        if (i6 == 4) {
            return new M1(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbl = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
