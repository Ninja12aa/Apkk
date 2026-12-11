package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1083i0 extends AbstractC1208y5 {
    private static final C1083i0 zbb;
    private int zbd;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private AbstractC1096j5 zbf;
    private C1091j0 zbg;
    private String zbh;
    private AbstractC1096j5 zbi;
    private C1091j0 zbj;
    private String zbk;
    private AbstractC1096j5 zbl;
    private C1091j0 zbm;
    private String zbn;
    private String zbo;
    private C1091j0 zbp;

    static {
        C1083i0 c1083i0 = new C1083i0();
        zbb = c1083i0;
        AbstractC1208y5.d(C1083i0.class, c1083i0);
    }

    public C1083i0() {
        C1088i5 c1088i5 = AbstractC1096j5.f7893T;
        this.zbf = c1088i5;
        this.zbh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbi = c1088i5;
        this.zbk = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbl = c1088i5;
        this.zbn = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbo = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ည\u0004\u0004ဈ\u0003\u0005ဈ\u0006\u0006ည\u0007\u0007ဈ\t\bဈ\n\tဉ\u0002\nဉ\u0005\u000bဉ\b\fဉ\u000b", new Object[]{"zbd", "zbe", "zbf", "zbi", "zbh", "zbk", "zbl", "zbn", "zbo", "zbg", "zbj", "zbm", "zbp"});
        }
        if (i6 == 3) {
            return new C1083i0();
        }
        if (i6 == 4) {
            return new O(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
