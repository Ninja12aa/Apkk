package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.e5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1056e5 extends AbstractC1208y5 {
    private static final C1056e5 zbb;
    private String zbd = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private AbstractC1096j5 zbe = AbstractC1096j5.f7893T;

    static {
        C1056e5 c1056e5 = new C1056e5();
        zbb = c1056e5;
        AbstractC1208y5.d(C1056e5.class, c1056e5);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"zbd", "zbe"});
        }
        if (i6 == 3) {
            return new C1056e5();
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
