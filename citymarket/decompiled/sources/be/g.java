package be;

import java.lang.annotation.Annotation;

/* loaded from: classes3.dex */
class g implements f2 {

    /* renamed from: a, reason: collision with root package name */
    private final Annotation f5437a;

    /* renamed from: b, reason: collision with root package name */
    private final v0 f5438b;

    /* renamed from: c, reason: collision with root package name */
    private final String f5439c;

    /* renamed from: d, reason: collision with root package name */
    private final String f5440d;

    /* renamed from: e, reason: collision with root package name */
    private final String f5441e;

    /* renamed from: f, reason: collision with root package name */
    private final Class f5442f;

    /* renamed from: g, reason: collision with root package name */
    private final Object f5443g;

    /* renamed from: h, reason: collision with root package name */
    private final int f5444h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f5445i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f5446j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f5447k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f5448l;

    public g(f2 f2Var, i1 i1Var) {
        this.f5437a = f2Var.a();
        this.f5438b = f2Var.c();
        this.f5447k = f2Var.i();
        this.f5445i = f2Var.g();
        this.f5446j = i1Var.e();
        this.f5441e = f2Var.toString();
        this.f5448l = f2Var.j();
        this.f5444h = f2Var.h();
        this.f5439c = f2Var.getName();
        this.f5440d = f2Var.getPath();
        this.f5442f = f2Var.getType();
        this.f5443g = i1Var.getKey();
    }

    @Override // be.f2
    public Annotation a() {
        return this.f5437a;
    }

    @Override // be.f2
    public v0 c() {
        return this.f5438b;
    }

    @Override // be.f2
    public boolean e() {
        return this.f5446j;
    }

    @Override // be.f2
    public boolean g() {
        return this.f5445i;
    }

    @Override // be.f2
    public Object getKey() {
        return this.f5443g;
    }

    @Override // be.f2
    public String getName() {
        return this.f5439c;
    }

    @Override // be.f2
    public String getPath() {
        return this.f5440d;
    }

    @Override // be.f2
    public Class getType() {
        return this.f5442f;
    }

    @Override // be.f2
    public int h() {
        return this.f5444h;
    }

    @Override // be.f2
    public boolean i() {
        return this.f5447k;
    }

    @Override // be.f2
    public boolean j() {
        return this.f5448l;
    }

    public String toString() {
        return this.f5441e;
    }
}
