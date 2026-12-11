package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class V extends AbstractC1208y5 {
    private static final V zbb;
    private int zbd;
    private E5 zbe = V5.f7786V;
    private U zbf;
    private float zbg;
    private int zbh;
    private boolean zbi;
    private boolean zbj;

    static {
        V v3 = new V();
        zbb = v3;
        AbstractC1208y5.d(V.class, v3);
        T o6 = T.o();
        EnumC1113l6 enumC1113l6 = EnumC1113l6.f7905U;
        if (o6 == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001\u001b\u0002ဇ\u0003\u0003ဉ\u0000\u0004ခ\u0001\u0005ဇ\u0004\u0006᠌\u0002", new Object[]{"zbd", "zbe", U.class, "zbi", "zbf", "zbg", "zbj", "zbh", C1026b.f7819n});
        }
        if (i6 == 3) {
            return new V();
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
