package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1146q extends AbstractC1187v5 {
    private static final C1146q zbd;
    private int zbD;
    private C1090j zbE;
    private C1034c zbF;
    private int zbG;
    private int zbe;
    private C1066g zbh;
    private C1098k zbi;
    private int zbk;
    private C1111l4 zbl;
    private float zbm;
    private float zbn;
    private float zbo;
    private float zbp;
    private float zbq;
    private C1114m zbs;
    private C1074h zbu;
    private C1130o zbv;
    private C1138p zbw;
    private int zbx;
    private long zby;
    private C1056e5 zbz;
    private byte zbH = 2;
    private int zbf = -1;
    private C5 zbg = C1215z5.f7965V;
    private int zbj = 2;
    private String zbr = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbt = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private String zbA = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private E5 zbB = V5.f7786V;
    private B5 zbC = C1152q5.f7950V;

    static {
        C1146q c1146q = new C1146q();
        zbd = c1146q;
        AbstractC1208y5.d(C1146q.class, c1146q);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbH);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001\u001c\u0000\u0001\u0001 \u001c\u0000\u0003\u0005\u0001င\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဉ\u0005\u0007ခ\t\bဈ\u000b\rᐉ\f\u000eခ\u0006\u000fဈ\r\u0010ᐉ\u000e\u0011ဉ\u000f\u0012ဉ\u0010\u0013င\u0011\u0014ဂ\u0012\u0015ဉ\u0013\u0016ခ\b\u0017ဈ\u0014\u0018\u001a\u0019\u0013\u001aင\u0015\u001bခ\u0007\u001cဉ\u0016\u001d'\u001eᐉ\u0017\u001fခ\n င\u0018", new Object[]{"zbe", "zbf", "zbh", "zbi", "zbj", C1026b.f7812f, "zbk", C1026b.f7811e, "zbl", "zbp", "zbr", "zbs", "zbm", "zbt", "zbu", "zbv", "zbw", "zbx", "zby", "zbz", "zbo", "zbA", "zbB", "zbC", "zbD", "zbn", "zbE", "zbg", "zbF", "zbq", "zbG"});
        }
        if (i6 == 3) {
            return new C1146q();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbH = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String o() {
        return this.zbt;
    }

    public final int p() {
        int a3 = X2.T3.a(this.zbj);
        if (a3 == 0) {
            return 3;
        }
        return a3;
    }

    public final float q() {
        return this.zbp;
    }

    public final int r() {
        return this.zbf;
    }

    public final C1066g s() {
        C1066g c1066g = this.zbh;
        return c1066g == null ? C1066g.s() : c1066g;
    }

    public final C1114m t() {
        C1114m c1114m = this.zbs;
        return c1114m == null ? C1114m.o() : c1114m;
    }
}
