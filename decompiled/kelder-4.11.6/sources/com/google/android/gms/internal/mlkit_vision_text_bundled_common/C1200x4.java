package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.x4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1200x4 extends AbstractC1208y5 {
    private static final C1200x4 zbb;
    private E5 zbd = V5.f7786V;
    private int zbe;

    static {
        C1200x4 c1200x4 = new C1200x4();
        zbb = c1200x4;
        AbstractC1208y5.d(C1200x4.class, c1200x4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\f", new Object[]{"zbd", L3.class, "zbe"});
        }
        if (i6 == 3) {
            return new C1200x4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
