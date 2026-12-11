package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.e2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1053e2 extends AbstractC1208y5 {
    private static final C1053e2 zbb;
    private int zbd;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private int zbf;

    static {
        C1053e2 c1053e2 = new C1053e2();
        zbb = c1053e2;
        AbstractC1208y5.d(C1053e2.class, c1053e2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001", new Object[]{"zbd", "zbe", "zbf", C1026b.f7828w});
        }
        if (i6 == 3) {
            return new C1053e2();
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
