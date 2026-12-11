package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class V4 extends AbstractC1208y5 {
    private static final V4 zbb;
    private int zbd;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private double zbf = 1.0d;
    private E5 zbg = V5.f7786V;

    static {
        V4 v4 = new V4();
        zbb = v4;
        AbstractC1208y5.d(V4.class, v4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u000f\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002က\u0001\u000f\u001a", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new V4();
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
