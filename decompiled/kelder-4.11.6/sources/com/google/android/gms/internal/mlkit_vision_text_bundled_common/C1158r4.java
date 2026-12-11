package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.r4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1158r4 extends AbstractC1208y5 {
    private static final C1158r4 zbb;
    private boolean zbh;
    private boolean zbi;
    private E5 zbm;
    private boolean zbn;
    private boolean zbo;
    private String zbp;
    private E5 zbq;
    private N5 zbd = N5.f7726T;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbj = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbk = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbl = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1158r4 c1158r4 = new C1158r4();
        zbb = c1158r4;
        AbstractC1208y5.d(C1158r4.class, c1158r4);
    }

    public C1158r4() {
        V5 v52 = V5.f7786V;
        this.zbm = v52;
        this.zbp = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbq = v52;
    }

    public static C1143p4 o() {
        return (C1143p4) zbb.k();
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u000e\u0000\u0000\u0001\u0010\u000e\u0001\u0002\u0000\u00012\u0004\u0007\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0007\tȈ\nȈ\u000bȚ\f\u0007\rȈ\u000e\u0007\u000fȈ\u0010Ț", new Object[]{"zbd", AbstractC1151q4.f7949a, "zbi", "zbe", "zbf", "zbj", "zbh", "zbk", "zbl", "zbm", "zbn", "zbg", "zbo", "zbp", "zbq"});
        }
        if (i6 == 3) {
            return new C1158r4();
        }
        if (i6 == 4) {
            return new C1143p4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
