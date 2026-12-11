package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1154r0 extends AbstractC1208y5 {
    private static final C1154r0 zbb;
    private int zbd;
    private long zbe;
    private int zbh;
    private int zbi;
    private E5 zbj;
    private String zbk;
    private C1131o0 zbl;
    private AbstractC1096j5 zbm;
    private C1182v0 zbn;
    private String zbo;
    private E5 zbp;
    private E5 zbq;
    private AbstractC1096j5 zbr;
    private String zbs;
    private byte zbt = 2;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1154r0 c1154r0 = new C1154r0();
        zbb = c1154r0;
        AbstractC1208y5.d(C1154r0.class, c1154r0);
    }

    public C1154r0() {
        V5 v52 = V5.f7786V;
        this.zbj = v52;
        this.zbk = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        C1088i5 c1088i5 = AbstractC1096j5.f7893T;
        this.zbm = c1088i5;
        this.zbo = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbp = v52;
        this.zbq = v52;
        this.zbr = c1088i5;
        this.zbs = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbt);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u000f\u0000\u0001\u0001\u001c\u000f\u0000\u0003\u0004\u0001ᔂ\u0000\u0002б\u0010ဈ\u0001\u0011ဈ\u0002\u0012င\u0003\u0013င\u0004\u0014\u001a\u0015ဈ\u0005\u0016ည\u0007\u0017ᐉ\b\u0018ᐉ\u0006\u0019ည\n\u001aဈ\t\u001bဈ\u000b\u001c\u001b", new Object[]{"zbd", "zbe", "zbp", C1147q0.class, "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbm", "zbn", "zbl", "zbr", "zbo", "zbs", "zbq", C1139p0.class});
        }
        if (i6 == 3) {
            return new C1154r0();
        }
        if (i6 == 4) {
            return new O(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbt = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
