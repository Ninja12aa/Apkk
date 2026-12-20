package be;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
class h1 {

    /* renamed from: b, reason: collision with root package name */
    private g1 f5464b;

    /* renamed from: g, reason: collision with root package name */
    private x2 f5469g;

    /* renamed from: h, reason: collision with root package name */
    private d0 f5470h;

    /* renamed from: a, reason: collision with root package name */
    private List f5463a = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private o f5468f = new o();

    /* renamed from: c, reason: collision with root package name */
    private m1 f5465c = new m1();

    /* renamed from: d, reason: collision with root package name */
    private m1 f5466d = new m1();

    /* renamed from: e, reason: collision with root package name */
    private m1 f5467e = new m1();

    public h1(x2 x2Var, d0 d0Var) {
        this.f5469g = x2Var;
        this.f5470h = d0Var;
    }

    private g1 b(d0 d0Var) {
        if (this.f5464b == null) {
            this.f5464b = e(d0Var);
        }
        return this.f5464b;
    }

    private boolean c(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str2 == str || str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private y d(e3 e3Var) {
        g3 g3Var = new g3(e3Var);
        if (e3Var != null) {
            this.f5463a.add(g3Var);
        }
        return g3Var;
    }

    private g1 e(d0 d0Var) {
        e3 a10 = this.f5469g.a();
        return new i(this.f5463a, a10 != null ? new g3(a10) : null, this.f5469g.c(), d0Var);
    }

    private f2 f(f2 f2Var) {
        i1 k10 = k(f2Var);
        if (k10 != null) {
            return new g(f2Var, k10);
        }
        return null;
    }

    private void g(d0 d0Var) {
        Iterator it = this.f5469g.q().iterator();
        while (it.hasNext()) {
            h((e3) it.next());
        }
    }

    private void h(e3 e3Var) {
        e3 e3Var2 = new e3(e3Var);
        Iterator it = e3Var.iterator();
        while (it.hasNext()) {
            f2 f10 = f((f2) it.next());
            if (f10 != null) {
                e3Var2.l(f10);
            }
        }
        d(e3Var2);
    }

    private void j(i1 i1Var, m1 m1Var) {
        String name = i1Var.getName();
        String path = i1Var.getPath();
        if (!m1Var.containsKey(name)) {
            m1Var.put(name, i1Var);
        } else if (!((i1) m1Var.get(name)).getPath().equals(name)) {
            m1Var.remove(name);
        }
        m1Var.put(path, i1Var);
    }

    private i1 k(f2 f2Var) {
        return l(f2Var, f2Var.i() ? this.f5465c : f2Var.j() ? this.f5467e : this.f5466d);
    }

    private i1 l(f2 f2Var, m1 m1Var) {
        String name = f2Var.getName();
        i1 i1Var = (i1) m1Var.get(f2Var.getPath());
        return i1Var == null ? (i1) m1Var.get(name) : i1Var;
    }

    private void m(d0 d0Var) {
        for (f2 f2Var : this.f5469g.c().l()) {
            i1 k10 = k(f2Var);
            String path = f2Var.getPath();
            if (k10 == null) {
                throw new r("Parameter '%s' does not have a match in %s", path, d0Var);
            }
            t(k10, f2Var);
        }
        p();
    }

    private void n(i1 i1Var, f2 f2Var) {
        Annotation a10 = i1Var.a();
        Annotation a11 = f2Var.a();
        String name = f2Var.getName();
        if (this.f5468f.a(a10, a11)) {
            return;
        }
        Class<? extends Annotation> annotationType = a10.annotationType();
        Class<? extends Annotation> annotationType2 = a11.annotationType();
        if (!annotationType.equals(annotationType2)) {
            throw new r("Annotation %s does not match %s for '%s' in %s", annotationType2, annotationType, name, f2Var);
        }
    }

    private void o(i1 i1Var, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e3 a10 = ((y) it.next()).a();
            t n10 = i1Var.n();
            Object key = i1Var.getKey();
            if (n10.isReadOnly() && a10.q(key) == null) {
                it.remove();
            }
        }
    }

    private void p() {
        List c10 = this.f5464b.c();
        if (this.f5464b.a()) {
            q(this.f5466d);
            q(this.f5465c);
        }
        if (c10.isEmpty()) {
            return;
        }
        r(this.f5466d, c10);
        r(this.f5465c, c10);
    }

    private void q(m1 m1Var) {
        Iterator it = m1Var.iterator();
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            if (i1Var != null && i1Var.n().isReadOnly()) {
                throw new r("Default constructor can not accept read only %s in %s", i1Var, this.f5470h);
            }
        }
    }

    private void r(m1 m1Var, List list) {
        Iterator it = m1Var.iterator();
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            if (i1Var != null) {
                o(i1Var, list);
            }
        }
        if (list.isEmpty()) {
            throw new r("No constructor accepts all read only values in %s", this.f5470h);
        }
    }

    private void s(i1 i1Var, f2 f2Var) {
        String name;
        String[] m10 = i1Var.m();
        String name2 = f2Var.getName();
        if (c(m10, name2) || name2 == (name = i1Var.getName())) {
            return;
        }
        if (name2 == null || name == null) {
            throw new r("Annotation does not match %s for '%s' in %s", i1Var, name2, f2Var);
        }
        if (!name2.equals(name)) {
            throw new r("Annotation does not match %s for '%s' in %s", i1Var, name2, f2Var);
        }
    }

    private void t(i1 i1Var, f2 f2Var) {
        t n10 = i1Var.n();
        String name = f2Var.getName();
        if (!l3.o(f2Var.getType(), n10.getType())) {
            throw new r("Type is not compatible with %s for '%s' in %s", i1Var, name, f2Var);
        }
        s(i1Var, f2Var);
        n(i1Var, f2Var);
    }

    public g1 a() {
        if (this.f5464b == null) {
            g(this.f5470h);
            b(this.f5470h);
            m(this.f5470h);
        }
        return this.f5464b;
    }

    public void i(i1 i1Var) {
        j(i1Var, i1Var.i() ? this.f5465c : i1Var.j() ? this.f5467e : this.f5466d);
    }
}
