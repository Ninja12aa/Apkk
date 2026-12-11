package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class S2 extends AbstractC1208y5 {
    private static final S2 zbb;
    private int zbd;
    private R2 zbf;
    private J2 zbg;
    private C1169t1 zbh;
    private C1129n6 zbk;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbi = "en";
    private int zbj = 1;
    private int zbl = -1;
    private String zbm = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        S2 s22 = new S2();
        zbb = s22;
        AbstractC1208y5.d(S2.class, s22);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003᠌\u0005\u0004ဉ\u0006\u0005ဉ\u0002\u0006ဈ\u0004\u0007င\u0007\bဉ\u0003\tဈ\b", new Object[]{"zbd", "zbe", "zbf", "zbj", C1026b.f7805C, "zbk", "zbg", "zbi", "zbl", "zbh", "zbm"});
        }
        if (i6 == 3) {
            return new S2();
        }
        if (i6 == 4) {
            return new C1170t2(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
