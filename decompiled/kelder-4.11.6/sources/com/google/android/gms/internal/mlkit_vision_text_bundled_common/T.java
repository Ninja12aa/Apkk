package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class T extends AbstractC1187v5 {
    private static final T zbd;
    private byte zbf = 2;
    private E5 zbe = V5.f7786V;

    static {
        T t3 = new T();
        zbd = t3;
        AbstractC1208y5.d(T.class, t3);
    }

    public static T o() {
        return zbd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbf);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001\u0001\u0000\u0000\u0003\u0003\u0001\u0000\u0001\u0000\u0003\u001b", new Object[]{"zbe", S.class});
        }
        if (i6 == 3) {
            return new T();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbf = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
