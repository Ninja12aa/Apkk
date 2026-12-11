package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class z6 extends AbstractC1208y5 {
    private static final z6 zbb;
    private int zbd;
    private boolean zbe;
    private int zbf;
    private int zbh;
    private int zbi;
    private int zbj;
    private int zbk;
    private boolean zbg = true;
    private String zbl = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbm = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        z6 z6Var = new z6();
        zbb = z6Var;
        AbstractC1208y5.d(z6.class, z6Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            Q3 q32 = Q3.f7754w;
            Q3 q33 = Q3.f7752u;
            Q3 q34 = Q3.f7753v;
            return new W5(zbb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006\bဈ\u0007\tဈ\b", new Object[]{"zbd", "zbe", "zbf", q32, "zbg", "zbh", q33, "zbi", q34, "zbj", q34, "zbk", q34, "zbl", "zbm"});
        }
        if (i6 == 3) {
            return new z6();
        }
        if (i6 == 4) {
            return new U4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
