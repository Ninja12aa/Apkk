package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class E4 extends AbstractC1208y5 {
    private static final E4 zbb;
    private int zbd;
    private AbstractC1096j5 zbe;
    private AbstractC1096j5 zbf;
    private AbstractC1096j5 zbg;
    private C1186v4 zbh;
    private String zbi;
    private byte zbj = 2;

    static {
        E4 e42 = new E4();
        zbb = e42;
        AbstractC1208y5.d(E4.class, e42);
    }

    public E4() {
        C1088i5 c1088i5 = AbstractC1096j5.f7893T;
        this.zbe = c1088i5;
        this.zbf = c1088i5;
        this.zbg = c1088i5;
        this.zbi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbj);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0002\u0001ᔊ\u0000\u0002ည\u0001\u0003ည\u0002\u0004ᐉ\u0003\u0005ဈ\u0004", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh", "zbi"});
        }
        if (i6 == 3) {
            return new E4();
        }
        if (i6 == 4) {
            return new C1095j4(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbj = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
