package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.V5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.Y2;

/* renamed from: l3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1535b extends AbstractC1208y5 {
    private static final C1535b zbb;
    private int zbd;
    private E5 zbe;
    private int zbf;
    private E5 zbg;

    static {
        C1535b c1535b = new C1535b();
        zbb = c1535b;
        AbstractC1208y5.d(C1535b.class, c1535b);
    }

    public C1535b() {
        V5 v52 = V5.f7786V;
        this.zbe = v52;
        this.zbg = v52;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u001b\u0002င\u0000\u0003\u001a", new Object[]{"zbd", "zbe", Y2.class, "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new C1535b();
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
