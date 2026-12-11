package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class I4 extends AbstractC1208y5 {
    private static final I4 zbb;
    private int zbd;
    private boolean zbe;
    private boolean zbf;
    private boolean zbg;
    private boolean zbh = true;
    private boolean zbi;
    private boolean zbj;
    private boolean zbk;
    private float zbl;
    private boolean zbm;
    private boolean zbn;
    private boolean zbo;
    private boolean zbp;
    private int zbq;
    private boolean zbr;
    private F4 zbs;
    private K4 zbt;

    static {
        I4 i42 = new I4();
        zbb = i42;
        AbstractC1208y5.d(I4.class, i42);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0010\u0000\u0001\u0001\u0010\u0010\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0004\u0004ဇ\u0005\u0005ဇ\u0006\u0006ဇ\u0002\u0007ဇ\u0003\bခ\u0007\tဇ\b\nဇ\t\u000bဇ\n\fဇ\u000b\rင\f\u000eဇ\r\u000fဉ\u000e\u0010ဉ\u000f", new Object[]{"zbd", "zbe", "zbf", "zbi", "zbj", "zbk", "zbg", "zbh", "zbl", "zbm", "zbn", "zbo", "zbp", "zbq", "zbr", "zbs", "zbt"});
        }
        if (i6 == 3) {
            return new I4();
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
