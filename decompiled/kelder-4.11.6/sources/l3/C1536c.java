package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.I6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.V5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: l3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1536c extends AbstractC1208y5 {
    private static final C1536c zbb;
    private int zbd;
    private E5 zbe = V5.f7786V;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1536c c1536c = new C1536c();
        zbb = c1536c;
        AbstractC1208y5.d(C1536c.class, c1536c);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000", new Object[]{"zbd", "zbe", C1538e.class, "zbf"});
        }
        if (i6 == 3) {
            return new C1536c();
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
