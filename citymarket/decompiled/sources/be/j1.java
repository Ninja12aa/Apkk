package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
class j1 {

    /* renamed from: a, reason: collision with root package name */
    private final ge.a f5496a = new ge.b();

    /* renamed from: b, reason: collision with root package name */
    private final ee.i f5497b;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f5498a;

        /* renamed from: b, reason: collision with root package name */
        private final Class f5499b;

        /* renamed from: c, reason: collision with root package name */
        private final Class f5500c;

        public a(Class cls, Class cls2) {
            this(cls, cls2, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Constructor b(Class cls) {
            return this.f5500c.getConstructor(t.class, cls, ee.i.class);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private Constructor c(Class cls, Class cls2) {
            return this.f5500c.getConstructor(t.class, cls, cls2, ee.i.class);
        }

        public Constructor a() {
            Class cls = this.f5499b;
            return cls != null ? c(this.f5498a, cls) : b(this.f5498a);
        }

        public a(Class cls, Class cls2, Class cls3) {
            this.f5499b = cls3;
            this.f5498a = cls2;
            this.f5500c = cls;
        }
    }

    public j1(ee.i iVar) {
        this.f5497b = iVar;
    }

    private Annotation[] a(Annotation annotation) {
        Method[] declaredMethods = annotation.annotationType().getDeclaredMethods();
        return declaredMethods.length > 0 ? (Annotation[]) declaredMethods[0].invoke(annotation, new Object[0]) : new Annotation[0];
    }

    private a b(Annotation annotation) {
        if (annotation instanceof ae.d) {
            return new a(j0.class, ae.d.class);
        }
        if (annotation instanceof ae.f) {
            return new a(k0.class, ae.f.class);
        }
        if (annotation instanceof ae.e) {
            return new a(g0.class, ae.e.class);
        }
        if (annotation instanceof ae.h) {
            return new a(o0.class, ae.h.class);
        }
        if (annotation instanceof ae.j) {
            return new a(t0.class, ae.j.class, ae.d.class);
        }
        if (annotation instanceof ae.g) {
            return new a(m0.class, ae.g.class, ae.f.class);
        }
        if (annotation instanceof ae.i) {
            return new a(q0.class, ae.i.class, ae.h.class);
        }
        if (annotation instanceof ae.a) {
            return new a(d.class, ae.a.class);
        }
        if (annotation instanceof ae.r) {
            return new a(a4.class, ae.r.class);
        }
        if (annotation instanceof ae.p) {
            return new a(s3.class, ae.p.class);
        }
        throw new l2("Annotation %s not supported", annotation);
    }

    private Constructor c(Annotation annotation) {
        Constructor a10 = b(annotation).a();
        if (!a10.isAccessible()) {
            a10.setAccessible(true);
        }
        return a10;
    }

    private k1 d(t tVar, Annotation annotation, Object obj) {
        k1 k1Var = (k1) this.f5496a.a(obj);
        if (k1Var != null) {
            return k1Var;
        }
        k1 h10 = h(tVar, annotation);
        if (h10 != null) {
            this.f5496a.b(obj, h10);
        }
        return h10;
    }

    private Object e(t tVar, Annotation annotation) {
        return new l1(tVar, annotation);
    }

    private i1 g(t tVar, Annotation annotation, Annotation annotation2) {
        Constructor c10 = c(annotation);
        return (i1) (annotation2 != null ? c10.newInstance(tVar, annotation, annotation2, this.f5497b) : c10.newInstance(tVar, annotation, this.f5497b));
    }

    private k1 h(t tVar, Annotation annotation) {
        if (!(annotation instanceof ae.j) && !(annotation instanceof ae.g) && !(annotation instanceof ae.i)) {
            return j(tVar, annotation);
        }
        return k(tVar, annotation);
    }

    private k1 j(t tVar, Annotation annotation) {
        i1 g10 = g(tVar, annotation, null);
        if (g10 != null) {
            g10 = new f(g10);
        }
        return new k1(g10);
    }

    private k1 k(t tVar, Annotation annotation) {
        Annotation[] a10 = a(annotation);
        if (a10.length <= 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (Annotation annotation2 : a10) {
            i1 g10 = g(tVar, annotation, annotation2);
            if (g10 != null) {
                g10 = new f(g10);
            }
            linkedList.add(g10);
        }
        return new k1(linkedList);
    }

    public i1 f(t tVar, Annotation annotation) {
        k1 d10 = d(tVar, annotation, e(tVar, annotation));
        if (d10 != null) {
            return d10.b();
        }
        return null;
    }

    public List i(t tVar, Annotation annotation) {
        k1 d10 = d(tVar, annotation, e(tVar, annotation));
        return d10 != null ? d10.a() : Collections.emptyList();
    }
}
