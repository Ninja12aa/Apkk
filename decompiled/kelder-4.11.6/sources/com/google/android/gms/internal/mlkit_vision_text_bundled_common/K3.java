package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class K3 extends AbstractC1208y5 {
    private static final K3 zbb;
    private int zbd;
    private E5 zbf;
    private E5 zbg;
    private C3 zbh;
    private byte zbi = 2;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        K3 k32 = new K3();
        zbb = k32;
        AbstractC1208y5.d(K3.class, k32);
    }

    public K3() {
        V5 v52 = V5.f7786V;
        this.zbf = v52;
        this.zbg = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbi);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0004\u0000\u0001\u0001Ϫ\u0004\u0000\u0002\u0001\u0001ဈ\u0000\u0002\u001a\u0003ᐉ\u0001Ϫ\u001a", new Object[]{"zbd", "zbe", "zbf", "zbh", "zbg"});
        }
        if (i6 == 3) {
            return new K3();
        }
        if (i6 == 4) {
            return new C1022a3(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbi = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
