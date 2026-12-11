package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.B2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1038c3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.V5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;

/* loaded from: classes.dex */
public final class G extends AbstractC1208y5 {
    private static final G zbb;
    private int zbd;
    private B2 zbe;
    private E5 zbf;
    private E5 zbg;

    static {
        G g2 = new G();
        zbb = g2;
        AbstractC1208y5.d(G.class, g2);
    }

    public G() {
        V5 v52 = V5.f7786V;
        this.zbf = v52;
        this.zbg = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003\u001b", new Object[]{"zbd", "zbe", "zbf", C1038c3.class, "zbg", W1.class});
        }
        if (i6 == 3) {
            return new G();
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
