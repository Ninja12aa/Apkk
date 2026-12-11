package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1090j extends AbstractC1208y5 {
    private static final C1090j zbb;
    private int zbd;
    private int zbe;
    private double zbf;
    private double zbg;
    private int zbh;
    private boolean zbi;
    private boolean zbj;
    private boolean zbk;
    private boolean zbl;
    private boolean zbm;
    private boolean zbn;
    private boolean zbo;
    private int zbp;
    private C1082i zbq;
    private float zbr;
    private C1082i zbs;
    private float zbt;
    private String zbu = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1090j c1090j = new C1090j();
        zbb = c1090j;
        AbstractC1208y5.d(C1090j.class, c1090j);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0011\u0000\u0001\u0001\u0011\u0011\u0000\u0000\u0000\u0001င\u0000\u0002က\u0001\u0003က\u0002\u0004᠌\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\tဇ\b\nဇ\t\u000bဇ\n\fင\u000b\rဉ\f\u000eခ\r\u000fဉ\u000e\u0010ခ\u000f\u0011ဈ\u0010", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", C1026b.f7810d, "zbi", "zbj", "zbk", "zbl", "zbm", "zbn", "zbo", "zbp", "zbq", "zbr", "zbs", "zbt", "zbu"});
        }
        if (i6 == 3) {
            return new C1090j();
        }
        if (i6 == 4) {
            return new C1042d(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
