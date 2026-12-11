package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.F1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.H1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;

/* loaded from: classes.dex */
public final class O extends AbstractC1208y5 {
    private static final O zbb;
    private int zbd;
    private F1 zbe;
    private H1 zbf;
    private N zbg;
    private boolean zbh;
    private byte zbi = 2;

    static {
        O o6 = new O();
        zbb = o6;
        AbstractC1208y5.d(O.class, o6);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbi);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ဉ\u0000\u0002ဇ\u0003\u0003ᐉ\u0002\u0004ဉ\u0001", new Object[]{"zbd", "zbe", "zbh", "zbg", "zbf"});
        }
        if (i6 == 3) {
            return new O();
        }
        if (i6 == 4) {
            return new F(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbi = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
