package be;

/* loaded from: classes3.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private final b1 f5456a;

    /* renamed from: b, reason: collision with root package name */
    private final b1 f5457b;

    /* renamed from: c, reason: collision with root package name */
    private final b1 f5458c;

    /* renamed from: d, reason: collision with root package name */
    private final b1 f5459d;

    /* renamed from: e, reason: collision with root package name */
    private final b1 f5460e;

    /* renamed from: f, reason: collision with root package name */
    private final b1 f5461f;

    /* renamed from: g, reason: collision with root package name */
    private final w f5462g;

    public h(x2 x2Var, w wVar) {
        this.f5457b = x2Var.p();
        this.f5459d = x2Var.r();
        this.f5460e = x2Var.k();
        this.f5461f = x2Var.j();
        this.f5458c = x2Var.o();
        this.f5456a = x2Var.s();
        this.f5462g = wVar;
    }

    public void a(Object obj) {
        b1 b1Var = this.f5456a;
        if (b1Var != null) {
            b1Var.a(this.f5462g, obj);
        }
    }

    public Object b(Object obj) {
        b1 b1Var = this.f5461f;
        return b1Var != null ? b1Var.a(this.f5462g, obj) : obj;
    }

    public void c(Object obj) {
        b1 b1Var = this.f5457b;
        if (b1Var != null) {
            b1Var.a(this.f5462g, obj);
        }
    }
}
