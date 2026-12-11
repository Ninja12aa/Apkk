package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;

/* loaded from: classes.dex */
public final class Q extends AbstractC1208y5 {
    private static final Q zbb;
    private int zbd;
    private P zbe;

    static {
        Q q2 = new Q();
        zbb = q2;
        AbstractC1208y5.d(Q.class, q2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"zbd", "zbe"});
        }
        if (i6 == 3) {
            return new Q();
        }
        if (i6 == 4) {
            return new F(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
