package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1161s0 extends AbstractC1208y5 {
    private static final C1161s0 zbb;
    private int zbd;
    private float zbe;
    private float zbf;
    private float zbg;
    private float zbh;
    private C1168t0 zbi;
    private float zbj;
    private C1123n0 zbk;
    private float zbl;
    private AbstractC1096j5 zbm;
    private AbstractC1096j5 zbn;
    private byte zbo = 2;

    static {
        C1161s0 c1161s0 = new C1161s0();
        zbb = c1161s0;
        AbstractC1208y5.d(C1161s0.class, c1161s0);
    }

    public C1161s0() {
        C1088i5 c1088i5 = AbstractC1096j5.f7893T;
        this.zbm = c1088i5;
        this.zbn = c1088i5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbo);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0004\u0001ᔁ\u0000\u0002ᔁ\u0001\u0003ᔁ\u0002\u0004ခ\u0003\u0005ခ\u0007\u0006ည\b\u0007ခ\u0005\bဉ\u0006\tᐉ\u0004\nည\t", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbl", "zbm", "zbj", "zbk", "zbi", "zbn"});
        }
        if (i6 == 3) {
            return new C1161s0();
        }
        if (i6 == 4) {
            return new O(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbo = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
