package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class M4 extends AbstractC1208y5 {
    private static final M4 zbb;
    private int zbd;
    private int zbe;
    private C1186v4 zbg;
    private C1186v4 zbh;
    private float zbj;
    private C1186v4 zbl;
    private C1186v4 zbm;
    private E4 zbn;
    private O4 zbp;
    private byte zbq = 2;
    private C5 zbf = C1215z5.f7965V;
    private String zbi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private E5 zbk = V5.f7786V;
    private boolean zbo = true;

    static {
        M4 m42 = new M4();
        zbb = m42;
        AbstractC1208y5.d(M4.class, m42);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbq);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0002\b\u0001ᔄ\u0000\u0002ᔉ\u0001\u0003ᐉ\u0002\u0004ဈ\u0003\u0005ခ\u0004\u0006ᐉ\u0005\u0007ᐉ\u0006\bᐉ\u0007\tဇ\b\nᐉ\t\u000bЛ\f\u0016", new Object[]{"zbd", "zbe", "zbg", "zbh", "zbi", "zbj", "zbl", "zbm", "zbn", "zbo", "zbp", "zbk", C1207y4.class, "zbf"});
        }
        if (i6 == 3) {
            return new M4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbq = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
