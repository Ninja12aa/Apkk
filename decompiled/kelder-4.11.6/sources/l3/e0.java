package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.T0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class e0 extends AbstractC1208y5 {
    private static final e0 zbb;
    private int zbd;
    private T0 zbe;
    private int zbg;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private int zbh = 93;

    static {
        e0 e0Var = new e0();
        zbb = e0Var;
        AbstractC1208y5.d(e0.class, e0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        }
        if (i6 == 3) {
            return new e0();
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
