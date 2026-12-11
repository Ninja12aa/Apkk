package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1195x extends AbstractC1208y5 {
    private static final C1195x zbb;
    private int zbd;
    private int zbf;
    private float zbh;
    private boolean zbi;
    private boolean zbj;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1195x c1195x = new C1195x();
        zbb = c1195x;
        AbstractC1208y5.d(C1195x.class, c1195x);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ခ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj"});
        }
        if (i6 == 3) {
            return new C1195x();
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
