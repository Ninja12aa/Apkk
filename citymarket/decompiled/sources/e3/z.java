package e3;

import e3.r0;
import w3.a;
import y3.p1;
import y3.x1;

/* loaded from: classes.dex */
public class z {
    public static final a N = new a(null);
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private String E;
    private boolean F;
    private boolean G;
    private String H;
    private String I;
    private String J;
    private String K;
    private h0 L;
    private i0 M;

    /* renamed from: a, reason: collision with root package name */
    private boolean f27240a;

    /* renamed from: b, reason: collision with root package name */
    private c f27241b;

    /* renamed from: c, reason: collision with root package name */
    private final n9.h f27242c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f27243d;

    /* renamed from: e, reason: collision with root package name */
    private String f27244e;

    /* renamed from: f, reason: collision with root package name */
    private String f27245f;

    /* renamed from: g, reason: collision with root package name */
    private String f27246g;

    /* renamed from: h, reason: collision with root package name */
    public u3.h0 f27247h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f27248i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f27249j;

    /* renamed from: k, reason: collision with root package name */
    private String f27250k;

    /* renamed from: l, reason: collision with root package name */
    private int f27251l;

    /* renamed from: m, reason: collision with root package name */
    private r0 f27252m;

    /* renamed from: n, reason: collision with root package name */
    private String f27253n;

    /* renamed from: o, reason: collision with root package name */
    private String f27254o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f27255p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f27256q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f27257r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f27258s;

    /* renamed from: t, reason: collision with root package name */
    private String f27259t;

    /* renamed from: u, reason: collision with root package name */
    private String f27260u;

    /* renamed from: v, reason: collision with root package name */
    private int f27261v;

    /* renamed from: w, reason: collision with root package name */
    private int f27262w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f27263x;

    /* renamed from: y, reason: collision with root package name */
    private String f27264y;

    /* renamed from: z, reason: collision with root package name */
    private String f27265z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    static final class b extends aa.l implements z9.a {
        b() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x1 b() {
            return new x1(z.this);
        }
    }

    public z() {
        this(true);
    }

    public static /* synthetic */ String e0(z zVar, String str, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: link");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return zVar.d0(str, z10);
    }

    private final i0 s() {
        h0 h0Var = this.L;
        if (h0Var instanceof c0) {
            aa.k.d(h0Var, "null cannot be cast to non-null type com.genexus.android.core.base.metadata.IDataViewDefinition");
            return ((c0) h0Var).g().d();
        }
        if (!(h0Var instanceof g)) {
            return n();
        }
        aa.k.d(h0Var, "null cannot be cast to non-null type com.genexus.android.core.base.metadata.DashboardMetadata");
        return ((g) h0Var).l0();
    }

    public final x1 A() {
        return (x1) this.f27242c.getValue();
    }

    public final void A0(int i10) {
        this.f27251l = i10;
    }

    public final a.b B() {
        i0 s10 = s();
        a.b Q0 = s10 != null ? s10.Q0() : null;
        return Q0 == null ? a.b.UserDefined : Q0;
    }

    public final void C0(String str) {
        aa.k.f(str, "<set-?>");
        this.f27250k = str;
    }

    public final boolean D() {
        return this.f27257r;
    }

    public final void D0(boolean z10) {
        this.F = z10;
    }

    public final boolean E() {
        return this.f27240a;
    }

    public final void E0(int i10, String str) {
        this.f27252m = r0.f27191a.a(i10, str);
    }

    public final boolean F() {
        return this.f27243d;
    }

    public final void F0(boolean z10) {
        this.f27257r = z10;
    }

    public final boolean G() {
        return this.C;
    }

    public final void G0(boolean z10) {
        this.f27240a = z10;
    }

    public final boolean H() {
        return this.B;
    }

    public final void H0(boolean z10) {
        this.f27243d = z10;
    }

    public final String I() {
        i0 s10 = s();
        if (s10 != null) {
            return s10.S0();
        }
        return null;
    }

    public final void I0(boolean z10) {
        this.f27258s = z10;
    }

    public final void J0(boolean z10) {
        this.f27249j = z10;
    }

    public final a.EnumC0312a K() {
        i0 s10 = s();
        a.EnumC0312a T0 = s10 != null ? s10.T0() : null;
        return T0 == null ? a.EnumC0312a.Manual : T0;
    }

    public final void K0(boolean z10) {
        this.f27263x = z10;
    }

    public final long L() {
        i0 s10 = s();
        if (s10 != null) {
            return s10.V0();
        }
        return 0L;
    }

    public final long M() {
        i0 s10 = s();
        if (s10 != null) {
            return s10.W0();
        }
        return 0L;
    }

    public final boolean N() {
        return K() == a.EnumC0312a.AfterElapsedTime;
    }

    public final String O() {
        return this.K;
    }

    public final boolean P() {
        return B() != a.b.Never;
    }

    public final boolean Q() {
        return B() == a.b.WhenConnected;
    }

    public final long R() {
        i0 s10 = s();
        if (s10 != null) {
            return s10.X0();
        }
        return 0L;
    }

    public final boolean S() {
        return this.D;
    }

    public final boolean T() {
        return this.f27258s;
    }

    public final boolean U() {
        return this.f27249j;
    }

    public final boolean V() {
        return this.A;
    }

    public final boolean W() {
        return this.f27263x;
    }

    public final boolean X() {
        return this.f27258s && this.f27260u.length() > 0;
    }

    public final boolean Y() {
        return false;
    }

    public final boolean Z() {
        return false;
    }

    public final a5.a a() {
        aa.k.d(this, "null cannot be cast to non-null type com.genexus.android.core.superapps.MiniApp");
        android.support.v4.media.session.b.a(this);
        return null;
    }

    public final boolean a0() {
        return this.f27248i;
    }

    public final boolean b() {
        return this.f27255p;
    }

    public final boolean b0() {
        return this.F;
    }

    public final boolean c() {
        return this.f27256q;
    }

    public final String c0(String str) {
        return e0(this, str, false, 2, null);
    }

    public final String d() {
        return this.f27245f;
    }

    public final String d0(String str, boolean z10) {
        u3.h0 h0Var = this.f27247h;
        if (h0Var != null) {
            return h0Var.k(str, this.f27252m, true, z10);
        }
        return null;
    }

    public String e() {
        return this.f27246g;
    }

    public final String f() {
        return this.I;
    }

    public final String f0(String str) {
        u3.h0 h0Var = this.f27247h;
        if (h0Var != null) {
            return h0Var.j(str, this.f27252m, false);
        }
        return null;
    }

    public final String g() {
        return this.f27254o;
    }

    public final void g0() {
        this.f27241b = new c();
    }

    public final String getName() {
        return this.f27244e;
    }

    public final c h() {
        return this.f27241b;
    }

    public final void h0(boolean z10) {
        this.f27255p = z10;
    }

    public final String i() {
        return this.f27260u;
    }

    public final void i0(boolean z10) {
        this.f27256q = z10;
    }

    public final boolean j() {
        return this.G;
    }

    public final void j0(String str) {
        this.f27245f = str;
    }

    public String k() {
        return this.f27244e;
    }

    public void k0(String str) {
        this.f27246g = str;
    }

    public final String l() {
        return this.J;
    }

    public final void l0(String str) {
        aa.k.f(str, "<set-?>");
        this.f27253n = str;
    }

    public final h0 m() {
        return this.L;
    }

    public final void m0(String str) {
        aa.k.f(str, "<set-?>");
        this.I = str;
    }

    public final i0 n() {
        i0 l02;
        h0 h0Var = this.L;
        return (h0Var == null || (l02 = h0Var.l0()) == null) ? this.M : l02;
    }

    public final void n0(String str) {
        aa.k.f(str, "<set-?>");
        this.f27254o = str;
    }

    public final int o() {
        return this.f27261v;
    }

    public final void o0(String str) {
        aa.k.f(str, "<set-?>");
        this.f27259t = str;
    }

    public final int p() {
        return this.f27262w;
    }

    public final void p0(String str) {
        aa.k.f(str, "<set-?>");
        this.f27260u = str;
    }

    public final String q() {
        return this.H;
    }

    public final void q0(boolean z10) {
        this.G = z10;
    }

    public final String r() {
        return this.f27264y;
    }

    public final void r0(String str) {
        aa.k.f(str, "<set-?>");
        this.J = str;
    }

    public final void s0(h0 h0Var) {
        this.L = h0Var;
        this.M = null;
    }

    public final void setName(String str) {
        aa.k.f(str, "<set-?>");
        this.f27244e = str;
    }

    public final boolean t() {
        i0 s10 = s();
        p1.a P0 = s10 != null ? s10.P0() : null;
        if (P0 == null) {
            P0 = p1.a.Auto;
        }
        return P0 == p1.a.Auto;
    }

    public final void t0(i0 i0Var) {
        this.M = i0Var;
    }

    public final void u0(int i10) {
        this.f27261v = i10;
    }

    public final void v0(int i10) {
        this.f27262w = i10;
    }

    public final void w0(String str) {
        aa.k.f(str, "<set-?>");
        this.H = str;
    }

    public final int x() {
        return this.f27251l;
    }

    public final void x0(String str) {
        aa.k.f(str, "<set-?>");
        this.f27264y = str;
    }

    public final String y() {
        return this.f27250k;
    }

    public final void y0(String str) {
        aa.k.f(str, "<set-?>");
        this.f27265z = str;
    }

    public final boolean z() {
        return K() == a.EnumC0312a.Automatic;
    }

    public final void z0(boolean z10) {
        this.f27248i = z10;
    }

    protected z(boolean z10) {
        n9.h a10;
        this.f27240a = z10;
        this.f27241b = new c();
        a10 = n9.j.a(new b());
        this.f27242c = a10;
        this.f27244e = "ApplicationName";
        this.f27249j = true;
        this.f27250k = "";
        this.f27251l = -1;
        this.f27252m = new r0.d();
        this.f27253n = "";
        this.f27254o = "";
        this.f27255p = true;
        this.f27256q = true;
        this.f27259t = "";
        this.f27260u = "";
        this.f27261v = -1;
        this.f27264y = "";
        this.f27265z = "";
        this.E = "";
        this.H = "";
        this.I = "";
        this.J = "gamsdlogin";
        this.K = "";
    }
}
