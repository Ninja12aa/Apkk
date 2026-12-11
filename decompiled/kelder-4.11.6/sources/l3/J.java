package l3;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1040c5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1187v5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.B1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.B3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1043d0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1078h3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1099k0;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1117m2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1133o2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1137o6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1149q2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1163s2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1176u1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1191w2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1206y3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1212z2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.F1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.G1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.L2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.Q1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.Q6;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.S2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.V5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.W5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.Y2;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.Z2;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: classes.dex */
public final class J extends AbstractC1187v5 {
    private static final J zbd;
    private C1550q zbA;
    private C1547n zbB;
    private B zbC;
    private M zbD;
    private E5 zbE;
    private E5 zbF;
    private E5 zbG;
    private E5 zbH;
    private boolean zbI;
    private String zbJ;
    private int zbK;
    private int zbL;
    private int zbM;
    private C1137o6 zbN;
    private boolean zbO;
    private String zbP;
    private String zbQ;
    private boolean zbR;
    private H zbS;
    private boolean zbT;
    private Q6 zbU;
    private Q6 zbV;
    private C1043d0 zbW;
    private F1 zbX;
    private G1 zbY;
    private C1191w2 zbZ;
    private C1133o2 zbaa;
    private C1163s2 zbab;
    private C1117m2 zbac;
    private Q1 zbad;
    private C1149q2 zbae;
    private int zbaf;
    private boolean zbag;
    private int zbah;
    private boolean zbai;
    private String zbaj;
    private int zbak;
    private B3 zbal;
    private String zbam;
    private boolean zban;
    private byte zbao = 2;
    private int zbe;
    private int zbf;
    private E5 zbg;
    private E5 zbh;
    private C1535b zbi;
    private E5 zbj;
    private E5 zbk;
    private C1212z2 zbl;
    private E5 zbm;
    private E5 zbn;
    private C1544k zbo;
    private E5 zbp;
    private E5 zbq;
    private L2 zbr;
    private S zbs;
    private C1549p zbt;
    private d0 zbu;
    private N zbv;
    private O zbw;
    private B1 zbx;
    private boolean zby;
    private C1078h3 zbz;

    static {
        J j = new J();
        zbd = j;
        AbstractC1208y5.d(J.class, j);
    }

    public J() {
        V5 v52 = V5.f7786V;
        this.zbg = v52;
        this.zbh = v52;
        this.zbj = v52;
        this.zbk = v52;
        this.zbm = v52;
        this.zbn = v52;
        this.zbp = v52;
        this.zbq = v52;
        this.zbE = v52;
        this.zbF = v52;
        this.zbG = v52;
        this.zbH = v52;
        this.zbJ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbK = 1;
        this.zbP = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbQ = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbaj = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        this.zbak = 1;
        this.zbam = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
    }

    public static I o() {
        return (I) zbd.k();
    }

    public static /* synthetic */ void p(J j, F1 f12) {
        j.zbX = f12;
        j.zbe |= Integer.MIN_VALUE;
    }

    public static void q(J j, Y2 y22) {
        E5 e52 = j.zbh;
        if (!((AbstractC1040c5) e52).f7848S) {
            int size = e52.size();
            j.zbh = e52.g(size == 0 ? 10 : size + size);
        }
        j.zbh.add(y22);
    }

    public static /* synthetic */ void r(J j, B b2) {
        j.zbC = b2;
        j.zbe |= 16384;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1208y5
    public final Object i(int i5, AbstractC1208y5 abstractC1208y5) {
        int i6 = i5 - 1;
        if (i6 == 0) {
            return Byte.valueOf(this.zbao);
        }
        if (i6 == 2) {
            return new W5(zbd, "\u0001<\u0000\u0002\u0001I<\u0000\f\u000b\u0001\u001b\u0002Л\u0003ဉ\u0001\u0005\u001b\u0006Л\u0007ဇ\u0010\bဉ\u000f\nဉ\u000b\u000bဉ\f\fဉ\r\u000fဉ\u001f\u0010ᐉ\u0002\u0013\u001b\u0014ᐉ\u0003\u0015\u001a\u0016ဉ!\u0017ဉ\u001a\u0018ဉ\u000e\u001aᐉ\u0004\u001b\u001b\u001cဉ\u0005\u001dဉ\u0006\u001eဉ \u001f\u001b ဈ\u0011!\u001a\"ဉ\"$ဇ\u001b%ᐉ\u0007&ᐉ\b'ဉ\u0015)ဉ\u001e*\u001b+ဉ#,ဉ$-᠌\u0014.ဇ\n/ဉ&1ဉ%3᠌'4ဇ\u00165ᐉ\u001c6င\u00127င\u00138ဈ\u00179ဈ\u0018<ဇ(=ဇ\u0019>ဉ\u0000?\u001b@᠌)Aᐉ\tBင,Cဉ-Dဈ+Eဇ*FЛGဈ.Hᐉ\u001dIဇ/", new Object[]{"zbe", "zbf", "zbg", Y2.class, "zbk", C1099k0.class, "zbl", "zbm", S2.class, "zbn", C1539f.class, "zbI", "zbD", "zbz", "zbA", "zbB", "zbX", "zbo", "zbp", Z2.class, "zbr", "zbE", "zbZ", "zbS", "zbC", "zbs", "zbj", c0.class, "zbt", "zbu", "zbY", "zbF", V.class, "zbJ", "zbH", "zbaa", "zbT", "zbv", "zbw", "zbN", "zbW", "zbh", Y2.class, "zbab", "zbac", "zbM", C1534a.f10697b, "zby", "zbae", "zbad", "zbaf", C1534a.f10703h, "zbO", "zbU", "zbK", "zbL", "zbP", "zbQ", "zbag", "zbR", "zbi", "zbq", C1176u1.class, "zbah", C1534a.f10702g, "zbx", "zbak", "zbal", "zbaj", "zbai", "zbG", C1206y3.class, "zbam", "zbV", "zban"});
        }
        if (i6 == 3) {
            return new J();
        }
        if (i6 == 4) {
            return new I(zbd);
        }
        if (i6 == 5) {
            return zbd;
        }
        this.zbao = abstractC1208y5 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
