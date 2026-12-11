package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class F3 extends AbstractC1208y5 {
    private static final F3 zbb;
    private E5 zbd = V5.f7786V;

    static {
        F3 f32 = new F3();
        zbb = f32;
        AbstractC1208y5.d(F3.class, f32);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", E3.class});
        }
        if (i6 == 3) {
            return new F3();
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
