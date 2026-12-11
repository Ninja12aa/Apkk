package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1099k0 extends AbstractC1187v5 {
    private static final C1099k0 zbd;
    private boolean zbA;
    private int zbe;
    private float zbi;
    private boolean zbl;
    private boolean zbm;
    private boolean zbn;
    private int zbo;
    private C1107l0 zbp;
    private C1019a0 zbq;
    private C1181v zbr;
    private C1075h0 zbs;
    private C1083i0 zbt;
    private C1129n6 zbv;
    private boolean zbw;
    private boolean zbx;
    private int zby;
    private int zbz;
    private byte zbB = 2;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private int zbg = 10;
    private int zbh = 1;
    private float zbj = 0.3f;
    private E5 zbk = V5.f7786V;
    private int zbu = 1;

    static {
        C1099k0 c1099k0 = new C1099k0();
        zbd = c1099k0;
        AbstractC1208y5.d(C1099k0.class, c1099k0);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbB);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006\u001a\u0007ဇ\u0005\bဇ\u0006\tဇ\u0007\nဋ\b\u000bဉ\t\fဉ\n\rဉ\f\u000fင\u000e\u0010ဉ\r\u0011ဉ\u000f\u0012ဇ\u0010\u0013ဇ\u0011\u0014င\u0012\u0015ဉ\u000b\u0016᠌\u0013\u0017ဇ\u0014", new Object[]{"zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", "zbm", "zbn", "zbo", "zbp", "zbq", "zbs", "zbu", "zbt", "zbv", "zbw", "zbx", "zby", "zbr", "zbz", C1026b.f7822q, "zbA"});
        }
        if (i6 == 3) {
            return new C1099k0();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbB = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
