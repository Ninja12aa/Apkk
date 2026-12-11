package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.b1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1028b1 extends AbstractC1208y5 {
    private static final C1028b1 zbb;
    private E5 zbd;
    private E5 zbe;

    static {
        C1028b1 c1028b1 = new C1028b1();
        zbb = c1028b1;
        AbstractC1208y5.d(C1028b1.class, c1028b1);
    }

    public C1028b1() {
        V5 v52 = V5.f7786V;
        this.zbd = v52;
        this.zbe = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zbd", Z0.class, "zbe", C1020a1.class});
        }
        if (i6 == 3) {
            return new C1028b1();
        }
        if (i6 == 4) {
            return new C1189w0(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
