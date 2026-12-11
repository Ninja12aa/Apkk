package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class O4 extends AbstractC1208y5 {
    private static final O4 zbb;
    private byte zbe = 2;
    private E5 zbd = V5.f7786V;

    static {
        O4 o42 = new O4();
        zbb = o42;
        AbstractC1208y5.d(O4.class, o42);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbe);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zbd", N4.class});
        }
        if (i6 == 3) {
            return new O4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbe = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
