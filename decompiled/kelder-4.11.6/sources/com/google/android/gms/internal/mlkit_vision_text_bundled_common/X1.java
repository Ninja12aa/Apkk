package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class X1 extends AbstractC1208y5 {
    private static final X1 zbb;
    private int zbd;
    private C1169t1 zbe;
    private J2 zbf;
    private String zbg = "en";
    private int zbh = -1;
    private float zbi;
    private E5 zbj;
    private E5 zbk;
    private int zbl;
    private C1129n6 zbm;

    static {
        X1 x12 = new X1();
        zbb = x12;
        AbstractC1208y5.d(X1.class, x12);
    }

    public X1() {
        V5 v52 = V5.f7786V;
        this.zbj = v52;
        this.zbk = v52;
        this.zbl = -1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0002\u0000\u0001ဉ\u0001\u0002ဈ\u0002\u0003င\u0003\u0004ခ\u0004\u0005\u001a\u0006\u001a\u0007င\u0005\bဉ\u0006\tဉ\u0000", new Object[]{"zbd", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", "zbm", "zbe"});
        }
        if (i6 == 3) {
            return new X1();
        }
        if (i6 == 4) {
            return new M1(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
