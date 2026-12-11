package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1099k0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.H2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.I6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.J1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.X1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.Y2;

/* renamed from: l3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1539f extends AbstractC1208y5 {
    private static final C1539f zbb;
    private int zbd;
    private Object zbf;
    private boolean zbg;
    private Y2 zbh;
    private boolean zbi;
    private H2 zbj;
    private float zbk;
    private boolean zbl;
    private boolean zbm;
    private boolean zbo;
    private float zbp;
    private int zbq;
    private J1 zbr;
    private int zbe = 0;
    private byte zbs = 2;
    private int zbn = -1;

    static {
        C1539f c1539f = new C1539f();
        zbb = c1539f;
        AbstractC1208y5.d(C1539f.class, c1539f);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbs);
        }
        if (i6 == 2) {
            return new W5(zbb, "\u0004\u000e\u0001\u0001\u0001\u000e\u000e\u0000\u0000\u0001\u0001м\u0000\u0002ဉ\u0001\u0003ဉ\u0003\u0004ဇ\u0006\u0005င\u0007\u0006ဇ\b\u0007ဇ\u0000\bခ\t\tင\n\nဇ\u0002\u000bဉ\u000b\fခ\u0004\rဇ\u0005\u000e<\u0000", new Object[]{"zbf", "zbe", "zbd", C1099k0.class, "zbh", "zbj", "zbm", "zbn", "zbo", "zbg", "zbp", "zbq", "zbi", "zbr", "zbk", "zbl", X1.class});
        }
        if (i6 == 3) {
            return new C1539f();
        }
        if (i6 == 4) {
            return new I6(zbb);
        }
        if (i6 == 5) {
            return zbb;
        }
        this.zbs = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
