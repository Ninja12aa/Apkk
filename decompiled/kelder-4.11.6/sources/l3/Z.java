package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;

/* loaded from: classes.dex */
public final class Z extends AbstractC1208y5 {
    private static final Z zbb;
    private int zbd;
    private int zbe = 1;
    private boolean zbf;

    static {
        Z z2 = new Z();
        zbb = z2;
        AbstractC1208y5.d(Z.class, z2);
    }

    public static Y o() {
        return (Y) zbb.k();
    }

    public static /* synthetic */ void p(Z z2) {
        z2.zbe = 1;
        z2.zbd = 1 | z2.zbd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001", new Object[]{"zbd", "zbe", C1534a.j, "zbf"});
        }
        if (i6 == 3) {
            return new Z();
        }
        if (i6 == 4) {
            return new Y(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
