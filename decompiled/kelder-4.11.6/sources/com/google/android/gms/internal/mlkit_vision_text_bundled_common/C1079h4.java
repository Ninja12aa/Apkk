package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.h4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1079h4 extends AbstractC1208y5 {
    private static final C1079h4 zbb;
    private int zbd;
    private double zbe;
    private double zbf;

    static {
        C1079h4 c1079h4 = new C1079h4();
        zbb = c1079h4;
        AbstractC1208y5.d(C1079h4.class, c1079h4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001က\u0000\u0002က\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new C1079h4();
        }
        if (i6 == 4) {
            return new C1022a3(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
