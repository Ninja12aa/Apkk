package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1067g0 extends AbstractC1208y5 {
    private static final C1067g0 zbb;
    private E5 zbd = V5.f7786V;

    static {
        C1067g0 c1067g0 = new C1067g0();
        zbb = c1067g0;
        AbstractC1208y5.d(C1067g0.class, c1067g0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", C1059f0.class});
        }
        if (i6 == 3) {
            return new C1067g0();
        }
        if (i6 == 4) {
            return new O(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
