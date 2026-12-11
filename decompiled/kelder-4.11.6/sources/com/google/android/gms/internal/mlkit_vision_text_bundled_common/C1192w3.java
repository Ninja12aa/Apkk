package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.w3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1192w3 extends AbstractC1187v5 {
    private static final C1192w3 zbd;
    private int zbe;
    private boolean zbf;
    private byte zbg = 2;

    static {
        C1192w3 c1192w3 = new C1192w3();
        zbd = c1192w3;
        AbstractC1208y5.d(C1192w3.class, c1192w3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbg);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဇ\u0000", new Object[]{"zbe", "zbf"});
        }
        if (i6 == 3) {
            return new C1192w3();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbg = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
