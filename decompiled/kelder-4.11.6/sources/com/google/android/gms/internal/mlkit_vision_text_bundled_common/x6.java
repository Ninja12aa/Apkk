package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class x6 extends AbstractC1208y5 {
    private static final x6 zbb;
    private int zbd;
    private int zbe;
    private v6 zbh;
    private int zbj;
    private int zbk;
    private int zbn;
    private E5 zbf = V5.f7786V;
    private int zbg = -1;
    private String zbi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private C5 zbl = C1215z5.f7965V;
    private String zbm = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        x6 x6Var = new x6();
        zbb = x6Var;
        AbstractC1208y5.d(x6.class, x6Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006᠌\u0004\u0007᠌\u0005\b'\tဈ\u0006\n᠌\u0007", new Object[]{"zbd", "zbe", Q3.f7747p, "zbf", w6.class, "zbg", "zbh", "zbi", "zbj", Q3.f7748q, "zbk", Q3.f7749r, "zbl", "zbm", "zbn", Q3.f7750s});
        }
        if (i6 == 3) {
            return new x6();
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
