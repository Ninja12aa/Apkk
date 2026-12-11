package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.i4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1087i4 extends AbstractC1208y5 {
    private static final C1087i4 zbb;
    private E5 zbd = V5.f7786V;

    static {
        C1087i4 c1087i4 = new C1087i4();
        zbb = c1087i4;
        AbstractC1208y5.d(C1087i4.class, c1087i4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", C1079h4.class});
        }
        if (i6 == 3) {
            return new C1087i4();
        }
        if (i6 == 4) {
            return new C1022a3(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
