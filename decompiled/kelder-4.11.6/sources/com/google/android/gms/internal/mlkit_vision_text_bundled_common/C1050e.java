package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1050e extends AbstractC1208y5 {
    private static final C1050e zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private byte zbg = 2;

    static {
        C1050e c1050e = new C1050e();
        zbb = c1050e;
        AbstractC1208y5.d(C1050e.class, c1050e);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbg);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new C1050e();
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
}
