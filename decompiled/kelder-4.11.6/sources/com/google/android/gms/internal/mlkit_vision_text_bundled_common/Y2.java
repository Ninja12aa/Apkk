package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class Y2 extends AbstractC1208y5 {
    private static final Y2 zbb;
    private int zbd;
    private X2 zbg;
    private J2 zbh;
    private J2 zbi;
    private C1169t1 zbj;
    private float zbm;
    private E5 zbn;
    private E5 zbo;
    private boolean zbp;
    private C1129n6 zbq;
    private int zbr;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbk = "en";
    private int zbl = -1;

    static {
        Y2 y22 = new Y2();
        zbb = y22;
        AbstractC1208y5.d(Y2.class, y22);
    }

    public Y2() {
        V5 v52 = V5.f7786V;
        this.zbn = v52;
        this.zbo = v52;
        this.zbr = -1;
    }

    public static W2 o() {
        return (W2) zbb.k();
    }

    public static /* synthetic */ void p(Y2 y22) {
        y22.zbd |= 1;
        y22.zbe = "PassThroughCoarseClassifier";
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u000e\u0000\u0001\u0001\u000f\u000e\u0000\u0002\u0000\u0001ဈ\u0000\u0002င\u0007\u0003ခ\b\u0004\u001a\u0005\u001a\u0006ဉ\u0002\bဇ\t\tဉ\n\nဉ\u0003\u000bဈ\u0006\fဉ\u0004\rင\u000b\u000eဉ\u0005\u000fဈ\u0001", new Object[]{"zbd", "zbe", "zbl", "zbm", "zbn", "zbo", "zbg", "zbp", "zbq", "zbh", "zbk", "zbi", "zbr", "zbj", "zbf"});
        }
        if (i6 == 3) {
            return new Y2();
        }
        if (i6 == 4) {
            return new W2(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
