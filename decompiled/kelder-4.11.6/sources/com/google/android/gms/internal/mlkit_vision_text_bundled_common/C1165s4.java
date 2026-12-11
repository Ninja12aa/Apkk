package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.s4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1165s4 extends AbstractC1208y5 {
    private static final C1165s4 zbb;
    private int zbd;
    private C1056e5 zbe;

    static {
        C1165s4 c1165s4 = new C1165s4();
        zbb = c1165s4;
        AbstractC1208y5.d(C1165s4.class, c1165s4);
    }

    public static C1165s4 o() {
        return zbb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zbd", "zbe"});
        }
        if (i6 == 3) {
            return new C1165s4();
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
