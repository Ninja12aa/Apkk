package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1059f0 extends AbstractC1208y5 {
    private static final C1059f0 zbb;
    private int zbd;
    private int zbf;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private B5 zbg = C1152q5.f7950V;
    private String zbh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private E5 zbi = V5.f7786V;

    static {
        C1059f0 c1059f0 = new C1059f0();
        zbb = c1059f0;
        AbstractC1208y5.d(C1059f0.class, c1059f0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001ဈ\u0000\u0002င\u0001\u0003$\u0004ဈ\u0002\u0005\u001a", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i6 == 3) {
            return new C1059f0();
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
