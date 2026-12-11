package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.k2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1101k2 extends AbstractC1208y5 {
    private static final C1101k2 zbb;
    private int zbd;
    private int zbf;
    private int zbg;
    private float zbi;
    private E5 zbe = V5.f7786V;
    private String zbh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1101k2 c1101k2 = new C1101k2();
        zbb = c1101k2;
        AbstractC1208y5.d(C1101k2.class, c1101k2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001c\u0002င\u0000\u0003င\u0001\u0004ဈ\u0002\u0005ခ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i6 == 3) {
            return new C1101k2();
        }
        if (i6 == 4) {
            return new M1(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
