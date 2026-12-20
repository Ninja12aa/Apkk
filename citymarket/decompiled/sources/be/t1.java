package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes3.dex */
class t1 extends u {

    /* renamed from: a, reason: collision with root package name */
    private final s1 f5623a;

    /* renamed from: b, reason: collision with root package name */
    private final l3 f5624b;

    /* renamed from: c, reason: collision with root package name */
    private final b f5625c;

    /* renamed from: d, reason: collision with root package name */
    private final b f5626d;

    /* renamed from: e, reason: collision with root package name */
    private final d0 f5627e;

    private static class b extends LinkedHashMap implements Iterable {
        private b() {
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return keySet().iterator();
        }

        public r1 l(String str) {
            return (r1) remove(str);
        }
    }

    public t1(d0 d0Var, l3 l3Var) {
        this.f5623a = new s1(d0Var, l3Var);
        this.f5625c = new b();
        this.f5626d = new b();
        this.f5624b = l3Var;
        this.f5627e = d0Var;
        K(d0Var);
    }

    private void A(n1 n1Var) {
        r1 c10 = n1Var.c();
        r1 d10 = n1Var.d();
        if (d10 != null) {
            y(d10, this.f5625c);
        }
        y(c10, this.f5626d);
    }

    private void B(r1 r1Var, b bVar) {
        String name = r1Var.getName();
        if (name != null) {
            bVar.put(name, r1Var);
        }
    }

    private void D(Method method, Annotation annotation, Annotation[] annotationArr) {
        r1 c10 = this.f5623a.c(method, annotation, annotationArr);
        u1 c11 = c10.c();
        if (c11 == u1.GET) {
            B(c10, this.f5626d);
        }
        if (c11 == u1.IS) {
            B(c10, this.f5626d);
        }
        if (c11 == u1.SET) {
            B(c10, this.f5625c);
        }
    }

    private void E(Method method, Annotation[] annotationArr) {
        r1 d10 = this.f5623a.d(method, annotationArr);
        u1 c10 = d10.c();
        if (c10 == u1.GET) {
            B(d10, this.f5626d);
        }
        if (c10 == u1.IS) {
            B(d10, this.f5626d);
        }
        if (c10 == u1.SET) {
            B(d10, this.f5625c);
        }
    }

    private void H(r1 r1Var, b bVar) {
        String name = r1Var.getName();
        if (name != null) {
            bVar.remove(name);
        }
    }

    private void I(Method method, Annotation annotation, Annotation[] annotationArr) {
        r1 c10 = this.f5623a.c(method, annotation, annotationArr);
        u1 c11 = c10.c();
        if (c11 == u1.GET) {
            H(c10, this.f5626d);
        }
        if (c11 == u1.IS) {
            H(c10, this.f5626d);
        }
        if (c11 == u1.SET) {
            H(c10, this.f5625c);
        }
    }

    private void K(d0 d0Var) {
        ae.c h10 = d0Var.h();
        ae.c o10 = d0Var.o();
        Class p10 = d0Var.p();
        if (p10 != null) {
            s(p10, h10);
        }
        x(d0Var, o10);
        t(d0Var);
        l();
        Q();
    }

    private void L(Method method, Annotation annotation, Annotation[] annotationArr) {
        if (annotation instanceof ae.a) {
            D(method, annotation, annotationArr);
        }
        if (annotation instanceof ae.j) {
            D(method, annotation, annotationArr);
        }
        if (annotation instanceof ae.g) {
            D(method, annotation, annotationArr);
        }
        if (annotation instanceof ae.i) {
            D(method, annotation, annotationArr);
        }
        if (annotation instanceof ae.f) {
            D(method, annotation, annotationArr);
        }
        if (annotation instanceof ae.e) {
            D(method, annotation, annotationArr);
        }
        if (annotation instanceof ae.h) {
            D(method, annotation, annotationArr);
        }
        if (annotation instanceof ae.d) {
            D(method, annotation, annotationArr);
        }
        if (annotation instanceof ae.r) {
            D(method, annotation, annotationArr);
        }
        if (annotation instanceof ae.p) {
            D(method, annotation, annotationArr);
        }
        if (annotation instanceof ae.q) {
            I(method, annotation, annotationArr);
        }
    }

    private void Q() {
        Iterator it = this.f5625c.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            r1 r1Var = (r1) this.f5625c.get(str);
            if (r1Var != null) {
                R(r1Var, str);
            }
        }
    }

    private void R(r1 r1Var, String str) {
        r1 l10 = this.f5626d.l(str);
        Method method = r1Var.getMethod();
        if (l10 == null) {
            throw new p1("No matching get method for %s in %s", method, this.f5627e);
        }
    }

    private void l() {
        Iterator it = this.f5626d.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            r1 r1Var = (r1) this.f5626d.get(str);
            if (r1Var != null) {
                q(r1Var, str);
            }
        }
    }

    private void m(r1 r1Var) {
        add(new n1(r1Var));
    }

    private void o(r1 r1Var, r1 r1Var2) {
        Annotation a10 = r1Var.a();
        String name = r1Var.getName();
        if (!r1Var2.a().equals(a10)) {
            throw new p1("Annotations do not match for '%s' in %s", name, this.f5627e);
        }
        Class type = r1Var.getType();
        if (type != r1Var2.getType()) {
            throw new p1("Method types do not match for %s in %s", name, type);
        }
        add(new n1(r1Var, r1Var2));
    }

    private void q(r1 r1Var, String str) {
        r1 l10 = this.f5625c.l(str);
        if (l10 != null) {
            o(r1Var, l10);
        } else {
            m(r1Var);
        }
    }

    private void s(Class cls, ae.c cVar) {
        Iterator<E> it = this.f5624b.j(cls, cVar).iterator();
        while (it.hasNext()) {
            A((n1) ((t) it.next()));
        }
    }

    private void t(d0 d0Var) {
        for (o1 o1Var : d0Var.q()) {
            Annotation[] a10 = o1Var.a();
            Method b10 = o1Var.b();
            for (Annotation annotation : a10) {
                L(b10, annotation, a10);
            }
        }
    }

    private void x(d0 d0Var, ae.c cVar) {
        List<o1> q10 = d0Var.q();
        if (cVar == ae.c.PROPERTY) {
            for (o1 o1Var : q10) {
                Annotation[] a10 = o1Var.a();
                Method b10 = o1Var.b();
                if (this.f5623a.j(b10) != null) {
                    E(b10, a10);
                }
            }
        }
    }

    private void y(r1 r1Var, b bVar) {
        String name = r1Var.getName();
        r1 r1Var2 = (r1) bVar.remove(name);
        if (r1Var2 != null && z(r1Var)) {
            r1Var = r1Var2;
        }
        bVar.put(name, r1Var);
    }

    private boolean z(r1 r1Var) {
        return r1Var.a() instanceof ae.p;
    }
}
