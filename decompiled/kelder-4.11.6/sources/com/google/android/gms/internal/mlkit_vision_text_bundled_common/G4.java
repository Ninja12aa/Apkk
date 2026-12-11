package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class G4 extends AbstractC1187v5 {
    private static final G4 zbd;
    private int zbA;
    private float zbB;
    private boolean zbC;
    private int zbD;
    private byte zbE = 2;
    private int zbe;
    private E5 zbf;
    private C1186v4 zbg;
    private C1186v4 zbh;
    private C1186v4 zbi;
    private String zbj;
    private float zbk;
    private E5 zbl;
    private E5 zbm;
    private float zbn;
    private String zbo;
    private boolean zbp;
    private E5 zbq;
    private int zbr;
    private int zbs;
    private boolean zbt;
    private C4 zbu;
    private boolean zbv;
    private int zbw;
    private int zbx;
    private int zby;
    private X4 zbz;

    static {
        G4 g42 = new G4();
        zbd = g42;
        AbstractC1208y5.d(G4.class, g42);
    }

    public G4() {
        V5 v52 = V5.f7786V;
        this.zbf = v52;
        this.zbj = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbl = v52;
        this.zbm = v52;
        this.zbo = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbq = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbE);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001\u0019\u0000\u0001\u0001d\u0019\u0000\u0004\u0006\u0001Л\u0002ᐉ\u0000\u0003ᐉ\u0001\u0004ဈ\u0003\u0005ခ\u0004\u0006\u001b\u0007ခ\u0005\bဈ\u0006\tЛ\nဇ\u0007\u000b\u001b\fင\b\rင\t\u000eဇ\n\u000fᐉ\u000b\u0010ဇ\f\u0011င\r\u0012င\u000e\u0013ᐉ\u0002\u0014င\u000f\u0015ဉ\u0010\u0016᠌\u0011\u0017ခ\u0012\u0018ဇ\u0013dင\u0014", new Object[]{"zbe", "zbf", T4.class, "zbg", "zbh", "zbj", "zbk", "zbm", C1193w4.class, "zbn", "zbo", "zbl", C1207y4.class, "zbp", "zbq", L4.class, "zbr", "zbs", "zbt", "zbu", "zbv", "zbw", "zbx", "zbi", "zby", "zbz", "zbA", C1026b.f7811e, "zbB", "zbC", "zbD"});
        }
        if (i6 == 3) {
            return new G4();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbE = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
