package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.z3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1213z3 extends AbstractC1208y5 {
    private static final C1213z3 zbb;
    private int zbd;
    private C3 zbg;
    private byte zbh = 2;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1213z3 c1213z3 = new C1213z3();
        zbb = c1213z3;
        AbstractC1208y5.d(C1213z3.class, c1213z3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbh);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001Ȉ\u0002Ȉ\u0003ᐉ\u0000", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new C1213z3();
        }
        if (i6 == 4) {
            return new C1022a3(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbh = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
