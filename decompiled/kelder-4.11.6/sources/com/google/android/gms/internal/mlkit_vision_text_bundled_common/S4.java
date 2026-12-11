package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class S4 extends AbstractC1208y5 {
    private static final S4 zbb;
    private int zbd;
    private int zbe;
    private int zbf;
    private float zbg;
    private float zbh;
    private int zbi;
    private int zbj;
    private int zbk;
    private int zbl;
    private int zbm;
    private float zbo;
    private float zbq;
    private E5 zbr;
    private B5 zbs;
    private B5 zbt;
    private E5 zbu;
    private B5 zbv;
    private B5 zbw;
    private String zbn = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbp = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        S4 s42 = new S4();
        zbb = s42;
        AbstractC1208y5.d(S4.class, s42);
    }

    public S4() {
        V5 v52 = V5.f7786V;
        this.zbr = v52;
        C1152q5 c1152q5 = C1152q5.f7950V;
        this.zbs = c1152q5;
        this.zbt = c1152q5;
        this.zbu = v52;
        this.zbv = c1152q5;
        this.zbw = c1152q5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0006\u0000\u0001င\u0000\u0002င\u0001\u0003ခ\u0002\u0004ခ\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\tင\b\nဈ\u000b\u000b\u001a\fဈ\t\rခ\n\u000eခ\f\u000f$\u0010$\u0011\u001a\u0012$\u0013$", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", "zbm", "zbp", "zbr", "zbn", "zbo", "zbq", "zbs", "zbt", "zbu", "zbv", "zbw"});
        }
        if (i6 == 3) {
            return new S4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
