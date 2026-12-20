package be;

import java.lang.annotation.Annotation;

/* loaded from: classes3.dex */
class f implements i1 {

    /* renamed from: a, reason: collision with root package name */
    private final Annotation f5400a;

    /* renamed from: b, reason: collision with root package name */
    private final v0 f5401b;

    /* renamed from: c, reason: collision with root package name */
    private final a0 f5402c;

    /* renamed from: d, reason: collision with root package name */
    private final t f5403d;

    /* renamed from: e, reason: collision with root package name */
    private final String[] f5404e;

    /* renamed from: f, reason: collision with root package name */
    private final String[] f5405f;

    /* renamed from: g, reason: collision with root package name */
    private final Class f5406g;

    /* renamed from: h, reason: collision with root package name */
    private final String f5407h;

    /* renamed from: i, reason: collision with root package name */
    private final String f5408i;

    /* renamed from: j, reason: collision with root package name */
    private final String f5409j;

    /* renamed from: k, reason: collision with root package name */
    private final String f5410k;

    /* renamed from: l, reason: collision with root package name */
    private final i1 f5411l;

    /* renamed from: m, reason: collision with root package name */
    private final Object f5412m;

    /* renamed from: n, reason: collision with root package name */
    private final de.f f5413n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f5414o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f5415p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f5416q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f5417r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f5418s;

    /* renamed from: t, reason: collision with root package name */
    private final boolean f5419t;

    /* renamed from: u, reason: collision with root package name */
    private final boolean f5420u;

    /* renamed from: v, reason: collision with root package name */
    private final boolean f5421v;

    public f(i1 i1Var) {
        this.f5400a = i1Var.a();
        this.f5401b = i1Var.c();
        this.f5402c = i1Var.l();
        this.f5417r = i1Var.i();
        this.f5419t = i1Var.d();
        this.f5403d = i1Var.n();
        this.f5413n = i1Var.k();
        this.f5418s = i1Var.e();
        this.f5409j = i1Var.h();
        this.f5421v = i1Var.r();
        this.f5420u = i1Var.isInline();
        this.f5416q = i1Var.s();
        this.f5404e = i1Var.m();
        this.f5405f = i1Var.o();
        this.f5408i = i1Var.getPath();
        this.f5406g = i1Var.getType();
        this.f5410k = i1Var.getName();
        this.f5407h = i1Var.getEntry();
        this.f5414o = i1Var.t();
        this.f5415p = i1Var.j();
        this.f5412m = i1Var.getKey();
        this.f5411l = i1Var;
    }

    @Override // be.i1
    public Annotation a() {
        return this.f5400a;
    }

    @Override // be.i1
    public v0 c() {
        return this.f5401b;
    }

    @Override // be.i1
    public boolean d() {
        return this.f5419t;
    }

    @Override // be.i1
    public boolean e() {
        return this.f5418s;
    }

    @Override // be.i1
    public String getEntry() {
        return this.f5407h;
    }

    @Override // be.i1
    public Object getKey() {
        return this.f5412m;
    }

    @Override // be.i1
    public String getName() {
        return this.f5410k;
    }

    @Override // be.i1
    public String getPath() {
        return this.f5408i;
    }

    @Override // be.i1
    public Class getType() {
        return this.f5406g;
    }

    @Override // be.i1
    public String h() {
        return this.f5409j;
    }

    @Override // be.i1
    public boolean i() {
        return this.f5417r;
    }

    @Override // be.i1
    public boolean isInline() {
        return this.f5420u;
    }

    @Override // be.i1
    public boolean j() {
        return this.f5415p;
    }

    @Override // be.i1
    public de.f k() {
        return this.f5413n;
    }

    @Override // be.i1
    public a0 l() {
        return this.f5402c;
    }

    @Override // be.i1
    public String[] m() {
        return this.f5404e;
    }

    @Override // be.i1
    public t n() {
        return this.f5403d;
    }

    @Override // be.i1
    public String[] o() {
        return this.f5405f;
    }

    @Override // be.i1
    public Object p(w wVar) {
        return this.f5411l.p(wVar);
    }

    @Override // be.i1
    public x q(w wVar) {
        return this.f5411l.q(wVar);
    }

    @Override // be.i1
    public boolean r() {
        return this.f5421v;
    }

    @Override // be.i1
    public boolean s() {
        return this.f5416q;
    }

    @Override // be.i1
    public boolean t() {
        return this.f5414o;
    }

    public String toString() {
        return this.f5411l.toString();
    }
}
