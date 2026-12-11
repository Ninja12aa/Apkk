package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.y3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1206y3 extends AbstractC1208y5 {
    private static final C1206y3 zbb;
    private int zbd;
    private E5 zbe;
    private E5 zbf;
    private E5 zbg;
    private int zbh;
    private E5 zbi;
    private E5 zbj;
    private E5 zbk;
    private E5 zbl;
    private E5 zbm;
    private int zbn;
    private boolean zbo;
    private M3 zbp;
    private N3 zbq;
    private E5 zbr;
    private B3 zbs;
    private String zbt;
    private String zbu;
    private C3 zbv;
    private E5 zbw;
    private byte zbx = 2;

    static {
        C1206y3 c1206y3 = new C1206y3();
        zbb = c1206y3;
        AbstractC1208y5.d(C1206y3.class, c1206y3);
    }

    public C1206y3() {
        V5 v52 = V5.f7786V;
        this.zbe = v52;
        this.zbf = v52;
        this.zbg = v52;
        this.zbi = v52;
        this.zbj = v52;
        this.zbk = v52;
        this.zbl = v52;
        this.zbm = v52;
        this.zbr = v52;
        this.zbt = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbu = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbw = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbx);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0013\u0000\u0001\u0001Ϫ\u0013\u0000\n\b\u0001Л\u0006Л\u0007Л\b\u0004\tЛ\nȚ\u000b\u0004\fᐉ\u0000\rᐉ\u0001\u000eЛ\u000fȚ\u0010Ț\u0011Ț\u0012ဉ\u0002\u0013Ȉ\u0014Ȉ\u0015\u0007ϩᐉ\u0003Ϫ\u001b", new Object[]{"zbd", "zbe", C1199x3.class, "zbf", G3.class, "zbg", I3.class, "zbh", "zbi", K3.class, "zbj", "zbn", "zbp", "zbq", "zbr", C1213z3.class, "zbk", "zbl", "zbm", "zbs", "zbt", "zbu", "zbo", "zbv", "zbw", C1056e5.class});
        }
        if (i6 == 3) {
            return new C1206y3();
        }
        if (i6 == 4) {
            return new C1022a3(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbx = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
