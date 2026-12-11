package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class N3 extends AbstractC1208y5 {
    private static final N3 zbb;
    private int zbd;
    private C3 zbg;
    private byte zbh = 2;
    private String zbe = "InOrderOutputStreamHandler";
    private E5 zbf = V5.f7786V;

    static {
        N3 n32 = new N3();
        zbb = n32;
        AbstractC1208y5.d(N3.class, n32);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbh);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001ဈ\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new N3();
        }
        if (i6 == 4) {
            return new C1022a3(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbh = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
