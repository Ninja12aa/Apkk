package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1120m5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.V5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class U extends AbstractC1208y5 {
    private static final U zbb;
    private int zbd;
    private int zbe;
    private String zbf = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    private E5 zbg = V5.f7786V;

    static {
        U u3 = new U();
        zbb = u3;
        AbstractC1208y5.d(U.class, u3);
    }

    public static U p(byte[] bArr, C1120m5 c1120m5) {
        return (U) AbstractC1208y5.m(zbb, bArr, c1120m5);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b", new Object[]{"zbd", "zbe", "zbf", "zbg", C1536c.class});
        }
        if (i6 == 3) {
            return new U();
        }
        if (i6 == 4) {
            return new F(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }

    public final int o() {
        return this.zbe;
    }

    public final String q() {
        return this.zbf;
    }

    public final E5 r() {
        return this.zbg;
    }
}
