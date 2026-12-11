package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class S extends AbstractC1208y5 {
    private static final S zbb;
    private int zbd;
    private Object zbf;
    private int zbe = 0;
    private String zbg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        S s6 = new S();
        zbb = s6;
        AbstractC1208y5.d(S.class, s6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"zbf", "zbe", "zbd", "zbg", M.class, N.class, V.class, Q.class});
        }
        if (i6 == 3) {
            return new S();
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
