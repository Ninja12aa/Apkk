package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1185v3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.I6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.U3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: l3.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1548o extends AbstractC1208y5 {
    private static final C1548o zbb;
    private int zbd;
    private C1185v3 zbe;
    private U3 zbf;
    private boolean zbg;
    private byte zbi = 2;
    private String zbh = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C1548o c1548o = new C1548o();
        zbb = c1548o;
        AbstractC1208y5.d(C1548o.class, c1548o);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbi);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ဉ\u0000\u0002ᐉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zbd", "zbe", "zbf", "zbg", "zbh"});
        }
        if (i6 == 3) {
            return new C1548o();
        }
        if (i6 == 4) {
            return new I6(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbi = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
