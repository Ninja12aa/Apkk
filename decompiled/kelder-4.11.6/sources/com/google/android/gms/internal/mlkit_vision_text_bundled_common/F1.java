package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class F1 extends AbstractC1208y5 {
    private static final F1 zbb;
    private int zbA;
    private boolean zbB;
    private E1 zbC;
    private int zbd;
    private boolean zbg;
    private C1135o4 zbh;
    private boolean zbi;
    private int zbj;
    private int zbk;
    private boolean zbl;
    private boolean zbm;
    private float zbn;
    private float zbo;
    private boolean zbp;
    private boolean zbq;
    private boolean zbt;
    private int zbu;
    private boolean zbv;
    private boolean zbx;
    private C1179u4 zby;
    private boolean zbz;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private boolean zbr = true;
    private boolean zbs = true;
    private float zbw = 0.75f;

    static {
        F1 f12 = new F1();
        zbb = f12;
        AbstractC1208y5.d(F1.class, f12);
    }

    public static D1 o() {
        return (D1) zbb.k();
    }

    public static /* synthetic */ void p(F1 f12, String str) {
        f12.zbd |= 1;
        f12.zbe = str;
    }

    public static /* synthetic */ void q(F1 f12, String str) {
        f12.zbd |= 2;
        f12.zbf = str;
    }

    public static /* synthetic */ void r(F1 f12) {
        f12.zbd |= 4;
        f12.zbg = true;
    }

    public static /* synthetic */ void s(F1 f12, C1135o4 c1135o4) {
        f12.zbh = c1135o4;
        f12.zbd |= 8;
    }

    public static /* synthetic */ void t(F1 f12) {
        f12.zbd |= 16;
        f12.zbi = true;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0019\u0000\u0001\u0001\u001b\u0019\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ခ\t\u0004ဇ\u0007\u0005ခ\n\u0006ဇ\b\bင\u0016\tင\u0006\nဇ\u000b\u000bဇ\f\fဇ\r\rဇ\u000e\u000eဇ\u000f\u000fင\u0010\u0010ဇ\u0011\u0011ခ\u0012\u0012ဇ\u0013\u0013ဉ\u0014\u0014ဇ\u0002\u0015ဉ\u0018\u0016ဇ\u0017\u0017ဉ\u0003\u0018ဇ\u0004\u0019ဇ\u0015\u001bင\u0005", new Object[]{"zbd", "zbe", "zbf", "zbn", "zbl", "zbo", "zbm", "zbA", "zbk", "zbp", "zbq", "zbr", "zbs", "zbt", "zbu", "zbv", "zbw", "zbx", "zby", "zbg", "zbC", "zbB", "zbh", "zbi", "zbz", "zbj"});
        }
        if (i6 == 3) {
            return new F1();
        }
        if (i6 == 4) {
            return new D1(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
