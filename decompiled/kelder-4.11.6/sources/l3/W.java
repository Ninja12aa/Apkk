package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.V5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class W extends AbstractC1208y5 {
    private static final W zbb;
    private int zbd;
    private String zbe = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private E5 zbf = V5.f7786V;
    private boolean zbg;

    static {
        W w3 = new W();
        zbb = w3;
        AbstractC1208y5.d(W.class, w3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001a\u0003ဇ\u0001", new Object[]{"zbd", "zbe", "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new W();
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
