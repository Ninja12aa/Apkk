package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class T0 extends AbstractC1208y5 {
    private static final T0 zbb;
    private int zbd;
    private String zbe = "visionkit-pa.googleapis.com";
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private E5 zbg = V5.f7786V;

    static {
        T0 t02 = new T0();
        zbb = t02;
        AbstractC1208y5.d(T0.class, t02);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", S0.class});
        }
        if (i6 == 3) {
            return new T0();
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
