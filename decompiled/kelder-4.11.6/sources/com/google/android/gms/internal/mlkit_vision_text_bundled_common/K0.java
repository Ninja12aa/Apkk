package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class K0 extends AbstractC1208y5 {
    private static final K0 zbb;
    private int zbd;
    private E5 zbe;
    private E5 zbf;
    private E5 zbg;
    private long zbh;
    private String zbi;
    private E5 zbj;
    private String zbk;
    private G0 zbl;
    private A0 zbm;
    private D5 zbn;
    private int zbo;

    static {
        K0 k02 = new K0();
        zbb = k02;
        AbstractC1208y5.d(K0.class, k02);
    }

    public K0() {
        V5 v52 = V5.f7786V;
        this.zbe = v52;
        this.zbf = v52;
        this.zbg = v52;
        this.zbi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbj = v52;
        this.zbk = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbn = K5.f7720V;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001\u001b\u0002\u001b\u0003\u0002\u0004Ȉ\u0005Ț\u0006Ȉ\u0007ဉ\u0001\b%\t\u0004\n\u001b\u000bဉ\u0000", new Object[]{"zbd", "zbe", H0.class, "zbf", I0.class, "zbh", "zbi", "zbj", "zbk", "zbm", "zbn", "zbo", "zbg", F0.class, "zbl"});
        }
        if (i6 == 3) {
            return new K0();
        }
        if (i6 == 4) {
            return new C1189w0(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
