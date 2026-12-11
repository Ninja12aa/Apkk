package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class C3 extends AbstractC1187v5 {
    private static final C3 zbd;
    private byte zbe = 2;

    static {
        C3 c32 = new C3();
        zbd = c32;
        AbstractC1208y5.d(C3.class, c32);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbe);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001\u0000", null);
        }
        if (i6 == 3) {
            return new C3();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbe = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
