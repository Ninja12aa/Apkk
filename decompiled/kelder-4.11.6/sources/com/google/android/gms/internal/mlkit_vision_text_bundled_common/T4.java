package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class T4 extends AbstractC1208y5 {
    private static final T4 zbb;
    private int zbA;
    private float zbB;
    private int zbC;
    private float zbD;
    private int zbE;
    private byte zbF = 2;
    private int zbd;
    private E5 zbe;
    private C1186v4 zbf;
    private C1186v4 zbg;
    private String zbh;
    private float zbi;
    private E5 zbj;
    private E5 zbk;
    private boolean zbl;
    private String zbm;
    private boolean zbn;
    private E5 zbo;
    private boolean zbp;
    private boolean zbq;
    private boolean zbr;
    private int zbs;
    private int zbt;
    private int zbu;
    private int zbv;
    private int zbw;
    private int zbx;
    private String zby;
    private float zbz;

    static {
        T4 t42 = new T4();
        zbb = t42;
        AbstractC1208y5.d(T4.class, t42);
    }

    public T4() {
        V5 v52 = V5.f7786V;
        this.zbe = v52;
        this.zbh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbj = v52;
        this.zbk = v52;
        this.zbm = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbo = v52;
        this.zbp = true;
        this.zby = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbC = 1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbF);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u001b\u0000\u0001\u0001\u001b\u001b\u0000\u0004\u0004\u0001Л\u0002ᔉ\u0000\u0003ᐉ\u0001\u0004ဈ\u0002\u0005ခ\u0003\u0006\u001b\u0007ဇ\u0004\bဈ\u0005\tЛ\nဇ\u0006\u000b\u001b\fဇ\u0007\rဇ\b\u000eဇ\t\u000fင\u000b\u0010င\f\u0011င\r\u0012င\u000e\u0013င\u000f\u0014ဈ\u0010\u0015ခ\u0011\u0016᠌\u0012\u0017᠌\u0014\u0018ခ\u0013\u0019ခ\u0015\u001aင\u0016\u001bင\n", new Object[]{"zbd", "zbe", M4.class, "zbf", "zbg", "zbh", "zbi", "zbk", C1193w4.class, "zbl", "zbm", "zbj", C1207y4.class, "zbn", "zbo", L4.class, "zbp", "zbq", "zbr", "zbt", "zbu", "zbv", "zbw", "zbx", "zby", "zbz", "zbA", C1026b.f7811e, "zbC", Q3.j, "zbB", "zbD", "zbE", "zbs"});
        }
        if (i6 == 3) {
            return new T4();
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
