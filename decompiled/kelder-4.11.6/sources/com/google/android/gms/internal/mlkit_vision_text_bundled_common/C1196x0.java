package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1196x0 extends AbstractC1208y5 {
    private static final C1196x0 zbb;
    private int zbd;
    private C5 zbe = C1215z5.f7965V;

    static {
        C1196x0 c1196x0 = new C1196x0();
        zbb = c1196x0;
        AbstractC1208y5.d(C1196x0.class, c1196x0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u0004\u0002'", new Object[]{"zbd", "zbe"});
        }
        if (i6 == 3) {
            return new C1196x0();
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
