package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class B extends AbstractC1208y5 {
    private static final B zbb;
    private int zbd;
    private int zbe;
    private int zbf = 2;
    private String zbg = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        B b2 = new B();
        zbb = b2;
        AbstractC1208y5.d(B.class, b2);
    }

    public static C1533A o() {
        return (C1533A) zbb.k();
    }

    public static /* synthetic */ void p(B b2, int i5) {
        b2.zbe = i5 - 1;
        b2.zbd |= 1;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return (byte) 1;
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဈ\u0002", new Object[]{"zbd", "zbe", C1534a.f10700e, "zbf", "zbg"});
        }
        if (i6 == 3) {
            return new B();
        }
        if (i6 == 4) {
            return new C1533A(zbb);
        }
        if (i6 != 5) {
            return null;
        }
        return zbb;
    }
}
