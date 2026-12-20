package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
class c1 implements r1 {

    /* renamed from: a, reason: collision with root package name */
    private final ge.a f5363a = new ge.b();

    /* renamed from: b, reason: collision with root package name */
    private final Annotation[] f5364b;

    /* renamed from: c, reason: collision with root package name */
    private final Annotation f5365c;

    /* renamed from: d, reason: collision with root package name */
    private final u1 f5366d;

    /* renamed from: e, reason: collision with root package name */
    private final Method f5367e;

    /* renamed from: f, reason: collision with root package name */
    private final String f5368f;

    public c1(q1 q1Var, Annotation annotation, Annotation[] annotationArr) {
        this.f5367e = q1Var.a();
        this.f5368f = q1Var.b();
        this.f5366d = q1Var.c();
        this.f5365c = annotation;
        this.f5364b = annotationArr;
    }

    @Override // be.r1
    public Annotation a() {
        return this.f5365c;
    }

    @Override // be.r1
    public Class[] b() {
        return r2.l(this.f5367e);
    }

    @Override // be.r1
    public u1 c() {
        return this.f5366d;
    }

    @Override // be.r1
    public Annotation getAnnotation(Class cls) {
        if (this.f5363a.isEmpty()) {
            for (Annotation annotation : this.f5364b) {
                this.f5363a.b(annotation.annotationType(), annotation);
            }
        }
        return (Annotation) this.f5363a.a(cls);
    }

    @Override // be.r1
    public Class getDeclaringClass() {
        return this.f5367e.getDeclaringClass();
    }

    @Override // be.r1
    public Method getMethod() {
        if (!this.f5367e.isAccessible()) {
            this.f5367e.setAccessible(true);
        }
        return this.f5367e;
    }

    @Override // be.r1
    public String getName() {
        return this.f5368f;
    }

    @Override // be.r1
    public Class getType() {
        return this.f5367e.getReturnType();
    }

    @Override // be.r1
    public Class k() {
        return r2.k(this.f5367e);
    }

    public String toString() {
        return this.f5367e.toGenericString();
    }
}
