package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class G3 extends AbstractC1208y5 {
    private static final G3 zbb;
    private int zbd;
    private H3 zbh;
    private byte zbi = 2;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        G3 g32 = new G3();
        zbb = g32;
        AbstractC1208y5.d(G3.class, g32);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbi);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0004\u0000\u0001\u0001Ϫ\u0004\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003ᐉ\u0003Ϫဈ\u0002", new Object[]{"zbd", "zbe", "zbf", "zbh", "zbg"});
        }
        if (i6 == 3) {
            return new G3();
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
