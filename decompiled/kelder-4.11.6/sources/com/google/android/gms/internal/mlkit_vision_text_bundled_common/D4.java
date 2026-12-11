package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class D4 extends AbstractC1208y5 {
    private static final D4 zbb;
    private int zbd;
    private E4 zbe;
    private float zbf;
    private byte zbh = 2;
    private B5 zbg = C1152q5.f7950V;

    static {
        D4 d4 = new D4();
        zbb = d4;
        AbstractC1208y5.d(D4.class, d4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbh);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001ᐉ\u0000\u0002ခ\u0001\u0003\u0013", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new D4();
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
