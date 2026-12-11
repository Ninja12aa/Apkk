package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class A6 extends AbstractC1208y5 {
    private static final A6 zbb;
    private int zbd;
    private boolean zbf;
    private int zbg;
    private boolean zbj;
    private int zbm;
    private int zbn;
    private boolean zbo;
    private int zbe = -1;
    private AbstractC1096j5 zbh = AbstractC1096j5.f7893T;
    private String zbi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private boolean zbk = true;
    private boolean zbl = true;

    static {
        A6 a6 = new A6();
        zbb = a6;
        AbstractC1208y5.d(A6.class, a6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            Q3 q32 = Q3.f7755x;
            Q3 q33 = Q3.f7756y;
            return new W5(zbb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\t᠌\b\n᠌\t\u000bဇ\n", new Object[]{"zbd", "zbe", "zbf", "zbg", q32, "zbh", "zbi", "zbj", "zbk", "zbl", "zbm", q33, "zbn", q33, "zbo"});
        }
        if (i6 == 3) {
            return new A6();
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
