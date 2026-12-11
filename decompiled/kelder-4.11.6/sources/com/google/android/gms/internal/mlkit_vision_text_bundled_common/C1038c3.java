package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.c3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1038c3 extends AbstractC1208y5 {
    private static final C1038c3 zbb;
    private int zbd;
    private E5 zbe = V5.f7786V;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1038c3 c1038c3 = new C1038c3();
        zbb = c1038c3;
        AbstractC1208y5.d(C1038c3.class, c1038c3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000", new Object[]{"zbd", "zbe", C1030b3.class, "zbf"});
        }
        if (i6 == 3) {
            return new C1038c3();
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
