package be;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
class j {

    /* renamed from: a, reason: collision with root package name */
    private a2 f5485a = new a2();

    /* renamed from: b, reason: collision with root package name */
    private s f5486b;

    /* renamed from: c, reason: collision with root package name */
    private b1 f5487c;

    /* renamed from: d, reason: collision with root package name */
    private b1 f5488d;

    /* renamed from: e, reason: collision with root package name */
    private b1 f5489e;

    /* renamed from: f, reason: collision with root package name */
    private b1 f5490f;

    /* renamed from: g, reason: collision with root package name */
    private b1 f5491g;

    /* renamed from: h, reason: collision with root package name */
    private b1 f5492h;

    /* renamed from: i, reason: collision with root package name */
    private l3 f5493i;

    /* renamed from: j, reason: collision with root package name */
    private ae.n f5494j;

    /* renamed from: k, reason: collision with root package name */
    private ae.m f5495k;

    public j(d0 d0Var, l3 l3Var) {
        this.f5486b = new s(d0Var, l3Var);
        this.f5493i = l3Var;
        y(d0Var);
    }

    private void a(d0 d0Var) {
        ae.k i10 = d0Var.i();
        if (i10 != null) {
            this.f5485a.b(i10);
        }
    }

    private void b(Method method) {
        if (this.f5487c == null) {
            this.f5487c = h(method);
        }
    }

    private void c(Method method) {
        if (this.f5490f == null) {
            this.f5490f = h(method);
        }
    }

    private void d(d0 d0Var) {
        if (this.f5494j == null) {
            this.f5494j = d0Var.k();
        }
        if (this.f5495k == null) {
            this.f5495k = d0Var.getOrder();
        }
    }

    private b1 h(Method method) {
        boolean r10 = r(method);
        if (!method.isAccessible()) {
            method.setAccessible(true);
        }
        return new b1(method, r10);
    }

    private boolean r(Method method) {
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (parameterTypes.length == 1) {
            return Map.class.equals(parameterTypes[0]);
        }
        return false;
    }

    private void s(d0 d0Var) {
        Iterator it = d0Var.q().iterator();
        while (it.hasNext()) {
            t((o1) it.next());
        }
    }

    private void t(o1 o1Var) {
        Annotation[] a10 = o1Var.a();
        Method b10 = o1Var.b();
        for (Annotation annotation : a10) {
            if (annotation instanceof n) {
                b(b10);
            }
            if (annotation instanceof x3) {
                z(b10);
            }
            if (annotation instanceof k2) {
                v(b10);
            }
            if (annotation instanceof p) {
                c(b10);
            }
            if (annotation instanceof t2) {
                w(b10);
            }
            if (annotation instanceof u2) {
                x(b10);
            }
        }
    }

    private void u(d0 d0Var) {
        ae.l m10 = d0Var.m();
        ae.k i10 = d0Var.i();
        if (i10 != null) {
            this.f5485a.a(i10);
        }
        if (m10 != null) {
            for (ae.k kVar : m10.value()) {
                this.f5485a.a(kVar);
            }
        }
    }

    private void v(Method method) {
        if (this.f5489e == null) {
            this.f5489e = h(method);
        }
    }

    private void w(Method method) {
        if (this.f5491g == null) {
            this.f5491g = h(method);
        }
    }

    private void x(Method method) {
        if (this.f5492h == null) {
            this.f5492h = h(method);
        }
    }

    private void y(d0 d0Var) {
        ae.c h10 = d0Var.h();
        Class type = d0Var.getType();
        while (type != null) {
            d0 d10 = this.f5493i.d(type, h10);
            u(d10);
            s(d10);
            d(d10);
            type = d10.p();
        }
        a(d0Var);
    }

    private void z(Method method) {
        if (this.f5488d == null) {
            this.f5488d = h(method);
        }
    }

    public b1 e() {
        return this.f5487c;
    }

    public b1 f() {
        return this.f5490f;
    }

    public a0 g() {
        return this.f5485a;
    }

    public ae.m i() {
        return this.f5495k;
    }

    public h2 j() {
        return this.f5486b.a();
    }

    public b1 k() {
        return this.f5489e;
    }

    public b1 l() {
        return this.f5491g;
    }

    public b1 m() {
        return this.f5492h;
    }

    public ae.n n() {
        return this.f5494j;
    }

    public e3 o() {
        return this.f5486b.b();
    }

    public List p() {
        return this.f5486b.c();
    }

    public b1 q() {
        return this.f5488d;
    }
}
