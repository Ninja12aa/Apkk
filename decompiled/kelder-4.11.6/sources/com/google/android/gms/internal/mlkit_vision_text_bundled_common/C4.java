package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class C4 extends AbstractC1208y5 {
    private static final C4 zbb;
    private B5 zbA;
    private C5 zbB;
    private float zbC;
    private int zbD;
    private int zbE;
    private byte zbF = 2;
    private int zbd;
    private C1186v4 zbe;
    private float zbf;
    private AbstractC1096j5 zbg;
    private AbstractC1096j5 zbh;
    private C1186v4 zbi;
    private int zbj;
    private E5 zbk;
    private boolean zbl;
    private boolean zbm;
    private E5 zbn;
    private String zbo;
    private String zbp;
    private E5 zbq;
    private E5 zbr;
    private int zbs;
    private int zbt;
    private float zbu;
    private float zbv;
    private float zbw;
    private int zbx;
    private J4 zby;
    private E5 zbz;

    static {
        C4 c42 = new C4();
        zbb = c42;
        AbstractC1208y5.d(C4.class, c42);
    }

    public C4() {
        C1088i5 c1088i5 = AbstractC1096j5.f7893T;
        this.zbg = c1088i5;
        this.zbh = c1088i5;
        V5 v52 = V5.f7786V;
        this.zbk = v52;
        this.zbn = v52;
        this.zbo = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbp = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbq = v52;
        this.zbr = v52;
        this.zbt = 1;
        this.zbz = v52;
        this.zbA = C1152q5.f7950V;
        this.zbB = C1215z5.f7965V;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbF);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u001b\u0000\u0001\u0001d\u001b\u0000\u0007\u0007\u0001ᔉ\u0000\u0002ခ\u0001\u0003ည\u0002\u0004ည\u0003\u0005င\u0005\u0006ᐉ\u0004\u0007Л\bဇ\u0006\tဇ\u0007\nЛ\u000bဈ\b\fЛ\rЛ\u000eင\n\u000f᠌\u000b\u0010ခ\u000e\u0011ဈ\t\u0012င\u000f\u0013ဉ\u0010\u0014Л\u0015\u0013\u0016\u0016\u0017ခ\f\u0018ခ\r\u0019ခ\u0011\u001aင\u0012dင\u0013", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbj", "zbi", "zbk", D4.class, "zbl", "zbm", "zbn", Z4.class, "zbo", "zbq", C1186v4.class, "zbr", C1207y4.class, "zbs", "zbt", Q3.j, "zbw", "zbp", "zbx", "zby", "zbz", C1186v4.class, "zbA", "zbB", "zbu", "zbv", "zbC", "zbD", "zbE"});
        }
        if (i6 == 3) {
            return new C4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbF = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
