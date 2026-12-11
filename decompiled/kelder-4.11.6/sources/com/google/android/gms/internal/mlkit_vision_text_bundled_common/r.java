package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class r extends AbstractC1187v5 {
    private static final r zbd;
    private int zbe;
    private int zbf;
    private int zbg;
    private C1098k zbh;
    private int zbj;
    private int zbk;
    private E5 zbl;
    private C1114m zbm;
    private String zbn;
    private E5 zbo;
    private long zbp;
    private byte zbq = 2;
    private String zbi = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        r rVar = new r();
        zbd = rVar;
        AbstractC1208y5.d(r.class, rVar);
    }

    public r() {
        V5 v52 = V5.f7786V;
        this.zbl = v52;
        this.zbn = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbo = v52;
    }

    public static r o() {
        return zbd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbq);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0002\u0003\u0001င\u0000\u0002င\u0001\u0003ᐉ\u0002\u0004ဈ\u0003\u0005င\u0004\u0006င\u0005\u0007Л\bᐉ\u0006\tဈ\u0007\n\u001a\u000bဂ\b", new Object[]{"zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", C1146q.class, "zbm", "zbn", "zbo", "zbp"});
        }
        if (i6 == 3) {
            return new r();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbq = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final E5 p() {
        return this.zbl;
    }
}
