package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.n1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1124n1 extends AbstractC1208y5 {
    private static final C1124n1 zbb;
    private Object zbe;
    private int zbd = 0;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1124n1 c1124n1 = new C1124n1();
        zbb = c1124n1;
        AbstractC1208y5.d(C1124n1.class, c1124n1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȼ\u0000\u0003=\u0000\u0004Ȉ\u0005Ȉ", new Object[]{"zbe", "zbd", "zbf", "zbg", "zbh"});
        }
        if (i6 == 3) {
            return new C1124n1();
        }
        if (i6 == 4) {
            return new C1044d1(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
