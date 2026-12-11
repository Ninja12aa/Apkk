package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class E0 extends AbstractC1208y5 {
    private static final E0 zbb;
    private int zbd;
    private Object zbf;
    private A0 zbg;
    private E5 zbk;
    private E5 zbl;
    private E5 zbn;
    private int zbe = 0;
    private N5 zbm = N5.f7726T;
    private String zbh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbj = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        E0 e02 = new E0();
        zbb = e02;
        AbstractC1208y5.d(E0.class, e02);
    }

    public E0() {
        V5 v52 = V5.f7786V;
        this.zbk = v52;
        this.zbl = v52;
        this.zbn = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\t\u0001\u0001\u0001\u000b\t\u0001\u0003\u0000\u0001ဉ\u0000\u0002Ȉ\u0003\u001b\u0004\u001b\u0005<\u0000\b2\t\u001b\nȈ\u000bȈ", new Object[]{"zbf", "zbe", "zbd", "zbg", "zbh", "zbk", C0.class, "zbl", D0.class, C1210z0.class, "zbm", B0.f7705a, "zbn", C1056e5.class, "zbi", "zbj"});
        }
        if (i6 == 3) {
            return new E0();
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
