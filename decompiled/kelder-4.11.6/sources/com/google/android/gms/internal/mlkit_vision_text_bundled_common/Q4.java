package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class Q4 extends AbstractC1208y5 {
    private static final Q4 zbb;
    private int zbd;
    private C1186v4 zbe;
    private int zbh;
    private int zbi;
    private byte zbj = 2;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private C5 zbg = C1215z5.f7965V;

    static {
        Q4 q42 = new Q4();
        zbb = q42;
        AbstractC1208y5.d(Q4.class, q42);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbj);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ᐉ\u0000\u0002ဈ\u0001\u0003\u0016\u0004င\u0002\u0005᠌\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", C1026b.f7811e});
        }
        if (i6 == 3) {
            return new Q4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbj = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
