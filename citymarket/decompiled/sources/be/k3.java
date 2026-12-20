package be;

import java.lang.annotation.Annotation;
import java.util.Iterator;

/* loaded from: classes3.dex */
class k3 {

    /* renamed from: a, reason: collision with root package name */
    private h1 f5539a;

    /* renamed from: b, reason: collision with root package name */
    private w0 f5540b;

    /* renamed from: c, reason: collision with root package name */
    private w1 f5541c;

    /* renamed from: d, reason: collision with root package name */
    private g1 f5542d;

    /* renamed from: e, reason: collision with root package name */
    private m1 f5543e;

    /* renamed from: f, reason: collision with root package name */
    private m1 f5544f;

    /* renamed from: g, reason: collision with root package name */
    private m1 f5545g;

    /* renamed from: h, reason: collision with root package name */
    private x2 f5546h;

    /* renamed from: i, reason: collision with root package name */
    private l3 f5547i;

    /* renamed from: j, reason: collision with root package name */
    private i1 f5548j;

    /* renamed from: k, reason: collision with root package name */
    private i1 f5549k;

    /* renamed from: l, reason: collision with root package name */
    private v1 f5550l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f5551m;

    public k3(x2 x2Var, d0 d0Var, l3 l3Var) {
        w0 w0Var = new w0(d0Var, l3Var);
        this.f5540b = w0Var;
        this.f5541c = new w1(w0Var, d0Var, l3Var);
        this.f5539a = new h1(x2Var, d0Var);
        this.f5550l = new v3(x2Var, d0Var);
        this.f5543e = new m1(x2Var);
        this.f5544f = new m1(x2Var);
        this.f5545g = new m1(x2Var);
        this.f5546h = x2Var;
        this.f5547i = l3Var;
    }

    private v1 d(v0 v0Var) {
        v1 v1Var = this.f5550l;
        while (v1Var != null) {
            String g10 = v0Var.g();
            String first = v0Var.getFirst();
            int h10 = v0Var.h();
            if (first != null) {
                v1Var = v1Var.p(first, g10, h10);
            }
            if (!v0Var.y0()) {
                break;
            }
            v0Var = v0Var.a0(1);
        }
        return v1Var;
    }

    private boolean e(String str) {
        v0 a10 = this.f5540b.a(str);
        v1 h10 = h(a10);
        if (h10 != null) {
            return !a10.y0() ? h10.O(str) : h10.O(a10.getLast());
        }
        return false;
    }

    private boolean f(String str) {
        v0 a10 = this.f5540b.a(str);
        v1 h10 = h(a10);
        if (h10 != null) {
            String last = a10.getLast();
            int h11 = a10.h();
            if (h10.E0(last)) {
                return true;
            }
            return h10.C0(last) && !h10.z0(last, h11).isEmpty();
        }
        return false;
    }

    private boolean g() {
        if (this.f5549k != null) {
            return false;
        }
        return this.f5550l.isEmpty();
    }

    private v1 h(v0 v0Var) {
        return v0Var.y0() ? this.f5550l.P(v0Var.O0(0, 1)) : this.f5550l;
    }

    private void i(t tVar, i1 i1Var, m1 m1Var) {
        v0 c10 = i1Var.c();
        String path = i1Var.getPath();
        v1 v1Var = this.f5550l;
        if (!c10.isEmpty()) {
            v1Var = l(c10);
        }
        this.f5539a.i(i1Var);
        v1Var.K0(i1Var);
        m1Var.put(path, i1Var);
    }

    private void k(t tVar, Annotation annotation, m1 m1Var) {
        i1 h10 = this.f5547i.h(tVar, annotation);
        String path = h10.getPath();
        String name = h10.getName();
        if (m1Var.get(path) != 0) {
            throw new l2("Duplicate annotation of name '%s' on %s", name, tVar);
        }
        i(tVar, h10, m1Var);
    }

    private v1 l(v0 v0Var) {
        v1 P = this.f5550l.P(v0Var);
        return P != null ? P : d(v0Var);
    }

    private void m(t tVar, Annotation annotation) {
        i1 h10 = this.f5547i.h(tVar, annotation);
        v0 c10 = h10.c();
        String path = h10.getPath();
        v1 v1Var = this.f5550l;
        if (!c10.isEmpty()) {
            v1Var = l(c10);
        }
        if (this.f5545g.get(path) != 0) {
            throw new r3("Multiple text annotations in %s", annotation);
        }
        this.f5539a.i(h10);
        v1Var.K0(h10);
        this.f5545g.put(path, h10);
    }

    private void n(t tVar, Annotation annotation, m1 m1Var) {
        for (i1 i1Var : this.f5547i.i(tVar, annotation)) {
            String path = i1Var.getPath();
            String name = i1Var.getName();
            if (m1Var.get(path) != 0) {
                throw new l2("Duplicate annotation of name '%s' on %s", name, i1Var);
            }
            i(tVar, i1Var, m1Var);
        }
    }

    private void p(Class cls, ae.m mVar) {
        if (mVar != null) {
            for (String str : mVar.attributes()) {
                if (!e(str)) {
                    throw new c("Ordered attribute '%s' missing in %s", str, cls);
                }
            }
        }
    }

    private void q(Class cls, ae.m mVar) {
        if (mVar != null) {
            for (String str : mVar.elements()) {
                if (!f(str)) {
                    throw new i0("Ordered element '%s' missing for %s", str, cls);
                }
            }
        }
    }

    private void r(Class cls) {
        if (this.f5550l.isEmpty()) {
            return;
        }
        this.f5550l.I0(cls);
    }

    private void s(Class cls) {
        i1 f10 = this.f5550l.f();
        if (f10 == null) {
            if (this.f5546h.isEmpty()) {
                this.f5551m = g();
            }
        } else {
            if (f10.r()) {
                return;
            }
            if (!this.f5544f.isEmpty()) {
                throw new r3("Elements used with %s in %s", f10, cls);
            }
            if (this.f5550l.N()) {
                throw new r3("Paths used with %s in %s", f10, cls);
            }
        }
    }

    private void t(Class cls) {
        i1 f10 = this.f5550l.f();
        if (f10 == null || !f10.r()) {
            return;
        }
        Object key = f10.getKey();
        Iterator it = this.f5544f.iterator();
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            if (!i1Var.getKey().equals(key)) {
                throw new r3("Elements used with %s in %s", f10, cls);
            }
            Class type = i1Var.k().getType();
            if (type == String.class) {
                throw new r3("Illegal entry of %s with text annotations on %s in %s", type, f10, cls);
            }
        }
        if (this.f5550l.N()) {
            throw new r3("Paths used with %s in %s", f10, cls);
        }
    }

    private void u(Class cls) {
        Iterator it = this.f5544f.iterator();
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            String[] o10 = i1Var.o();
            t n10 = i1Var.n();
            for (String str : o10) {
                Annotation a10 = n10.a();
                i1 i1Var2 = (i1) this.f5544f.get(str);
                if (i1Var.isInline() != i1Var2.isInline()) {
                    throw new w3("Inline must be consistent in %s for %s", a10, n10);
                }
                if (i1Var.e() != i1Var2.e()) {
                    throw new w3("Required must be consistent in %s for %s", a10, n10);
                }
            }
        }
    }

    private void v(t tVar, Annotation annotation) {
        i1 h10 = this.f5547i.h(tVar, annotation);
        if (this.f5548j != null) {
            throw new c("Multiple version annotations in %s", annotation);
        }
        this.f5548j = h10;
    }

    public void a(Class cls) {
        ae.m order = this.f5546h.getOrder();
        if (order != null) {
            this.f5541c.a(this.f5550l, order);
        }
    }

    public j3 b(Class cls) {
        return new j3(this.f5542d, this.f5550l, this.f5548j, this.f5549k, this.f5551m);
    }

    public void c(Class cls) {
        if (this.f5542d == null) {
            this.f5542d = this.f5539a.a();
        }
    }

    public void j(t tVar, Annotation annotation) {
        if (annotation instanceof ae.a) {
            k(tVar, annotation, this.f5543e);
        }
        if (annotation instanceof ae.j) {
            n(tVar, annotation, this.f5544f);
        }
        if (annotation instanceof ae.g) {
            n(tVar, annotation, this.f5544f);
        }
        if (annotation instanceof ae.i) {
            n(tVar, annotation, this.f5544f);
        }
        if (annotation instanceof ae.f) {
            k(tVar, annotation, this.f5544f);
        }
        if (annotation instanceof ae.e) {
            k(tVar, annotation, this.f5544f);
        }
        if (annotation instanceof ae.h) {
            k(tVar, annotation, this.f5544f);
        }
        if (annotation instanceof ae.d) {
            k(tVar, annotation, this.f5544f);
        }
        if (annotation instanceof ae.r) {
            v(tVar, annotation);
        }
        if (annotation instanceof ae.p) {
            m(tVar, annotation);
        }
    }

    public void o(Class cls) {
        ae.m order = this.f5546h.getOrder();
        u(cls);
        q(cls, order);
        p(cls, order);
        r(cls);
        s(cls);
        t(cls);
    }
}
