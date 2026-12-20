package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
class d3 implements r1 {

    /* renamed from: a, reason: collision with root package name */
    private final ge.a f5380a = new ge.b();

    /* renamed from: b, reason: collision with root package name */
    private final Annotation[] f5381b;

    /* renamed from: c, reason: collision with root package name */
    private final Annotation f5382c;

    /* renamed from: d, reason: collision with root package name */
    private final u1 f5383d;

    /* renamed from: e, reason: collision with root package name */
    private final Method f5384e;

    /* renamed from: f, reason: collision with root package name */
    private final String f5385f;

    public d3(q1 q1Var, Annotation annotation, Annotation[] annotationArr) {
        this.f5384e = q1Var.a();
        this.f5385f = q1Var.b();
        this.f5383d = q1Var.c();
        this.f5382c = annotation;
        this.f5381b = annotationArr;
    }

    @Override // be.r1
    public Annotation a() {
        return this.f5382c;
    }

    @Override // be.r1
    public Class[] b() {
        return r2.i(this.f5384e, 0);
    }

    @Override // be.r1
    public u1 c() {
        return this.f5383d;
    }

    @Override // be.r1
    public Annotation getAnnotation(Class cls) {
        if (this.f5380a.isEmpty()) {
            for (Annotation annotation : this.f5381b) {
                this.f5380a.b(annotation.annotationType(), annotation);
            }
        }
        return (Annotation) this.f5380a.a(cls);
    }

    @Override // be.r1
    public Class getDeclaringClass() {
        return this.f5384e.getDeclaringClass();
    }

    @Override // be.r1
    public Method getMethod() {
        if (!this.f5384e.isAccessible()) {
            this.f5384e.setAccessible(true);
        }
        return this.f5384e;
    }

    @Override // be.r1
    public String getName() {
        return this.f5385f;
    }

    @Override // be.r1
    public Class getType() {
        return this.f5384e.getParameterTypes()[0];
    }

    @Override // be.r1
    public Class k() {
        return r2.h(this.f5384e, 0);
    }

    public String toString() {
        return this.f5384e.toGenericString();
    }
}
