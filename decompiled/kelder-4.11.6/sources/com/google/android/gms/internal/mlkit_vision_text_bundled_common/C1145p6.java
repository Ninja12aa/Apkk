package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.p6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1145p6 extends AbstractC1208y5 {
    private static final C1145p6 zbb;
    private int zbd;
    private D6 zbe;
    private E5 zbf;
    private E5 zbg;

    static {
        C1145p6 c1145p6 = new C1145p6();
        zbb = c1145p6;
        AbstractC1208y5.d(C1145p6.class, c1145p6);
    }

    public C1145p6() {
        V5 v52 = V5.f7786V;
        this.zbf = v52;
        this.zbg = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003\u001b", new Object[]{"zbd", "zbe", "zbf", M6.class, "zbg", C1129n6.class});
        }
        if (i6 == 3) {
            return new C1145p6();
        }
        if (i6 == 4) {
            return new U4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
