package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class R4 extends AbstractC1208y5 {
    private static final R4 zbb;
    private int zbd;
    private int zbf;
    private int zbg;
    private E5 zbi;
    private S4 zbj;
    private E5 zbk;
    private I4 zbl;
    private H4 zbm;
    private E5 zbn;
    private byte zbo = 2;
    private AbstractC1096j5 zbe = AbstractC1096j5.f7893T;
    private String zbh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        R4 r42 = new R4();
        zbb = r42;
        AbstractC1208y5.d(R4.class, r42);
    }

    public R4() {
        V5 v52 = V5.f7786V;
        this.zbi = v52;
        this.zbk = v52;
        this.zbn = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbo);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0003\u0004\u0001ᔊ\u0000\u0002ဈ\u0003\u0003Л\u0004ဉ\u0004\u0005Л\u0006ဉ\u0005\u0007ဉ\u0006\bЛ\tင\u0001\nင\u0002", new Object[]{"zbd", "zbe", "zbh", "zbi", G4.class, "zbj", "zbk", Q4.class, "zbl", "zbm", "zbn", P4.class, "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new R4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbo = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
