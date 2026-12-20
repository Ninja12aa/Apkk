package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
class a1 extends u {

    /* renamed from: a, reason: collision with root package name */
    private final be.a f5344a;

    /* renamed from: b, reason: collision with root package name */
    private final v f5345b = new v();

    /* renamed from: c, reason: collision with root package name */
    private final l3 f5346c;

    private static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Class f5347a;

        /* renamed from: b, reason: collision with root package name */
        private final String f5348b;

        public a(Field field) {
            this.f5347a = field.getDeclaringClass();
            this.f5348b = field.getName();
        }

        private boolean a(a aVar) {
            if (aVar.f5347a != this.f5347a) {
                return false;
            }
            return aVar.f5348b.equals(this.f5348b);
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return a((a) obj);
            }
            return false;
        }

        public int hashCode() {
            return this.f5348b.hashCode();
        }
    }

    public a1(d0 d0Var, l3 l3Var) {
        this.f5344a = new be.a(d0Var, l3Var);
        this.f5346c = l3Var;
        D(d0Var);
    }

    private void A(Field field, Annotation annotation, Annotation[] annotationArr) {
        y0 y0Var = new y0(field, annotation, annotationArr);
        a aVar = new a(field);
        if (!field.isAccessible()) {
            field.setAccessible(true);
        }
        s(aVar, y0Var);
    }

    private void B(Field field, Annotation annotation) {
        this.f5345b.remove(new a(field));
    }

    private void D(d0 d0Var) {
        ae.c h10 = d0Var.h();
        ae.c o10 = d0Var.o();
        Class p10 = d0Var.p();
        if (p10 != null) {
            m(p10, h10);
        }
        q(d0Var, o10);
        o(d0Var);
        l();
    }

    private void E(Field field, Annotation annotation, Annotation[] annotationArr) {
        if (annotation instanceof ae.a) {
            A(field, annotation, annotationArr);
        }
        if (annotation instanceof ae.j) {
            A(field, annotation, annotationArr);
        }
        if (annotation instanceof ae.g) {
            A(field, annotation, annotationArr);
        }
        if (annotation instanceof ae.i) {
            A(field, annotation, annotationArr);
        }
        if (annotation instanceof ae.f) {
            A(field, annotation, annotationArr);
        }
        if (annotation instanceof ae.e) {
            A(field, annotation, annotationArr);
        }
        if (annotation instanceof ae.h) {
            A(field, annotation, annotationArr);
        }
        if (annotation instanceof ae.d) {
            A(field, annotation, annotationArr);
        }
        if (annotation instanceof ae.r) {
            A(field, annotation, annotationArr);
        }
        if (annotation instanceof ae.p) {
            A(field, annotation, annotationArr);
        }
        if (annotation instanceof ae.q) {
            B(field, annotation);
        }
    }

    private void l() {
        Iterator it = this.f5345b.iterator();
        while (it.hasNext()) {
            add((t) it.next());
        }
    }

    private void m(Class cls, ae.c cVar) {
        u e10 = this.f5346c.e(cls, cVar);
        if (e10 != null) {
            addAll(e10);
        }
    }

    private void o(d0 d0Var) {
        for (z0 z0Var : d0Var.n()) {
            Annotation[] a10 = z0Var.a();
            Field b10 = z0Var.b();
            for (Annotation annotation : a10) {
                E(b10, annotation, a10);
            }
        }
    }

    private void q(d0 d0Var, ae.c cVar) {
        List<z0> n10 = d0Var.n();
        if (cVar == ae.c.FIELD) {
            for (z0 z0Var : n10) {
                Annotation[] a10 = z0Var.a();
                Field b10 = z0Var.b();
                Class<?> type = b10.getType();
                if (!t(b10) && !y(b10)) {
                    z(b10, type, a10);
                }
            }
        }
    }

    private void s(Object obj, t tVar) {
        t tVar2 = (t) this.f5345b.remove(obj);
        if (tVar2 != null && x(tVar)) {
            tVar = tVar2;
        }
        this.f5345b.put(obj, tVar);
    }

    private boolean t(Field field) {
        return Modifier.isStatic(field.getModifiers());
    }

    private boolean x(t tVar) {
        return tVar.a() instanceof ae.p;
    }

    private boolean y(Field field) {
        return Modifier.isTransient(field.getModifiers());
    }

    private void z(Field field, Class cls, Annotation[] annotationArr) {
        Annotation c10 = this.f5344a.c(cls, r2.e(field));
        if (c10 != null) {
            A(field, c10, annotationArr);
        }
    }
}
