package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class I extends AbstractC1187v5 {
    private static final I zbd;
    private int zbe;
    private F zbf;
    private E5 zbg;
    private float zbh;
    private float zbi;
    private E5 zbj;
    private AbstractC1096j5 zbk;
    private F zbl;
    private C zbm;
    private E5 zbn;
    private byte zbo = 2;

    static {
        I i5 = new I();
        zbd = i5;
        AbstractC1208y5.d(I.class, i5);
    }

    public I() {
        V5 v52 = V5.f7786V;
        this.zbg = v52;
        this.zbj = v52;
        this.zbk = AbstractC1096j5.f7893T;
        this.zbn = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbo);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0003\u0001\u0001ဉ\u0000\u0002\u001b\u0003ခ\u0001\u0004\u001b\u0005ᐉ\u0005\u0006\u001b\u0007ည\u0003\bဉ\u0004\tခ\u0002", new Object[]{"zbe", "zbf", "zbg", H.class, "zbh", "zbj", G.class, "zbm", "zbn", E.class, "zbk", "zbl", "zbi"});
        }
        if (i6 == 3) {
            return new I();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbo = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
