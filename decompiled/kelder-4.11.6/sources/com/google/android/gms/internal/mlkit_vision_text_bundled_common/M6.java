package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class M6 extends AbstractC1208y5 {
    private static final M6 zbb;
    private int zbd;
    private int zbf;
    private boolean zbh;
    private E5 zbj;
    private E5 zbk;
    private E5 zbl;
    private int zbm;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        M6 m6 = new M6();
        zbb = m6;
        AbstractC1208y5.d(M6.class, m6);
    }

    public M6() {
        V5 v52 = V5.f7786V;
        this.zbj = v52;
        this.zbk = v52;
        this.zbl = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\t\u0000\u0001\u0001\n\t\u0000\u0003\u0000\u0001ဈ\u0000\u0002င\u0001\u0003\u001a\u0004\u001b\u0006ဈ\u0002\u0007ဇ\u0003\bဈ\u0004\t\u001a\nင\u0005", new Object[]{"zbd", "zbe", "zbf", "zbj", "zbk", K6.class, "zbg", "zbh", "zbi", "zbl", "zbm"});
        }
        if (i6 == 3) {
            return new M6();
        }
        if (i6 == 4) {
            return new I6(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
