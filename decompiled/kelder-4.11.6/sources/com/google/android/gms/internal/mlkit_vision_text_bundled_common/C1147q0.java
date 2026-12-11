package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.q0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1147q0 extends AbstractC1208y5 {
    private static final C1147q0 zbb;
    private int zbd;
    private int zbe;
    private int zbg;
    private boolean zbh;
    private byte zbi = 2;
    private E5 zbf = V5.f7786V;

    static {
        C1147q0 c1147q0 = new C1147q0();
        zbb = c1147q0;
        AbstractC1208y5.d(C1147q0.class, c1147q0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbi);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0004\u0000\u0001\u0003\u0006\u0004\u0000\u0001\u0002\u0003ᔄ\u0000\u0004Л\u0005င\u0001\u0006ဇ\u0002", new Object[]{"zbd", "zbe", "zbf", C1161s0.class, "zbg", "zbh"});
        }
        if (i6 == 3) {
            return new C1147q0();
        }
        if (i6 == 4) {
            return new O(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbi = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
