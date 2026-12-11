package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.I6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.V5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;

/* renamed from: l3.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1555w extends AbstractC1208y5 {
    private static final C1555w zbb;
    private E5 zbd = V5.f7786V;

    static {
        C1555w c1555w = new C1555w();
        zbb = c1555w;
        AbstractC1208y5.d(C1555w.class, c1555w);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zbd", C1554v.class});
        }
        if (i6 == 3) {
            return new C1555w();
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
