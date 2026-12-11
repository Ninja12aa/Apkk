package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;

/* renamed from: l3.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1552t extends AbstractC1208y5 {
    private static final C1552t zbb;
    private int zbd;
    private Object zbf;
    private J zbg;
    private boolean zbh;
    private a0 zbi;
    private Z zbj;
    private D zbk;
    private int zbl;
    private int zbe = 0;
    private byte zbm = 2;

    static {
        C1552t c1552t = new C1552t();
        zbb = c1552t;
        AbstractC1208y5.d(C1552t.class, c1552t);
    }

    public static C1551s p() {
        return (C1551s) zbb.k();
    }

    public static /* synthetic */ void q(C1552t c1552t, Z z2) {
        c1552t.zbj = z2;
        c1552t.zbd |= 8;
    }

    public static /* synthetic */ void r(C1552t c1552t, J j) {
        c1552t.zbg = j;
        c1552t.zbd |= 1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbm);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\b\u0001\u0001\u0001\b\b\u0000\u0000\u0001\u0001ᐉ\u0000\u0002ဇ\u0001\u0003ဉ\u0003\u0004ဉ\u0002\u0005:\u0000\u0006:\u0000\u0007ဉ\u0004\bင\u0005", new Object[]{"zbf", "zbe", "zbd", "zbg", "zbh", "zbj", "zbi", "zbk", "zbl"});
        }
        if (i6 == 3) {
            return new C1552t();
        }
        if (i6 == 4) {
            return new C1551s(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbm = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int o() {
        return this.zbl;
    }

    public final boolean s() {
        if (this.zbe == 6) {
            return ((Boolean) this.zbf).booleanValue();
        }
        return false;
    }

    public final boolean t() {
        if (this.zbe == 5) {
            return ((Boolean) this.zbf).booleanValue();
        }
        return false;
    }

    public final boolean u() {
        return (this.zbd & 32) != 0;
    }
}
