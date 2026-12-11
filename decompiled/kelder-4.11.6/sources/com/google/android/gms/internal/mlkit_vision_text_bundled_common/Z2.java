package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class Z2 extends AbstractC1208y5 {
    private static final Z2 zbb;
    private int zbd;
    private J2 zbg;
    private J2 zbh;
    private boolean zbi;
    private boolean zbj;
    private boolean zbk;
    private C1129n6 zbm;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private int zbl = 1;

    static {
        Z2 z2 = new Z2();
        zbb = z2;
        AbstractC1208y5.d(Z2.class, z2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\t\u0000\u0001\u0001\n\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0005\u0003ဇ\u0006\u0004ဉ\u0002\u0006ဇ\u0004\u0007င\u0007\bဉ\b\tဉ\u0003\nဈ\u0001", new Object[]{"zbd", "zbe", "zbj", "zbk", "zbg", "zbi", "zbl", "zbm", "zbh", "zbf"});
        }
        if (i6 == 3) {
            return new Z2();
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
