package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.o6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1137o6 extends AbstractC1208y5 {
    private static final C1137o6 zbb;
    private E5 zbd = V5.f7786V;

    static {
        C1137o6 c1137o6 = new C1137o6();
        zbb = c1137o6;
        AbstractC1208y5.d(C1137o6.class, c1137o6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", C1145p6.class});
        }
        if (i6 == 3) {
            return new C1137o6();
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
