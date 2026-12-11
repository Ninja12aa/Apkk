package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1106l extends AbstractC1208y5 {
    private static final C1106l zbb;
    private int zbd;
    private byte zbg = 2;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private float zbf = 1.0f;

    static {
        C1106l c1106l = new C1106l();
        zbb = c1106l;
        AbstractC1208y5.d(C1106l.class, c1106l);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbg);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔈ\u0000\u0002ခ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new C1106l();
        }
        if (i6 == 4) {
            return new C1042d(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbg = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final float o() {
        return this.zbf;
    }

    public final String p() {
        return this.zbe;
    }
}
