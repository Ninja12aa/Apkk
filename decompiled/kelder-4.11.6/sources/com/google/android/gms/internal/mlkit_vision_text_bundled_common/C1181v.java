package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1181v extends AbstractC1208y5 {
    private static final C1181v zbb;
    private E5 zbd;
    private E5 zbe;

    static {
        C1181v c1181v = new C1181v();
        zbb = c1181v;
        AbstractC1208y5.d(C1181v.class, c1181v);
    }

    public C1181v() {
        V5 v52 = V5.f7786V;
        this.zbd = v52;
        this.zbe = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zbd", C1174u.class, "zbe", K.class});
        }
        if (i6 == 3) {
            return new C1181v();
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
