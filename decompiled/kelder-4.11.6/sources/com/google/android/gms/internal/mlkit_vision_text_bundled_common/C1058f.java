package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1058f extends AbstractC1208y5 {
    private static final C1058f zbb;
    private int zbd;
    private C1119m4 zbf;
    private byte zbg = 2;
    private E5 zbe = V5.f7786V;

    static {
        C1058f c1058f = new C1058f();
        zbb = c1058f;
        AbstractC1208y5.d(C1058f.class, c1058f);
    }

    public static C1058f p() {
        return zbb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbg);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0002\u0001Л\u0002ᐉ\u0000", new Object[]{"zbd", "zbe", C1050e.class, "zbf"});
        }
        if (i6 == 3) {
            return new C1058f();
        }
        if (i6 == 4) {
            return new C1042d(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbg = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final C1119m4 o() {
        C1119m4 c1119m4 = this.zbf;
        return c1119m4 == null ? C1119m4.t() : c1119m4;
    }
}
