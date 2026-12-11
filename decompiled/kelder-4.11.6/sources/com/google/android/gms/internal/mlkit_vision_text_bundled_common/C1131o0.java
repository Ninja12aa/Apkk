package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1131o0 extends AbstractC1208y5 {
    private static final C1131o0 zbb;
    private int zbd;
    private double zbe;
    private double zbf;
    private double zbh;
    private boolean zbi;
    private double zbj;
    private double zbk;
    private byte zbl = 2;
    private String zbg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1131o0 c1131o0 = new C1131o0();
        zbb = c1131o0;
        AbstractC1208y5.d(C1131o0.class, c1131o0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbl);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0007\u0000\u0001\u0001\b\u0007\u0000\u0000\u0002\u0001ᔀ\u0000\u0002ᔀ\u0001\u0004က\u0005\u0005က\u0006\u0006ဇ\u0004\u0007က\u0003\bဈ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbj", "zbk", "zbi", "zbh", "zbg"});
        }
        if (i6 == 3) {
            return new C1131o0();
        }
        if (i6 == 4) {
            return new O(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbl = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
