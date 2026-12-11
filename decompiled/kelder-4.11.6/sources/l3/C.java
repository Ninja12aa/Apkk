package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.A2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1187v5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1018a;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1026b;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1038c3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1062f3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1080h5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1093j2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1120m5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1154r0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1200x4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1211z1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.F6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.L0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.P3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.P6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.Q2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.R4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.S1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.U0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.U2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.V5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class C extends AbstractC1187v5 {
    private static final C zbd;
    private F6 zbA;
    private C1062f3 zbC;
    private U2 zbD;
    private b0 zbE;
    private P6 zbF;
    private com.google.android.gms.internal.mlkit_vision_text_bundled_common.r zbG;
    private C1080h5 zbH;
    private P3 zbJ;
    private C1200x4 zbK;
    private L0 zbL;
    private L0 zbM;
    private L0 zbN;
    private int zbe;
    private int zbf;
    private long zbg;
    private A2 zbh;
    private C1062f3 zbi;
    private U2 zbj;
    private Q2 zbk;
    private int zbl;
    private com.google.android.gms.internal.mlkit_vision_text_bundled_common.D zbm;
    private R4 zbn;
    private com.google.android.gms.internal.mlkit_vision_text_bundled_common.J zbo;
    private C1038c3 zbp;
    private C1093j2 zbq;
    private W1 zbr;
    private S1 zbs;
    private U0 zbt;
    private L zbu;
    private boolean zbv;
    private C1211z1 zbw;
    private C1154r0 zbx;
    private com.google.android.gms.internal.mlkit_vision_text_bundled_common.Z zby;
    private C1548o zbz;
    private byte zbO = 2;
    private E5 zbB = V5.f7786V;
    private String zbI = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    static {
        C c6 = new C();
        zbd = c6;
        AbstractC1208y5.d(C.class, c6);
    }

    public static C o() {
        return zbd;
    }

    public static C p(byte[] bArr, C1120m5 c1120m5) {
        return (C) AbstractC1208y5.m(zbd, bArr, c1120m5);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbO);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001\"\u0000\u0002\u0001'\"\u0000\u0001\t\u0001ဂ\u0000\u0002ဉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006᠌\u0005\u0007ᐉ\u0006\bᐉ\u0007\tᐉ\b\nဉ\t\u000bᐉ\n\fဉ\u000e\rဉ\u000b\u000eဉ\r\u0010ဇ\u000f\u0011ဉ\u0010\u0012ဉ\f\u0013ᐉ\u0011\u0014ဉ\u0012\u0015ᐉ\u0013\u0016ဉ\u0014\u0018\u001b\u0019ဉ\u0017\u001aဉ\u0018\u001bᐉ\u0015\u001eဉ\u0016\u001fᐉ\u0019!ဉ\u001a\"ဈ\u001b#ဉ\u001c$ဉ\u001d%ဉ\u001e&ဉ\u001f'ဉ ", new Object[]{"zbe", "zbf", "zbg", "zbh", "zbi", "zbj", "zbk", "zbl", C1026b.f7829x, "zbm", "zbn", "zbo", "zbp", "zbq", "zbu", "zbr", "zbt", "zbv", "zbw", "zbs", "zbx", "zby", "zbz", "zbA", "zbB", G.class, "zbE", "zbF", "zbC", "zbD", "zbG", "zbH", "zbI", "zbJ", "zbK", "zbL", "zbM", "zbN"});
        }
        if (i6 == 3) {
            return new C();
        }
        if (i6 == 4) {
            return new C1018a(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbO = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final com.google.android.gms.internal.mlkit_vision_text_bundled_common.r q() {
        com.google.android.gms.internal.mlkit_vision_text_bundled_common.r rVar = this.zbG;
        return rVar == null ? com.google.android.gms.internal.mlkit_vision_text_bundled_common.r.o() : rVar;
    }
}
