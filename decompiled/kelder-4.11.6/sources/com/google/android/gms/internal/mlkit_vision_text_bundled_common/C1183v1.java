package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.v1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1183v1 extends AbstractC1208y5 {
    private static final C1183v1 zbb;
    private int zbd;
    private String zbe = "en";
    private int zbf = -1;
    private float zbg;
    private E5 zbh;
    private E5 zbi;

    static {
        C1183v1 c1183v1 = new C1183v1();
        zbb = c1183v1;
        AbstractC1208y5.d(C1183v1.class, c1183v1);
    }

    public C1183v1() {
        V5 v52 = V5.f7786V;
        this.zbh = v52;
        this.zbi = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ခ\u0002\u0004\u001a\u0005\u001a", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i6 == 3) {
            return new C1183v1();
        }
        if (i6 == 4) {
            return new C1044d1(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
