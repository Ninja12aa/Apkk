package be;

import java.lang.annotation.Annotation;

/* loaded from: classes3.dex */
class n1 implements t {

    /* renamed from: a, reason: collision with root package name */
    private Annotation f5576a;

    /* renamed from: b, reason: collision with root package name */
    private r1 f5577b;

    /* renamed from: c, reason: collision with root package name */
    private r1 f5578c;

    /* renamed from: d, reason: collision with root package name */
    private Class[] f5579d;

    /* renamed from: e, reason: collision with root package name */
    private Class f5580e;

    /* renamed from: f, reason: collision with root package name */
    private Class f5581f;

    /* renamed from: g, reason: collision with root package name */
    private Class f5582g;

    /* renamed from: h, reason: collision with root package name */
    private String f5583h;

    public n1(r1 r1Var) {
        this(r1Var, null);
    }

    @Override // be.t
    public Annotation a() {
        return this.f5576a;
    }

    @Override // be.t
    public void b(Object obj, Object obj2) {
        Class<?> declaringClass = this.f5578c.getMethod().getDeclaringClass();
        r1 r1Var = this.f5577b;
        if (r1Var == null) {
            throw new p1("Property '%s' is read only in %s", this.f5583h, declaringClass);
        }
        r1Var.getMethod().invoke(obj, obj2);
    }

    public r1 c() {
        return this.f5578c;
    }

    public r1 d() {
        return this.f5577b;
    }

    @Override // be.t
    public Object get(Object obj) {
        return this.f5578c.getMethod().invoke(obj, new Object[0]);
    }

    @Override // de.f
    public Annotation getAnnotation(Class cls) {
        r1 r1Var;
        Annotation annotation = this.f5578c.getAnnotation(cls);
        return cls == this.f5576a.annotationType() ? this.f5576a : (annotation != null || (r1Var = this.f5577b) == null) ? annotation : r1Var.getAnnotation(cls);
    }

    @Override // be.t
    public Class getDeclaringClass() {
        return this.f5580e;
    }

    @Override // be.t
    public String getName() {
        return this.f5583h;
    }

    @Override // de.f
    public Class getType() {
        return this.f5582g;
    }

    @Override // be.t
    public boolean isReadOnly() {
        return this.f5577b == null;
    }

    public String toString() {
        return String.format("method '%s'", this.f5583h);
    }

    public n1(r1 r1Var, r1 r1Var2) {
        this.f5580e = r1Var.getDeclaringClass();
        this.f5576a = r1Var.a();
        this.f5579d = r1Var.b();
        this.f5581f = r1Var.k();
        this.f5582g = r1Var.getType();
        this.f5583h = r1Var.getName();
        this.f5577b = r1Var2;
        this.f5578c = r1Var;
    }
}
