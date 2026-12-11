package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class L3 extends AbstractC1208y5 {
    private static final L3 zbb;
    private int zbd;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private float zbf;
    private E5 zbg;
    private E5 zbh;

    static {
        L3 l32 = new L3();
        zbb = l32;
        AbstractC1208y5.d(L3.class, l32);
    }

    public L3() {
        V5 v52 = V5.f7786V;
        this.zbg = v52;
        this.zbh = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u0005\u0000\u0000\u0001\u007f\u0005\u0000\u0002\u0000\u0001\f\u0002Ȉ\u0003\u0001\u0004Ț\u007fȚ", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        }
        if (i6 == 3) {
            return new L3();
        }
        if (i6 == 4) {
            return new C1022a3(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
