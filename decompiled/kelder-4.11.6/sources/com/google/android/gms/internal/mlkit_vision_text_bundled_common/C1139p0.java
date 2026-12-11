package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1139p0 extends AbstractC1208y5 {
    private static final C1139p0 zbb;
    private int zbd;
    private Object zbf;
    private int zbe = 0;
    private String zbg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private AbstractC1096j5 zbi = AbstractC1096j5.f7893T;

    static {
        C1139p0 c1139p0 = new C1139p0();
        zbb = c1139p0;
        AbstractC1208y5.d(C1139p0.class, c1139p0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003<\u0000\u0004<\u0000\u0005ည\u0002", new Object[]{"zbf", "zbe", "zbd", "zbg", "zbh", C1123n0.class, C1175u0.class, "zbi"});
        }
        if (i6 == 3) {
            return new C1139p0();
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
