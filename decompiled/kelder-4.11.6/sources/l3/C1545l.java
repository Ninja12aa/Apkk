package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.I6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.V5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;

/* renamed from: l3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1545l extends AbstractC1208y5 {
    private static final C1545l zbb;
    private int zbd;
    private E5 zbe = V5.f7786V;
    private long zbf;

    static {
        C1545l c1545l = new C1545l();
        zbb = c1545l;
        AbstractC1208y5.d(C1545l.class, c1545l);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002ဂ\u0000", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new C1545l();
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
