package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class L extends AbstractC1187v5 {
    private static final L zbd;
    private int zbe;
    private Object zbg;
    private Object zbi;
    private AbstractC1096j5 zbl;
    private C1129n6 zbm;
    private int zbn;
    private int zbo;
    private boolean zbp;
    private int zbq;
    private AbstractC1096j5 zbr;
    private int zbf = 0;
    private int zbh = 0;
    private byte zbs = 2;
    private String zbj = "FaceAttributesClientBrainEmbedder";
    private String zbk = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        L l6 = new L();
        zbd = l6;
        AbstractC1208y5.d(L.class, l6);
    }

    public L() {
        C1088i5 c1088i5 = AbstractC1096j5.f7893T;
        this.zbl = c1088i5;
        this.zbp = true;
        this.zbq = 1;
        this.zbr = c1088i5;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbs);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0004\r\u0002\u0001\u0002\u0010\r\u0000\u0000\u0001\u0002<\u0000\u0003;\u0000\u0004ဇ\u0006\u0005᠌\u0007\u0007м\u0001\b;\u0001\tဈ\u0000\nဈ\u0001\fင\u0004\rဉ\u0003\u000eည\b\u000fည\u0002\u0010င\u0005", new Object[]{"zbg", "zbf", "zbi", "zbh", "zbe", C1167t.class, "zbp", "zbq", C1026b.f7818m, T.class, "zbj", "zbk", "zbn", "zbm", "zbr", "zbl", "zbo"});
        }
        if (i6 == 3) {
            return new L();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbs = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
