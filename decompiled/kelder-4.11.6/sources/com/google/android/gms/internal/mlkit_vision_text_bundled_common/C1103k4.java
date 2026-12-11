package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.k4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1103k4 extends AbstractC1208y5 {
    private static final C1103k4 zbb;
    private int zbd;
    private C1087i4 zbe;
    private double zbf;
    private boolean zbg;
    private C1119m4 zbh;
    private byte zbi = 2;

    static {
        C1103k4 c1103k4 = new C1103k4();
        zbb = c1103k4;
        AbstractC1208y5.d(C1103k4.class, c1103k4);
    }

    public static C1103k4 o() {
        return zbb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbi);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ဉ\u0000\u0002က\u0001\u0003ဇ\u0002\u0004ᐉ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        }
        if (i6 == 3) {
            return new C1103k4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbi = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final C1119m4 p() {
        C1119m4 c1119m4 = this.zbh;
        return c1119m4 == null ? C1119m4.t() : c1119m4;
    }
}
