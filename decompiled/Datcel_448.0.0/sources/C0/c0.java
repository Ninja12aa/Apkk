package C0;

import android.util.Pair;
import java.util.ArrayList;
import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1351N;
import v0.C1359b;
import x4.AbstractC1451L;
import x4.C1447H;
import y0.AbstractC1506a;
import y0.C1525t;

/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: c, reason: collision with root package name */
    public final D0.f f824c;

    /* renamed from: d, reason: collision with root package name */
    public final C1525t f825d;

    /* renamed from: e, reason: collision with root package name */
    public final C0030x f826e;

    /* renamed from: f, reason: collision with root package name */
    public long f827f;

    /* renamed from: g, reason: collision with root package name */
    public int f828g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f829h;

    /* renamed from: i, reason: collision with root package name */
    public C0007a0 f830i;

    /* renamed from: j, reason: collision with root package name */
    public C0007a0 f831j;

    /* renamed from: k, reason: collision with root package name */
    public C0007a0 f832k;
    public C0007a0 l;
    public C0007a0 m;

    /* renamed from: n, reason: collision with root package name */
    public int f833n;

    /* renamed from: o, reason: collision with root package name */
    public Object f834o;

    /* renamed from: p, reason: collision with root package name */
    public long f835p;

    /* renamed from: a, reason: collision with root package name */
    public final C1350M f822a = new C1350M();

    /* renamed from: b, reason: collision with root package name */
    public final C1351N f823b = new C1351N();

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f836q = new ArrayList();

    public c0(D0.f fVar, C1525t c1525t, C0030x c0030x, C0027u c0027u) {
        this.f824c = fVar;
        this.f825d = c1525t;
        this.f826e = c0030x;
    }

    public static S0.J o(AbstractC1352O abstractC1352O, Object obj, long j9, long j10, C1351N c1351n, C1350M c1350m) {
        abstractC1352O.g(obj, c1350m);
        abstractC1352O.n(c1350m.f16782c, c1351n);
        abstractC1352O.b(obj);
        int i9 = c1350m.f16786g.f16871a;
        if (i9 != 0) {
            if (i9 == 1) {
                c1350m.f(0);
            }
            c1350m.f16786g.getClass();
            c1350m.g(0);
        }
        abstractC1352O.g(obj, c1350m);
        int c3 = c1350m.c(j9);
        return c3 == -1 ? new S0.J(obj, j10, c1350m.b(j9)) : new S0.J(obj, c3, c1350m.e(c3), j10, -1);
    }

    public final C0007a0 a() {
        C0007a0 c0007a0 = this.f830i;
        if (c0007a0 == null) {
            return null;
        }
        if (c0007a0 == this.f831j) {
            this.f831j = c0007a0.m;
        }
        if (c0007a0 == this.f832k) {
            this.f832k = c0007a0.m;
        }
        c0007a0.i();
        int i9 = this.f833n - 1;
        this.f833n = i9;
        if (i9 == 0) {
            this.l = null;
            C0007a0 c0007a02 = this.f830i;
            this.f834o = c0007a02.f792b;
            this.f835p = c0007a02.f797g.f808a.f5901d;
        }
        this.f830i = this.f830i.m;
        l();
        return this.f830i;
    }

    public final void b() {
        if (this.f833n == 0) {
            return;
        }
        C0007a0 c0007a0 = this.f830i;
        AbstractC1506a.j(c0007a0);
        this.f834o = c0007a0.f792b;
        this.f835p = c0007a0.f797g.f808a.f5901d;
        while (c0007a0 != null) {
            c0007a0.i();
            c0007a0 = c0007a0.m;
        }
        this.f830i = null;
        this.l = null;
        this.f831j = null;
        this.f832k = null;
        this.f833n = 0;
        l();
    }

    public final C0009b0 c(AbstractC1352O abstractC1352O, C0007a0 c0007a0, long j9) {
        AbstractC1352O abstractC1352O2;
        long j10;
        C1350M c1350m;
        Object obj;
        long j11;
        long j12;
        long j13;
        long q4;
        C0009b0 c0009b0 = c0007a0.f797g;
        long j14 = (c0007a0.f804p + c0009b0.f812e) - j9;
        if (c0009b0.f815h) {
            C0009b0 c0009b02 = c0007a0.f797g;
            S0.J j15 = c0009b02.f808a;
            int d4 = abstractC1352O.d(abstractC1352O.b(j15.f5898a), this.f822a, this.f823b, this.f828g, this.f829h);
            if (d4 != -1) {
                C1350M c1350m2 = this.f822a;
                int i9 = abstractC1352O.f(d4, c1350m2, true).f16782c;
                Object obj2 = c1350m2.f16781b;
                obj2.getClass();
                long j16 = j15.f5901d;
                if (abstractC1352O.m(i9, this.f823b, 0L).f16800n == d4) {
                    Pair j17 = abstractC1352O.j(this.f823b, this.f822a, i9, -9223372036854775807L, Math.max(0L, j14));
                    if (j17 != null) {
                        Object obj3 = j17.first;
                        long longValue = ((Long) j17.second).longValue();
                        C0007a0 c0007a02 = c0007a0.m;
                        if (c0007a02 == null || !c0007a02.f792b.equals(obj3)) {
                            q4 = q(obj3);
                            if (q4 == -1) {
                                q4 = this.f827f;
                                this.f827f = 1 + q4;
                            }
                        } else {
                            q4 = c0007a02.f797g.f808a.f5901d;
                        }
                        obj = obj3;
                        j11 = longValue;
                        j13 = q4;
                        j12 = -9223372036854775807L;
                    }
                } else {
                    obj = obj2;
                    j11 = 0;
                    j12 = 0;
                    j13 = j16;
                }
                S0.J o8 = o(abstractC1352O, obj, j11, j13, this.f823b, this.f822a);
                if (j12 != -9223372036854775807L && c0009b02.f810c != -9223372036854775807L) {
                    int i10 = abstractC1352O.g(j15.f5898a, c1350m2).f16786g.f16871a;
                    c1350m2.f16786g.getClass();
                    if (i10 > 0) {
                        c1350m2.g(0);
                    }
                }
                return d(abstractC1352O, o8, j12, j11);
            }
            return null;
        }
        S0.J j18 = c0009b0.f808a;
        Object obj4 = j18.f5898a;
        C1350M c1350m3 = this.f822a;
        abstractC1352O.g(obj4, c1350m3);
        boolean b9 = j18.b();
        Object obj5 = j18.f5898a;
        boolean z8 = c0009b0.f814g;
        if (!b9) {
            int i11 = j18.f5902e;
            if (i11 != -1) {
                c1350m3.f(i11);
            }
            int e9 = c1350m3.e(i11);
            c1350m3.g(i11);
            if (e9 != c1350m3.f16786g.a(i11).f16858a) {
                return e(abstractC1352O, j18.f5898a, j18.f5902e, e9, c0009b0.f812e, j18.f5901d, z8);
            }
            abstractC1352O.g(obj5, c1350m3);
            c1350m3.d(i11);
            c1350m3.f16786g.a(i11).getClass();
            return f(abstractC1352O, j18.f5898a, 0L, c0009b0.f812e, j18.f5901d, false);
        }
        C1359b c1359b = c1350m3.f16786g;
        int i12 = j18.f5899b;
        int i13 = c1359b.a(i12).f16858a;
        if (i13 == -1) {
            return null;
        }
        int a2 = c1350m3.f16786g.a(i12).a(j18.f5900c);
        if (a2 < i13) {
            return e(abstractC1352O, j18.f5898a, i12, a2, c0009b0.f810c, j18.f5901d, z8);
        }
        long j19 = c0009b0.f810c;
        if (j19 == -9223372036854775807L) {
            int i14 = c1350m3.f16782c;
            long max = Math.max(0L, j14);
            j10 = 0;
            c1350m = c1350m3;
            abstractC1352O2 = abstractC1352O;
            Pair j20 = abstractC1352O2.j(this.f823b, c1350m, i14, -9223372036854775807L, max);
            if (j20 == null) {
                return null;
            }
            j19 = ((Long) j20.second).longValue();
        } else {
            abstractC1352O2 = abstractC1352O;
            j10 = 0;
            c1350m = c1350m3;
        }
        abstractC1352O2.g(obj5, c1350m);
        int i15 = j18.f5899b;
        c1350m.d(i15);
        c1350m.f16786g.a(i15).getClass();
        return f(abstractC1352O2, j18.f5898a, Math.max(j10, j19), c0009b0.f810c, j18.f5901d, z8);
    }

    public final C0009b0 d(AbstractC1352O abstractC1352O, S0.J j9, long j10, long j11) {
        abstractC1352O.g(j9.f5898a, this.f822a);
        if (j9.b()) {
            return e(abstractC1352O, j9.f5898a, j9.f5899b, j9.f5900c, j10, j9.f5901d, false);
        }
        return f(abstractC1352O, j9.f5898a, j11, j10, j9.f5901d, false);
    }

    public final C0009b0 e(AbstractC1352O abstractC1352O, Object obj, int i9, int i10, long j9, long j10, boolean z8) {
        S0.J j11 = new S0.J(obj, i9, i10, j10, -1);
        C1350M c1350m = this.f822a;
        long a2 = abstractC1352O.g(obj, c1350m).a(i9, i10);
        if (i10 == c1350m.e(i9)) {
            c1350m.f16786g.getClass();
        }
        c1350m.g(i9);
        long j12 = 0;
        if (a2 != -9223372036854775807L && 0 >= a2) {
            j12 = Math.max(0L, a2 - 1);
        }
        return new C0009b0(j11, j12, j9, -9223372036854775807L, a2, z8, false, false, false, false);
    }

    public final C0009b0 f(AbstractC1352O abstractC1352O, Object obj, long j9, long j10, long j11, boolean z8) {
        long j12;
        C1350M c1350m = this.f822a;
        abstractC1352O.g(obj, c1350m);
        int b9 = c1350m.b(j9);
        boolean z9 = false;
        if (b9 != -1) {
            c1350m.g(b9);
        } else if (c1350m.f16786g.f16871a > 0) {
            c1350m.g(0);
        }
        S0.J j13 = new S0.J(obj, j11, b9);
        if (!j13.b() && b9 == -1) {
            z9 = true;
        }
        boolean j14 = j(abstractC1352O, j13);
        boolean i9 = i(abstractC1352O, j13, z9);
        if (b9 != -1) {
            c1350m.g(b9);
        }
        if (b9 != -1) {
            c1350m.f(b9);
        }
        if (b9 != -1) {
            c1350m.d(b9);
            j12 = 0;
        } else {
            j12 = -9223372036854775807L;
        }
        long j15 = (j12 == -9223372036854775807L || j12 == Long.MIN_VALUE) ? c1350m.f16783d : j12;
        return new C0009b0(j13, (j15 == -9223372036854775807L || j9 < j15) ? j9 : Math.max(0L, j15 - 1), j10, j12, j15, z8, false, z9, j14, i9);
    }

    public final C0007a0 g() {
        return this.f832k;
    }

    public final C0009b0 h(AbstractC1352O abstractC1352O, C0009b0 c0009b0) {
        long j9;
        S0.J j10 = c0009b0.f808a;
        boolean b9 = j10.b();
        int i9 = j10.f5902e;
        boolean z8 = !b9 && i9 == -1;
        boolean j11 = j(abstractC1352O, j10);
        boolean i10 = i(abstractC1352O, j10, z8);
        Object obj = j10.f5898a;
        C1350M c1350m = this.f822a;
        abstractC1352O.g(obj, c1350m);
        if (j10.b() || i9 == -1) {
            j9 = -9223372036854775807L;
        } else {
            c1350m.d(i9);
            j9 = 0;
        }
        boolean b10 = j10.b();
        int i11 = j10.f5899b;
        long a2 = b10 ? c1350m.a(i11, j10.f5900c) : (j9 == -9223372036854775807L || j9 == Long.MIN_VALUE) ? c1350m.f16783d : j9;
        if (j10.b()) {
            c1350m.g(i11);
        } else if (i9 != -1) {
            c1350m.g(i9);
        }
        return new C0009b0(j10, c0009b0.f809b, c0009b0.f810c, j9, a2, c0009b0.f813f, false, z8, j11, i10);
    }

    public final boolean i(AbstractC1352O abstractC1352O, S0.J j9, boolean z8) {
        int b9 = abstractC1352O.b(j9.f5898a);
        if (!abstractC1352O.m(abstractC1352O.f(b9, this.f822a, false).f16782c, this.f823b, 0L).f16797i) {
            if (abstractC1352O.d(b9, this.f822a, this.f823b, this.f828g, this.f829h) == -1 && z8) {
                return true;
            }
        }
        return false;
    }

    public final boolean j(AbstractC1352O abstractC1352O, S0.J j9) {
        if (!j9.b() && j9.f5902e == -1) {
            Object obj = j9.f5898a;
            if (abstractC1352O.m(abstractC1352O.g(obj, this.f822a).f16782c, this.f823b, 0L).f16801o == abstractC1352O.b(obj)) {
                return true;
            }
        }
        return false;
    }

    public final void k() {
        C0007a0 c0007a0 = this.m;
        if (c0007a0 == null || c0007a0.h()) {
            this.m = null;
            for (int i9 = 0; i9 < this.f836q.size(); i9++) {
                C0007a0 c0007a02 = (C0007a0) this.f836q.get(i9);
                if (!c0007a02.h()) {
                    this.m = c0007a02;
                    return;
                }
            }
        }
    }

    public final void l() {
        C1447H C8 = AbstractC1451L.C();
        for (C0007a0 c0007a0 = this.f830i; c0007a0 != null; c0007a0 = c0007a0.m) {
            C8.a(c0007a0.f797g.f808a);
        }
        C0007a0 c0007a02 = this.f831j;
        this.f825d.c(new B2.j(this, C8, c0007a02 == null ? null : c0007a02.f797g.f808a, 2));
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [S0.l0, java.lang.Object] */
    public final void m(long j9) {
        C0007a0 c0007a0 = this.l;
        if (c0007a0 != null) {
            AbstractC1506a.i(c0007a0.m == null);
            if (c0007a0.f795e) {
                c0007a0.f791a.x(j9 - c0007a0.f804p);
            }
        }
    }

    public final int n(C0007a0 c0007a0) {
        AbstractC1506a.j(c0007a0);
        int i9 = 0;
        if (c0007a0.equals(this.l)) {
            return 0;
        }
        this.l = c0007a0;
        while (true) {
            c0007a0 = c0007a0.m;
            if (c0007a0 == null) {
                break;
            }
            if (c0007a0 == this.f831j) {
                C0007a0 c0007a02 = this.f830i;
                this.f831j = c0007a02;
                this.f832k = c0007a02;
                i9 = 3;
            }
            if (c0007a0 == this.f832k) {
                this.f832k = this.f831j;
                i9 |= 2;
            }
            c0007a0.i();
            this.f833n--;
        }
        C0007a0 c0007a03 = this.l;
        c0007a03.getClass();
        if (c0007a03.m != null) {
            c0007a03.b();
            c0007a03.m = null;
            c0007a03.c();
        }
        l();
        return i9;
    }

    public final S0.J p(AbstractC1352O abstractC1352O, Object obj, long j9) {
        long q4;
        int b9;
        Object obj2 = obj;
        C1350M c1350m = this.f822a;
        int i9 = abstractC1352O.g(obj2, c1350m).f16782c;
        Object obj3 = this.f834o;
        if (obj3 == null || (b9 = abstractC1352O.b(obj3)) == -1 || abstractC1352O.f(b9, c1350m, false).f16782c != i9) {
            C0007a0 c0007a0 = this.f830i;
            while (true) {
                if (c0007a0 == null) {
                    C0007a0 c0007a02 = this.f830i;
                    while (true) {
                        if (c0007a02 != null) {
                            int b10 = abstractC1352O.b(c0007a02.f792b);
                            if (b10 != -1 && abstractC1352O.f(b10, c1350m, false).f16782c == i9) {
                                q4 = c0007a02.f797g.f808a.f5901d;
                                break;
                            }
                            c0007a02 = c0007a02.m;
                        } else {
                            q4 = q(obj2);
                            if (q4 == -1) {
                                q4 = this.f827f;
                                this.f827f = 1 + q4;
                                if (this.f830i == null) {
                                    this.f834o = obj2;
                                    this.f835p = q4;
                                }
                            }
                        }
                    }
                } else {
                    if (c0007a0.f792b.equals(obj2)) {
                        q4 = c0007a0.f797g.f808a.f5901d;
                        break;
                    }
                    c0007a0 = c0007a0.m;
                }
            }
        } else {
            q4 = this.f835p;
        }
        abstractC1352O.g(obj2, c1350m);
        int i10 = c1350m.f16782c;
        C1351N c1351n = this.f823b;
        abstractC1352O.n(i10, c1351n);
        boolean z8 = false;
        for (int b11 = abstractC1352O.b(obj); b11 >= c1351n.f16800n; b11--) {
            abstractC1352O.f(b11, c1350m, true);
            boolean z9 = c1350m.f16786g.f16871a > 0;
            z8 |= z9;
            if (c1350m.c(c1350m.f16783d) != -1) {
                obj2 = c1350m.f16781b;
                obj2.getClass();
            }
            if (z8 && (!z9 || c1350m.f16783d != 0)) {
                break;
            }
        }
        return o(abstractC1352O, obj2, j9, q4, this.f823b, this.f822a);
    }

    public final long q(Object obj) {
        for (int i9 = 0; i9 < this.f836q.size(); i9++) {
            C0007a0 c0007a0 = (C0007a0) this.f836q.get(i9);
            if (c0007a0.f792b.equals(obj)) {
                return c0007a0.f797g.f808a.f5901d;
            }
        }
        return -1L;
    }

    public final int r(AbstractC1352O abstractC1352O) {
        AbstractC1352O abstractC1352O2;
        C0007a0 c0007a0;
        C0007a0 c0007a02 = this.f830i;
        if (c0007a02 == null) {
            return 0;
        }
        int b9 = abstractC1352O.b(c0007a02.f792b);
        while (true) {
            abstractC1352O2 = abstractC1352O;
            b9 = abstractC1352O2.d(b9, this.f822a, this.f823b, this.f828g, this.f829h);
            while (true) {
                c0007a02.getClass();
                c0007a0 = c0007a02.m;
                if (c0007a0 == null || c0007a02.f797g.f815h) {
                    break;
                }
                c0007a02 = c0007a0;
            }
            if (b9 == -1 || c0007a0 == null || abstractC1352O2.b(c0007a0.f792b) != b9) {
                break;
            }
            c0007a02 = c0007a0;
            abstractC1352O = abstractC1352O2;
        }
        int n2 = n(c0007a02);
        c0007a02.f797g = h(abstractC1352O2, c0007a02.f797g);
        return n2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b4, code lost:
    
        return n(r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a6 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int s(AbstractC1352O abstractC1352O, long j9, long j10, long j11) {
        C0009b0 c0009b0;
        boolean z8;
        C0007a0 c0007a0 = this.f830i;
        C0007a0 c0007a02 = null;
        while (true) {
            int i9 = 0;
            if (c0007a0 == null) {
                return 0;
            }
            C0009b0 c0009b02 = c0007a0.f797g;
            if (c0007a02 == null) {
                c0009b0 = h(abstractC1352O, c0009b02);
            } else {
                C0009b0 c3 = c(abstractC1352O, c0007a02, j9);
                if (c3 == null || c0009b02.f809b != c3.f809b || !c0009b02.f808a.equals(c3.f808a)) {
                    break;
                }
                c0009b0 = c3;
            }
            c0007a0.f797g = c0009b0.a(c0009b02.f810c);
            long j12 = c0009b02.f812e;
            long j13 = c0009b0.f812e;
            if (j12 != j13) {
                c0007a0.k();
                long j14 = j13 == -9223372036854775807L ? Long.MAX_VALUE : j13 + c0007a0.f804p;
                boolean z9 = c0007a0 == this.f831j && !c0007a0.f797g.f814g && (j10 == Long.MIN_VALUE || j10 >= j14);
                boolean z10 = c0007a0 == this.f832k && (j11 == Long.MIN_VALUE || j11 >= j14);
                int n2 = n(c0007a0);
                if (n2 != 0) {
                    return n2;
                }
                if (j12 == -9223372036854775807L && c0009b02.f811d == Long.MIN_VALUE) {
                    long j15 = c0009b0.f811d;
                    if (j15 != -9223372036854775807L && j15 != Long.MIN_VALUE) {
                        z8 = true;
                        if (z9 && (j12 != -9223372036854775807L || z8)) {
                            i9 = 1;
                        }
                        return !z10 ? i9 | 2 : i9;
                    }
                }
                z8 = false;
                if (z9) {
                    i9 = 1;
                }
                if (!z10) {
                }
            } else {
                c0007a02 = c0007a0;
                c0007a0 = c0007a0.m;
            }
        }
    }
}
