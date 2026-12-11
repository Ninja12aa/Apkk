package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.x3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1199x3 extends AbstractC1208y5 {
    private static final C1199x3 zbb;
    private int zbd;
    private E5 zbg;
    private E5 zbh;
    private E5 zbi;
    private E5 zbj;
    private C1192w3 zbk;
    private E5 zbl;
    private int zbm;
    private int zbn;
    private M3 zbo;
    private N3 zbp;
    private E5 zbq;
    private String zbr;
    private B3 zbs;
    private int zbt;
    private E5 zbu;
    private E5 zbv;
    private byte zbw = 2;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1199x3 c1199x3 = new C1199x3();
        zbb = c1199x3;
        AbstractC1208y5.d(C1199x3.class, c1199x3);
    }

    public C1199x3() {
        V5 v52 = V5.f7786V;
        this.zbg = v52;
        this.zbh = v52;
        this.zbi = v52;
        this.zbj = v52;
        this.zbl = v52;
        this.zbq = v52;
        this.zbr = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbu = v52;
        this.zbv = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbw);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0012\u0000\u0001\u0001ϭ\u0012\u0000\b\u0003\u0001Ȉ\u0002Ȉ\u0003Ț\u0004Ț\u0005Ț\u0006Ț\u0007ᐉ\u0000\b\u001b\t\u0004\n\u0004\u000bᐉ\u0001\fᐉ\u0002\r\u001b\u000eȈ\u000fဉ\u0003\u0010\u0004\u0011ȚϭȚ", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", C1056e5.class, "zbm", "zbn", "zbo", "zbp", "zbq", A3.class, "zbr", "zbs", "zbt", "zbu", "zbv"});
        }
        if (i6 == 3) {
            return new C1199x3();
        }
        if (i6 == 4) {
            return new C1022a3(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbw = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
