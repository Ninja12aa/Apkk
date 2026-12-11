package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class C extends AbstractC1187v5 {
    private static final C zbd;
    private int zbe;
    private C1202y zbf;
    private E5 zbg;
    private float zbh;
    private float zbi;
    private float zbj;
    private float zbk;
    private float zbl;
    private E5 zbm;
    private E5 zbn;
    private long zbo;
    private long zbp;
    private long zbq;
    private float zbr;
    private A zbs;
    private byte zbt = 2;

    static {
        C c6 = new C();
        zbd = c6;
        AbstractC1208y5.d(C.class, c6);
    }

    public C() {
        V5 v52 = V5.f7786V;
        this.zbg = v52;
        this.zbm = v52;
        this.zbn = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbt);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0003\u0000\u0001ဉ\u0000\u0002\u001b\u0003ခ\u0001\u0004ခ\u0002\u0005ခ\u0003\u0006ခ\u0004\u0007\u001b\b\u001b\tဃ\u0007\nခ\t\u000bဃ\b\fဃ\u0006\rခ\u0005\u000eဉ\n", new Object[]{"zbe", "zbf", "zbg", B.class, "zbh", "zbi", "zbj", "zbk", "zbm", C1209z.class, "zbn", C1188w.class, "zbp", "zbr", "zbq", "zbo", "zbl", "zbs"});
        }
        if (i6 == 3) {
            return new C();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbt = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
