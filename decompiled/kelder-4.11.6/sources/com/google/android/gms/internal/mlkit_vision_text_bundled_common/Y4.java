package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* loaded from: classes.dex */
public final class Y4 extends AbstractC1208y5 {
    private static final Y4 zbb;
    private E5 zbd;
    private E5 zbe;

    static {
        Y4 y42 = new Y4();
        zbb = y42;
        AbstractC1208y5.d(Y4.class, y42);
    }

    public Y4() {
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
            return new W5(zbb, "\u0001\u0002\u0000\u0000\u0001\u000f\u0002\u0000\u0002\u0000\u0001\u001b\u000f\u001a", new Object[]{"zbd", W4.class, "zbe"});
        }
        if (i6 == 3) {
            return new Y4();
        }
        if (i6 == 4) {
            return new U4(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
