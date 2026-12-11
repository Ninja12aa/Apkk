package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.y2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1205y2 extends AbstractC1208y5 {
    private static final C1205y2 zbb;
    private int zbd;
    private Object zbf;
    private int zbg;
    private long zbj;
    private int zbl;
    private int zbe = 0;
    private String zbh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private E5 zbi = V5.f7786V;
    private String zbk = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1205y2 c1205y2 = new C1205y2();
        zbb = c1205y2;
        AbstractC1208y5.d(C1205y2.class, c1205y2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u000b\u0001\u0001\u0001\u000b\u000b\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဈ\u0003\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\nဂ\u0002\u000b᠌\u0004", new Object[]{"zbf", "zbe", "zbd", "zbg", C1026b.f7803A, "zbh", "zbi", C1198x2.class, "zbk", R1.class, V0.class, P1.class, C1204y1.class, T1.class, "zbj", "zbl", C1026b.f7831z});
        }
        if (i6 == 3) {
            return new C1205y2();
        }
        if (i6 == 4) {
            return new C1170t2(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
