package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.m4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1119m4 extends AbstractC1208y5 {
    private static final C1119m4 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private int zbh;
    private float zbi;
    private byte zbj = 2;

    static {
        C1119m4 c1119m4 = new C1119m4();
        zbb = c1119m4;
        AbstractC1208y5.d(C1119m4.class, c1119m4);
    }

    public static C1119m4 t() {
        return zbb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbj);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0004\u0001ᔄ\u0000\u0002ᔄ\u0001\u0003ᔄ\u0002\u0004ᔄ\u0003\u0005ခ\u0004", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i6 == 3) {
            return new C1119m4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbj = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final float o() {
        return this.zbi;
    }

    public final int p() {
        return this.zbh;
    }

    public final int q() {
        return this.zbe;
    }

    public final int r() {
        return this.zbf;
    }

    public final int s() {
        return this.zbg;
    }
}
