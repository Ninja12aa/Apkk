package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.I6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;

/* loaded from: classes.dex */
public final class E extends AbstractC1208y5 {
    private static final E zbb;
    private int zbd;
    private int zbe = 1;
    private int zbf = 5;

    static {
        E e6 = new E();
        zbb = e6;
        AbstractC1208y5.d(E.class, e6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"zbd", "zbe", C1534a.f10701f, "zbf"});
        }
        if (i6 == 3) {
            return new E();
        }
        if (i6 == 4) {
            return new I6(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
