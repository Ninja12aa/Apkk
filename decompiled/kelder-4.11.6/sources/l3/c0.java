package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.J1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.P0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.Y2;

/* loaded from: classes.dex */
public final class c0 extends AbstractC1208y5 {
    private static final c0 zbb;
    private int zbd;
    private int zbe = 0;
    private Object zbf;
    private Y2 zbg;

    static {
        c0 c0Var = new c0();
        zbb = c0Var;
        AbstractC1208y5.d(c0.class, c0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zbf", "zbe", "zbd", "zbg", J1.class, P0.class});
        }
        if (i6 == 3) {
            return new c0();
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
