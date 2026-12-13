package V0;

import C0.u0;
import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Objects;
import v0.C1353P;
import v0.C1355S;
import v0.C1372o;
import x4.AbstractC1441B;
import x4.h0;
import x4.i0;
import x4.p0;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class f extends n implements Comparable {

    /* renamed from: A, reason: collision with root package name */
    public final boolean f6931A;

    /* renamed from: B, reason: collision with root package name */
    public final int f6932B;

    /* renamed from: C, reason: collision with root package name */
    public final int f6933C;

    /* renamed from: D, reason: collision with root package name */
    public final boolean f6934D;

    /* renamed from: E, reason: collision with root package name */
    public final int f6935E;

    /* renamed from: F, reason: collision with root package name */
    public final int f6936F;

    /* renamed from: G, reason: collision with root package name */
    public final int f6937G;

    /* renamed from: H, reason: collision with root package name */
    public final int f6938H;

    /* renamed from: I, reason: collision with root package name */
    public final boolean f6939I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f6940J;

    /* renamed from: K, reason: collision with root package name */
    public final boolean f6941K;

    /* renamed from: e, reason: collision with root package name */
    public final int f6942e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6943f;

    /* renamed from: t, reason: collision with root package name */
    public final String f6944t;

    /* renamed from: u, reason: collision with root package name */
    public final j f6945u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f6946v;

    /* renamed from: w, reason: collision with root package name */
    public final int f6947w;

    /* renamed from: x, reason: collision with root package name */
    public final int f6948x;

    /* renamed from: y, reason: collision with root package name */
    public final int f6949y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f6950z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e3 A[LOOP:1: B:36:0x00e0->B:38:0x00e3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00fe A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public f(int i9, C1353P c1353p, int i10, j jVar, int i11, boolean z8, e eVar, int i12) {
        super(i9, c1353p, i10);
        int i13;
        int i14;
        boolean z9;
        String[] split;
        int i15;
        int i16;
        int i17;
        int i18;
        i0 i0Var;
        j jVar2;
        boolean z10;
        int i19;
        boolean z11;
        int i20 = 2;
        this.f6945u = jVar;
        int i21 = jVar.f6970w ? 24 : 16;
        this.f6950z = false;
        this.f6944t = p.g(this.f6987d.f16962d);
        this.f6946v = u0.p(i11, false);
        int i22 = 0;
        while (true) {
            i0 i0Var2 = jVar.f16842k;
            int i23 = i0Var2.f17554d;
            i13 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            if (i22 >= i23) {
                i14 = 0;
                i22 = Integer.MAX_VALUE;
                break;
            } else {
                i14 = p.d(this.f6987d, (String) i0Var2.get(i22), false);
                if (i14 > 0) {
                    break;
                } else {
                    i22++;
                }
            }
        }
        this.f6948x = i22;
        this.f6947w = i14;
        int i24 = this.f6987d.f16964f;
        this.f6949y = (i24 == 0 || i24 != 0) ? Integer.bitCount(0) : Integer.MAX_VALUE;
        C1372o c1372o = this.f6987d;
        int i25 = c1372o.f16964f;
        this.f6931A = i25 == 0 || (i25 & 1) != 0;
        this.f6934D = (c1372o.f16963e & 1) != 0;
        String str = c1372o.f16970n;
        if (str != null) {
            switch (str.hashCode()) {
                case -2123537834:
                    if (str.equals("audio/eac3-joc")) {
                        z11 = false;
                        break;
                    }
                    z11 = -1;
                    break;
                case 187078297:
                    if (str.equals("audio/ac4")) {
                        z11 = true;
                        break;
                    }
                    z11 = -1;
                    break;
                case 1504698186:
                    if (str.equals("audio/iamf")) {
                        z11 = 2;
                        break;
                    }
                    z11 = -1;
                    break;
                default:
                    z11 = -1;
                    break;
            }
            switch (z11) {
                case false:
                case true:
                case true:
                    z9 = true;
                    break;
            }
            this.f6941K = z9;
            int i26 = c1372o.f16949F;
            this.f6935E = i26;
            this.f6936F = c1372o.f16950G;
            int i27 = c1372o.f16968j;
            this.f6937G = i27;
            this.f6943f = (i27 != -1 || i27 <= jVar.m) && (i26 == -1 || i26 <= jVar.l) && eVar.apply(c1372o);
            split = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
            for (i15 = 0; i15 < split.length; i15++) {
                split[i15] = AbstractC1527v.N(split[i15]);
            }
            i16 = 0;
            while (true) {
                if (i16 >= split.length) {
                    i17 = p.d(this.f6987d, split[i16], false);
                    if (i17 <= 0) {
                        i16++;
                    }
                } else {
                    i17 = 0;
                    i16 = Integer.MAX_VALUE;
                }
            }
            this.f6932B = i16;
            this.f6933C = i17;
            i18 = 0;
            while (true) {
                i0Var = jVar.f16843n;
                if (i18 < i0Var.f17554d) {
                    String str2 = this.f6987d.f16970n;
                    if (str2 == null || !str2.equals(i0Var.get(i18))) {
                        i18++;
                    } else {
                        i13 = i18;
                    }
                }
            }
            this.f6938H = i13;
            this.f6939I = (i11 & 384) != 128;
            this.f6940J = (i11 & 64) != 64;
            jVar2 = this.f6945u;
            if (u0.p(i11, jVar2.f6972y) && ((z10 = this.f6943f) || jVar2.f6969v)) {
                C1355S c1355s = jVar2.f16844o;
                i19 = c1355s.f16812a;
                C1372o c1372o2 = this.f6987d;
                if (i19 == 2 || p.h(jVar2, i11, c1372o2)) {
                    if (u0.p(i11, false) || !z10 || c1372o2.f16968j == -1 || ((!jVar2.f6973z && z8) || c1355s.f16812a == 2 || (i21 & i11) == 0)) {
                        i20 = 1;
                    }
                    this.f6942e = i20;
                }
            }
            i20 = 0;
            this.f6942e = i20;
        }
        z9 = false;
        this.f6941K = z9;
        int i262 = c1372o.f16949F;
        this.f6935E = i262;
        this.f6936F = c1372o.f16950G;
        int i272 = c1372o.f16968j;
        this.f6937G = i272;
        this.f6943f = (i272 != -1 || i272 <= jVar.m) && (i262 == -1 || i262 <= jVar.l) && eVar.apply(c1372o);
        split = Resources.getSystem().getConfiguration().getLocales().toLanguageTags().split(",", -1);
        while (i15 < split.length) {
        }
        i16 = 0;
        while (true) {
            if (i16 >= split.length) {
            }
            i16++;
        }
        this.f6932B = i16;
        this.f6933C = i17;
        i18 = 0;
        while (true) {
            i0Var = jVar.f16843n;
            if (i18 < i0Var.f17554d) {
            }
            i18++;
        }
        this.f6938H = i13;
        this.f6939I = (i11 & 384) != 128;
        this.f6940J = (i11 & 64) != 64;
        jVar2 = this.f6945u;
        if (u0.p(i11, jVar2.f6972y)) {
            C1355S c1355s2 = jVar2.f16844o;
            i19 = c1355s2.f16812a;
            C1372o c1372o22 = this.f6987d;
            if (i19 == 2) {
            }
            if (u0.p(i11, false)) {
            }
            i20 = 1;
            this.f6942e = i20;
        }
        i20 = 0;
        this.f6942e = i20;
    }

    @Override // V0.n
    public final int a() {
        return this.f6942e;
    }

    @Override // V0.n
    public final boolean b(n nVar) {
        int i9;
        String str;
        f fVar = (f) nVar;
        this.f6945u.getClass();
        C1372o c1372o = this.f6987d;
        int i10 = c1372o.f16949F;
        if (i10 == -1) {
            return false;
        }
        C1372o c1372o2 = fVar.f6987d;
        if (i10 != c1372o2.f16949F) {
            return false;
        }
        if ((this.f6950z || ((str = c1372o.f16970n) != null && TextUtils.equals(str, c1372o2.f16970n))) && (i9 = c1372o.f16950G) != -1 && i9 == c1372o2.f16950G) {
            return this.f6939I == fVar.f6939I && this.f6940J == fVar.f6940J;
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(f fVar) {
        boolean z8 = this.f6946v;
        boolean z9 = this.f6943f;
        h0 a2 = (z9 && z8) ? p.f7006k : p.f7006k.a();
        AbstractC1441B c3 = AbstractC1441B.f17481a.c(z8, fVar.f6946v);
        Integer valueOf = Integer.valueOf(this.f6948x);
        Integer valueOf2 = Integer.valueOf(fVar.f6948x);
        p0 p0Var = p0.f17589a;
        AbstractC1441B b9 = c3.b(valueOf, valueOf2, p0Var).a(this.f6947w, fVar.f6947w).a(this.f6949y, fVar.f6949y).c(this.f6934D, fVar.f6934D).c(this.f6931A, fVar.f6931A).b(Integer.valueOf(this.f6932B), Integer.valueOf(fVar.f6932B), p0Var).a(this.f6933C, fVar.f6933C).c(z9, fVar.f6943f).b(Integer.valueOf(this.f6938H), Integer.valueOf(fVar.f6938H), p0Var);
        this.f6945u.getClass();
        AbstractC1441B b10 = b9.c(this.f6939I, fVar.f6939I).c(this.f6940J, fVar.f6940J).c(this.f6941K, fVar.f6941K).b(Integer.valueOf(this.f6935E), Integer.valueOf(fVar.f6935E), a2).b(Integer.valueOf(this.f6936F), Integer.valueOf(fVar.f6936F), a2);
        if (Objects.equals(this.f6944t, fVar.f6944t)) {
            b10 = b10.b(Integer.valueOf(this.f6937G), Integer.valueOf(fVar.f6937G), a2);
        }
        return b10.e();
    }
}
