package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1167t extends AbstractC1208y5 {
    private static final C1167t zbb;
    private N5 zbd = N5.f7726T;

    static {
        C1167t c1167t = new C1167t();
        zbb = c1167t;
        AbstractC1208y5.d(C1167t.class, c1167t);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"zbd", AbstractC1160s.f7954a});
        }
        if (i6 == 3) {
            return new C1167t();
        }
        if (i6 == 4) {
            return new C1042d(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
