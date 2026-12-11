package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_text_bundled_common.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1066g extends AbstractC1208y5 {
    private static final C1066g zbb;
    private Object zbe;
    private int zbd = 0;
    private byte zbf = 2;

    static {
        C1066g c1066g = new C1066g();
        zbb = c1066g;
        AbstractC1208y5.d(C1066g.class, c1066g);
    }

    public static C1066g s() {
        return zbb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbf);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0003\u0001м\u0000\u0002м\u0000\u0003м\u0000", new Object[]{"zbe", "zbd", C1058f.class, C1119m4.class, C1103k4.class});
        }
        if (i6 == 3) {
            return new C1066g();
        }
        if (i6 == 4) {
            return new C1042d(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbf = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final boolean o() {
        return this.zbd == 1;
    }

    public final C1103k4 p() {
        return this.zbd == 3 ? (C1103k4) this.zbe : C1103k4.o();
    }

    public final C1119m4 q() {
        return this.zbd == 2 ? (C1119m4) this.zbe : C1119m4.t();
    }

    public final C1058f r() {
        return this.zbd == 1 ? (C1058f) this.zbe : C1058f.p();
    }

    public final boolean t() {
        return this.zbd == 3;
    }
}
