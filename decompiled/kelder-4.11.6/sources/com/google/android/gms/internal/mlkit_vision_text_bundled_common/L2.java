package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class L2 extends AbstractC1208y5 {
    private static final L2 zbb;
    private int zbd;
    private Object zbf;
    private boolean zbg;
    private long zbi;
    private float zbm;
    private float zbn;
    private float zbo;
    private int zbe = 0;
    private byte zbp = 2;
    private E5 zbh = V5.f7786V;
    private boolean zbj = true;
    private B5 zbk = C1152q5.f7950V;
    private float zbl = 0.15f;

    static {
        L2 l22 = new L2();
        zbb = l22;
        AbstractC1208y5.d(L2.class, l22);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbp);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\n\u0001\u0001\u0002\r\n\u0000\u0002\u0001\u0002м\u0000\u0003ဇ\u0000\u0004\u001b\u0005\u0013\u0006ခ\u0003\u0007ခ\u0004\bခ\u0005\u000bခ\u0006\fဂ\u0001\rဇ\u0002", new Object[]{"zbf", "zbe", "zbd", T2.class, "zbg", "zbh", I2.class, "zbk", "zbl", "zbm", "zbn", "zbo", "zbi", "zbj"});
        }
        if (i6 == 3) {
            return new L2();
        }
        if (i6 == 4) {
            return new C1170t2(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbp = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
