package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.z2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1212z2 extends AbstractC1208y5 {
    private static final C1212z2 zbb;
    private int zbd;
    private float zbf;
    private boolean zbg;
    private C1129n6 zbi;
    private boolean zbj;
    private boolean zbk;
    private C5 zbe = C1215z5.f7965V;
    private int zbh = 1;

    static {
        C1212z2 c1212z2 = new C1212z2();
        zbb = c1212z2;
        AbstractC1208y5.d(C1212z2.class, c1212z2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0007\u0000\u0001\u0001\b\u0007\u0000\u0001\u0000\u0001ࠞ\u0002ခ\u0000\u0003ဇ\u0001\u0004᠌\u0002\u0005ဉ\u0003\u0007ဇ\u0004\bဇ\u0005", new Object[]{"zbd", "zbe", C1026b.f7803A, "zbf", "zbg", "zbh", C1026b.f7804B, "zbi", "zbj", "zbk"});
        }
        if (i6 == 3) {
            return new C1212z2();
        }
        if (i6 == 4) {
            return new C1170t2(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
