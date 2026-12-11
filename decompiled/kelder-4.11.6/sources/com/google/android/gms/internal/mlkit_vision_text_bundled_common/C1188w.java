package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1188w extends AbstractC1208y5 {
    private static final C1188w zbb;
    private int zbd;
    private int zbe;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private float zbg;
    private float zbh;

    static {
        C1188w c1188w = new C1188w();
        zbb = c1188w;
        AbstractC1208y5.d(C1188w.class, c1188w);
    }

    public static C1188w o() {
        return zbb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ခ\u0002\u0004ခ\u0003", new Object[]{"zbd", "zbe", C1026b.f7813g, "zbf", "zbg", "zbh"});
        }
        if (i6 == 3) {
            return new C1188w();
        }
        if (i6 == 4) {
            return new C1042d(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
