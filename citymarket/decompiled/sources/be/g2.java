package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;

/* loaded from: classes3.dex */
class g2 {

    /* renamed from: a, reason: collision with root package name */
    private final ee.i f5449a;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f5450a;

        /* renamed from: b, reason: collision with root package name */
        private final Class f5451b;

        /* renamed from: c, reason: collision with root package name */
        private final Class f5452c;

        public a(Class cls, Class cls2) {
            this(cls, cls2, null);
        }

        private Constructor d(Class... clsArr) {
            return this.f5452c.getConstructor(clsArr);
        }

        public Constructor a() {
            Class cls = this.f5450a;
            return cls != null ? c(this.f5451b, cls) : b(this.f5451b);
        }

        public Constructor b(Class cls) {
            return d(Constructor.class, cls, ee.i.class, Integer.TYPE);
        }

        public Constructor c(Class cls, Class cls2) {
            return d(Constructor.class, cls, cls2, ee.i.class, Integer.TYPE);
        }

        public a(Class cls, Class cls2, Class cls3) {
            this.f5451b = cls2;
            this.f5450a = cls3;
            this.f5452c = cls;
        }
    }

    public g2(l3 l3Var) {
        this.f5449a = l3Var.f();
    }

    private a a(Annotation annotation) {
        if (annotation instanceof ae.d) {
            return new a(s0.class, ae.d.class);
        }
        if (annotation instanceof ae.f) {
            return new a(l0.class, ae.f.class);
        }
        if (annotation instanceof ae.e) {
            return new a(h0.class, ae.e.class);
        }
        if (annotation instanceof ae.i) {
            return new a(r0.class, ae.i.class, ae.h.class);
        }
        if (annotation instanceof ae.g) {
            return new a(n0.class, ae.g.class, ae.f.class);
        }
        if (annotation instanceof ae.j) {
            return new a(u0.class, ae.j.class, ae.d.class);
        }
        if (annotation instanceof ae.h) {
            return new a(p0.class, ae.h.class);
        }
        if (annotation instanceof ae.a) {
            return new a(e.class, ae.a.class);
        }
        if (annotation instanceof ae.p) {
            return new a(t3.class, ae.p.class);
        }
        throw new l2("Annotation %s not supported", annotation);
    }

    private Constructor b(Annotation annotation) {
        Constructor a10 = a(annotation).a();
        if (!a10.isAccessible()) {
            a10.setAccessible(true);
        }
        return a10;
    }

    public f2 c(Constructor constructor, Annotation annotation, int i10) {
        return d(constructor, annotation, null, i10);
    }

    public f2 d(Constructor constructor, Annotation annotation, Annotation annotation2, int i10) {
        Constructor b10 = b(annotation);
        return (f2) (annotation2 != null ? b10.newInstance(constructor, annotation, annotation2, this.f5449a, Integer.valueOf(i10)) : b10.newInstance(constructor, annotation, this.f5449a, Integer.valueOf(i10)));
    }
}
