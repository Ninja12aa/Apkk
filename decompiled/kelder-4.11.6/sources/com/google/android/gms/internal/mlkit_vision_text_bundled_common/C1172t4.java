package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.t4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1172t4 extends AbstractC1208y5 {
    private static final C1172t4 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private String zbh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1172t4 c1172t4 = new C1172t4();
        zbb = c1172t4;
        AbstractC1208y5.d(C1172t4.class, c1172t4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ဏ\u0002\u0004ဈ\u0003", new Object[]{"zbd", "zbe", Q3.f7741i, "zbf", Q3.f7740h, "zbg", "zbh"});
        }
        if (i6 == 3) {
            return new C1172t4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
