package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class N4 extends AbstractC1208y5 {
    private static final N4 zbb;
    private int zbd;
    private int zbe;
    private float zbg;
    private byte zbh = 2;
    private C5 zbf = C1215z5.f7965V;

    static {
        N4 n4 = new N4();
        zbb = n4;
        AbstractC1208y5.d(N4.class, n4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbh);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0002\u0001ᔄ\u0000\u0002ᔁ\u0001\u0003\u0016", new Object[]{"zbd", "zbe", "zbg", "zbf"});
        }
        if (i6 == 3) {
            return new N4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbh = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
