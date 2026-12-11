package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.f1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1060f1 extends AbstractC1208y5 {
    private static final C1060f1 zbb;
    private B5 zbd = C1152q5.f7950V;

    static {
        C1060f1 c1060f1 = new C1060f1();
        zbb = c1060f1;
        AbstractC1208y5.d(C1060f1.class, c1060f1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001$", new Object[]{"zbd"});
        }
        if (i6 == 3) {
            return new C1060f1();
        }
        if (i6 == 4) {
            return new C1044d1(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
