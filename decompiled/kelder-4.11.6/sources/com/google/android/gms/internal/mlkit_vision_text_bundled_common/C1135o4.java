package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.o4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1135o4 extends AbstractC1208y5 {
    private static final C1135o4 zbb;
    private int zbd;
    private C1158r4 zbe;
    private double zbf;
    private double zbg;

    static {
        C1135o4 c1135o4 = new C1135o4();
        zbb = c1135o4;
        AbstractC1208y5.d(C1135o4.class, c1135o4);
    }

    public static C1127n4 o() {
        return (C1127n4) zbb.k();
    }

    public static /* synthetic */ void p(C1135o4 c1135o4, C1158r4 c1158r4) {
        c1135o4.zbe = c1158r4;
        c1135o4.zbd |= 1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0000\u0003\u0000", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new C1135o4();
        }
        if (i6 == 4) {
            return new C1127n4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
