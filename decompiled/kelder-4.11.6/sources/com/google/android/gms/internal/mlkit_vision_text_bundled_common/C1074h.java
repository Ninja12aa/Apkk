package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1074h extends AbstractC1208y5 {
    private static final C1074h zbb;
    private int zbd;
    private C1119m4 zbf;
    private float zbg;
    private byte zbh = 2;
    private int zbe = 2;

    static {
        C1074h c1074h = new C1074h();
        zbb = c1074h;
        AbstractC1208y5.d(C1074h.class, c1074h);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbh);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0007\u0003\u0000\u0000\u0001\u0001᠌\u0000\u0002ᐉ\u0001\u0007ခ\u0002", new Object[]{"zbd", "zbe", C1026b.f7809c, "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new C1074h();
        }
        if (i6 == 4) {
            return new C1042d(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbh = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
