package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1114m extends AbstractC1208y5 {
    private static final C1114m zbb;
    private byte zbe = 2;
    private E5 zbd = V5.f7786V;

    static {
        C1114m c1114m = new C1114m();
        zbb = c1114m;
        AbstractC1208y5.d(C1114m.class, c1114m);
    }

    public static C1114m o() {
        return zbb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbe);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"zbd", C1106l.class});
        }
        if (i6 == 3) {
            return new C1114m();
        }
        if (i6 == 4) {
            return new C1042d(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbe = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final E5 p() {
        return this.zbd;
    }
}
