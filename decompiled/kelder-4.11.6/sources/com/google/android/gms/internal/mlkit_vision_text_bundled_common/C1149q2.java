package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.q2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1149q2 extends AbstractC1208y5 {
    private static final C1149q2 zbb;
    private int zbd;
    private boolean zbe;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1149q2 c1149q2 = new C1149q2();
        zbb = c1149q2;
        AbstractC1208y5.d(C1149q2.class, c1149q2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new C1149q2();
        }
        if (i6 == 4) {
            return new M1(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
