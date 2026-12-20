package be;

import java.util.Iterator;

/* loaded from: classes3.dex */
class q implements x {

    /* renamed from: a, reason: collision with root package name */
    private final b2 f5600a;

    /* renamed from: b, reason: collision with root package name */
    private final o2 f5601b;

    /* renamed from: c, reason: collision with root package name */
    private final z f5602c;

    /* renamed from: d, reason: collision with root package name */
    private final v2 f5603d;

    /* renamed from: e, reason: collision with root package name */
    private final w f5604e;

    /* renamed from: f, reason: collision with root package name */
    private final de.f f5605f;

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        protected final q f5606a;

        /* renamed from: b, reason: collision with root package name */
        protected final z f5607b;

        /* renamed from: c, reason: collision with root package name */
        protected final z2 f5608c;

        /* renamed from: d, reason: collision with root package name */
        protected final d1 f5609d;

        public b(q qVar, z zVar, z2 z2Var, d1 d1Var) {
            this.f5606a = qVar;
            this.f5607b = zVar;
            this.f5608c = z2Var;
            this.f5609d = d1Var;
        }

        public Object a(ee.m mVar) {
            Object d1Var = this.f5609d.getInstance();
            a3 i10 = this.f5608c.i();
            this.f5609d.b(d1Var);
            this.f5606a.v(mVar, d1Var, this.f5608c);
            this.f5606a.r(mVar, d1Var, i10);
            this.f5606a.k(mVar, d1Var, i10);
            this.f5606a.m(mVar, d1Var, i10);
            this.f5607b.l0(d1Var);
            return d1Var;
        }
    }

    private class c extends b {
        private c(q qVar, z zVar, z2 z2Var, d1 d1Var) {
            super(qVar, zVar, z2Var, d1Var);
        }

        private Object b(ee.m mVar) {
            Object b10 = this.f5608c.h().b(this.f5607b);
            this.f5609d.b(b10);
            this.f5607b.l0(b10);
            return b10;
        }

        @Override // be.q.b
        public Object a(ee.m mVar) {
            a3 i10 = this.f5608c.i();
            this.f5606a.v(mVar, null, this.f5608c);
            this.f5606a.r(mVar, null, i10);
            this.f5606a.k(mVar, null, i10);
            this.f5606a.m(mVar, null, i10);
            return b(mVar);
        }
    }

    public q(w wVar, de.f fVar) {
        this(wVar, fVar, null);
    }

    private b g(z2 z2Var, d1 d1Var) {
        return z2Var.h().a() ? new b(this, this.f5602c, z2Var, d1Var) : new c(this, this.f5602c, z2Var, d1Var);
    }

    private Object h(ee.m mVar, d1 d1Var, Class cls) {
        z2 d10 = this.f5604e.d(cls);
        h a10 = d10.a();
        Object a11 = g(d10, d1Var).a(mVar);
        a10.c(a11);
        a10.a(a11);
        d1Var.b(a11);
        return p(mVar, a11, a10);
    }

    private void i(ee.m mVar, Object obj, z2 z2Var) {
        a3 i10 = z2Var.i();
        v(mVar, obj, z2Var);
        q(mVar, obj, i10);
    }

    private void j(ee.m mVar, Object obj, a3 a3Var, m1 m1Var) {
        String b10 = a3Var.b(mVar.getName());
        i1 l10 = m1Var.l(b10);
        if (l10 != null) {
            n(mVar, obj, l10);
            return;
        }
        ee.x position = mVar.getPosition();
        Class l11 = this.f5604e.l(this.f5605f, obj);
        if (m1Var.o(this.f5604e) && this.f5603d.c()) {
            throw new be.c("Attribute '%s' does not have a match in %s at %s", b10, l11, position);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(ee.m mVar, Object obj, a3 a3Var) {
        ee.u e10 = mVar.e();
        m1 e11 = a3Var.e();
        Iterator it = e10.iterator();
        while (it.hasNext()) {
            ee.m b10 = mVar.b((String) it.next());
            if (b10 != null) {
                j(b10, obj, a3Var, e11);
            }
        }
        w(mVar, e11, obj);
    }

    private void l(ee.m mVar, Object obj, a3 a3Var, m1 m1Var) {
        String d02 = a3Var.d0(mVar.getName());
        i1 l10 = m1Var.l(d02);
        if (l10 == null) {
            l10 = this.f5602c.r(d02);
        }
        if (l10 != null) {
            s(mVar, obj, m1Var, l10);
            return;
        }
        ee.x position = mVar.getPosition();
        Class l11 = this.f5604e.l(this.f5605f, obj);
        if (m1Var.o(this.f5604e) && this.f5603d.c()) {
            throw new i0("Element '%s' does not have a match in %s at %s", d02, l11, position);
        }
        mVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(ee.m mVar, Object obj, a3 a3Var) {
        m1 n10 = a3Var.n();
        while (true) {
            ee.m next = mVar.getNext();
            if (next == null) {
                w(mVar, n10, obj);
                return;
            }
            a3 G = a3Var.G(next.getName());
            if (G != null) {
                q(next, obj, G);
            } else {
                l(next, obj, a3Var, n10);
            }
        }
    }

    private Object n(ee.m mVar, Object obj, i1 i1Var) {
        Object t10 = t(mVar, obj, i1Var);
        if (t10 == null) {
            ee.x position = mVar.getPosition();
            Class l10 = this.f5604e.l(this.f5605f, obj);
            if (i1Var.e() && this.f5603d.c()) {
                throw new y3("Empty value for %s in %s at %s", i1Var, l10, position);
            }
        } else if (t10 != i1Var.p(this.f5604e)) {
            this.f5602c.v0(i1Var, t10);
        }
        return t10;
    }

    private Object o(ee.m mVar, d1 d1Var) {
        Class type = d1Var.getType();
        Object c10 = this.f5601b.c(mVar, type);
        if (type != null) {
            d1Var.b(c10);
        }
        return c10;
    }

    private Object p(ee.m mVar, Object obj, h hVar) {
        if (obj == null) {
            return obj;
        }
        ee.x position = mVar.getPosition();
        Object b10 = hVar.b(obj);
        Class type = this.f5605f.getType();
        Class<?> cls = b10.getClass();
        if (type.isAssignableFrom(cls)) {
            return b10;
        }
        throw new i0("Type %s does not match %s at %s", cls, type, position);
    }

    private void q(ee.m mVar, Object obj, a3 a3Var) {
        r(mVar, obj, a3Var);
        k(mVar, obj, a3Var);
        m(mVar, obj, a3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(ee.m mVar, Object obj, a3 a3Var) {
        i1 f10 = a3Var.f();
        if (f10 != null) {
            n(mVar, obj, f10);
        }
    }

    private void s(ee.m mVar, Object obj, m1 m1Var, i1 i1Var) {
        Object n10 = n(mVar, obj, i1Var);
        for (String str : i1Var.o()) {
            m1Var.l(str);
        }
        if (i1Var.isInline()) {
            this.f5602c.v0(i1Var, n10);
        }
    }

    private Object t(ee.m mVar, Object obj, i1 i1Var) {
        Object obj2;
        x q10 = i1Var.q(this.f5604e);
        if (i1Var.d()) {
            z3 u02 = this.f5602c.u0(i1Var);
            t n10 = i1Var.n();
            if (u02 != null) {
                return q10.a(mVar, u02.b());
            }
            if (obj != null && (obj2 = n10.get(obj)) != null) {
                return q10.a(mVar, obj2);
            }
        }
        return q10.b(mVar);
    }

    private void u(ee.m mVar, Object obj, i1 i1Var) {
        Object n10 = n(mVar, obj, i1Var);
        Class type = this.f5605f.getType();
        if (n10 != null) {
            Double valueOf = Double.valueOf(this.f5604e.j(type).revision());
            if (n10.equals(this.f5603d)) {
                return;
            }
            this.f5603d.a(valueOf, n10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(ee.m mVar, Object obj, z2 z2Var) {
        i1 e10 = z2Var.e();
        Class type = this.f5605f.getType();
        if (e10 != null) {
            ee.m mVar2 = (ee.m) mVar.e().a(e10.getName());
            if (mVar2 != null) {
                u(mVar2, obj, e10);
                return;
            }
            ae.r j10 = this.f5604e.j(type);
            Double valueOf = Double.valueOf(this.f5603d.b());
            Double valueOf2 = Double.valueOf(j10.revision());
            this.f5602c.v0(e10, valueOf);
            this.f5603d.a(valueOf2, valueOf);
        }
    }

    private void w(ee.m mVar, m1 m1Var, Object obj) {
        Class l10 = this.f5604e.l(this.f5605f, obj);
        ee.x position = mVar.getPosition();
        Iterator it = m1Var.iterator();
        while (it.hasNext()) {
            i1 i1Var = (i1) it.next();
            if (i1Var.e() && this.f5603d.c()) {
                throw new y3("Unable to satisfy %s for %s at %s", i1Var, l10, position);
            }
            Object p10 = i1Var.p(this.f5604e);
            if (p10 != null) {
                this.f5602c.v0(i1Var, p10);
            }
        }
    }

    @Override // be.x
    public Object a(ee.m mVar, Object obj) {
        z2 d10 = this.f5604e.d(obj.getClass());
        h a10 = d10.a();
        i(mVar, obj, d10);
        this.f5602c.l0(obj);
        a10.c(obj);
        a10.a(obj);
        return p(mVar, obj, a10);
    }

    @Override // be.x
    public Object b(ee.m mVar) {
        d1 f10 = this.f5600a.f(mVar);
        Class type = f10.getType();
        return f10.a() ? f10.getInstance() : this.f5604e.k(type) ? o(mVar, f10) : h(mVar, f10, type);
    }

    public q(w wVar, de.f fVar, Class cls) {
        this.f5600a = new b2(wVar, fVar, cls);
        this.f5601b = new o2(wVar, fVar);
        this.f5602c = new m();
        this.f5603d = new v2();
        this.f5604e = wVar;
        this.f5605f = fVar;
    }
}
