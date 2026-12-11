package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.e3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1054e3 extends AbstractC1187v5 {
    private static final C1054e3 zbd;
    private int zbe;
    private long zbf;
    private B2 zbg;
    private E2 zbh;
    private byte zbj = 2;
    private E5 zbi = V5.f7786V;

    static {
        C1054e3 c1054e3 = new C1054e3();
        zbd = c1054e3;
        AbstractC1208y5.d(C1054e3.class, c1054e3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbj);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဉ\u0001\u0003\u001b\u0004ဉ\u0002", new Object[]{"zbe", "zbf", "zbg", "zbi", F2.class, "zbh"});
        }
        if (i6 == 3) {
            return new C1054e3();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbj = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
