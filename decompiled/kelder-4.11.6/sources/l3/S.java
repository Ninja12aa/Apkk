package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1061f2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1099k0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.Z2;

/* loaded from: classes.dex */
public final class S extends AbstractC1208y5 {
    private static final S zbb;
    private int zbd;
    private int zbe;
    private C1099k0 zbf;
    private Z2 zbg;
    private C1061f2 zbh;
    private f0 zbi;
    private byte zbj = 2;

    static {
        S s6 = new S();
        zbb = s6;
        AbstractC1208y5.d(S.class, s6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbj);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0001\u0001ဉ\u0002\u0002ဉ\u0003\u0003᠌\u0000\u0004ဉ\u0004\u0005ᐉ\u0001", new Object[]{"zbd", "zbg", "zbh", "zbe", C1534a.f10704i, "zbi", "zbf"});
        }
        if (i6 == 3) {
            return new S();
        }
        if (i6 == 4) {
            return new F(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbj = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
