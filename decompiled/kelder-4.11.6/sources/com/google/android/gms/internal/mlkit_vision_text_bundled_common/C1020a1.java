package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.a1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1020a1 extends AbstractC1208y5 {
    private static final C1020a1 zbb;
    private String zbd = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private E5 zbe = V5.f7786V;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1020a1 c1020a1 = new C1020a1();
        zbb = c1020a1;
        AbstractC1208y5.d(C1020a1.class, c1020a1);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003Ȉ", new Object[]{"zbd", "zbe", Z0.class, "zbf"});
        }
        if (i6 == 3) {
            return new C1020a1();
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
