package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.I6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: l3.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1558z extends AbstractC1208y5 {
    private static final C1558z zbb;
    private int zbd;
    private boolean zbe;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1558z c1558z = new C1558z();
        zbb = c1558z;
        AbstractC1208y5.d(C1558z.class, c1558z);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဈ\u0001", new Object[]{"zbd", "zbe", "zbf"});
        }
        if (i6 == 3) {
            return new C1558z();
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
