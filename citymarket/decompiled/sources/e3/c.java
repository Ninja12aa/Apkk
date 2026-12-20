package e3;

import java.lang.ref.WeakReference;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private boolean f27065a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f27066b;

    /* renamed from: c, reason: collision with root package name */
    private o3.c f27067c;

    /* renamed from: d, reason: collision with root package name */
    private final transient e f27068d = new e();

    /* renamed from: e, reason: collision with root package name */
    private final TreeMap f27069e;

    /* renamed from: f, reason: collision with root package name */
    private final TreeMap f27070f;

    /* renamed from: g, reason: collision with root package name */
    private final TreeMap f27071g;

    /* renamed from: h, reason: collision with root package name */
    private final x3.l f27072h;

    /* renamed from: i, reason: collision with root package name */
    private final TreeMap f27073i;

    /* renamed from: j, reason: collision with root package name */
    private final TreeMap f27074j;

    /* renamed from: k, reason: collision with root package name */
    private final TreeMap f27075k;

    /* renamed from: l, reason: collision with root package name */
    private final TreeMap f27076l;

    /* renamed from: m, reason: collision with root package name */
    private final TreeMap f27077m;

    /* renamed from: n, reason: collision with root package name */
    private final TreeMap f27078n;

    /* renamed from: o, reason: collision with root package name */
    private final x3.l f27079o;

    /* renamed from: p, reason: collision with root package name */
    private final x3.l f27080p;

    /* renamed from: q, reason: collision with root package name */
    private i3.a f27081q;

    /* renamed from: r, reason: collision with root package name */
    private j3.b f27082r;

    /* renamed from: s, reason: collision with root package name */
    private x4.b f27083s;

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final C0201c f27084a;

        /* renamed from: b, reason: collision with root package name */
        private final String f27085b;

        /* renamed from: c, reason: collision with root package name */
        private WeakReference f27086c;

        private b(C0201c c0201c, b0 b0Var) {
            this.f27084a = c0201c;
            this.f27085b = b0Var.getName();
            this.f27086c = new WeakReference(b0Var);
        }

        public b0 a() {
            b0 b0Var = (b0) this.f27086c.get();
            if (b0Var != null) {
                return b0Var;
            }
            Iterator<E> it = this.f27084a.a().j().iterator();
            while (it.hasNext()) {
                b0 b0Var2 = (b0) it.next();
                if (b0Var2.getName().equalsIgnoreCase(this.f27085b)) {
                    this.f27086c = new WeakReference(b0Var2);
                    return b0Var2;
                }
            }
            return b0Var;
        }
    }

    /* renamed from: e3.c$c, reason: collision with other inner class name */
    private static class C0201c {

        /* renamed from: a, reason: collision with root package name */
        private final d f27087a;

        /* renamed from: b, reason: collision with root package name */
        private final String f27088b;

        /* renamed from: c, reason: collision with root package name */
        private WeakReference f27089c;

        private C0201c(d dVar, c0 c0Var) {
            this.f27087a = dVar;
            this.f27088b = c0Var.getName();
            this.f27089c = new WeakReference(c0Var);
        }

        public c0 a() {
            c0 c0Var = (c0) this.f27089c.get();
            if (c0Var != null) {
                return c0Var;
            }
            for (c0 c0Var2 : ((x0) this.f27087a.b()).c()) {
                if (c0Var2.getName().equalsIgnoreCase(this.f27088b)) {
                    this.f27089c = new WeakReference(c0Var2);
                    return c0Var2;
                }
            }
            return c0Var;
        }
    }

    private class d {

        /* renamed from: a, reason: collision with root package name */
        private final l3.i f27090a;

        /* renamed from: b, reason: collision with root package name */
        private final String f27091b;

        /* renamed from: c, reason: collision with root package name */
        private final String f27092c;

        /* renamed from: d, reason: collision with root package name */
        private WeakReference f27093d;

        /* renamed from: e, reason: collision with root package name */
        private f0 f27094e;

        /* renamed from: f, reason: collision with root package name */
        private String f27095f;

        private d(f0 f0Var, l3.i iVar, String str) {
            this.f27090a = iVar;
            this.f27091b = f0Var.getName();
            this.f27092c = str;
            this.f27093d = new WeakReference(f0Var);
            this.f27095f = null;
            if (f0Var instanceof x0) {
                x0 x0Var = (x0) f0Var;
                if (x0Var.a() != null) {
                    this.f27095f = x0Var.a().getName();
                }
            }
            if (str == null) {
                this.f27094e = f0Var;
            }
        }

        public String a() {
            return this.f27095f;
        }

        public f0 b() {
            f0 f0Var = (f0) this.f27093d.get();
            if (f0Var == null) {
                f0Var = this.f27090a.k(u3.g0.f34456a.i(), this.f27092c);
                f0Var.setName(this.f27091b);
                this.f27093d = new WeakReference(f0Var);
            }
            if (this.f27092c != null) {
                c.this.f27068d.put(this.f27092c, f0Var);
            }
            return f0Var;
        }
    }

    private static class e extends androidx.collection.e {
        public e() {
            super(8);
        }
    }

    public c() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        this.f27069e = new TreeMap(comparator);
        this.f27070f = new TreeMap(comparator);
        this.f27071g = new TreeMap(comparator);
        this.f27072h = new x3.l();
        this.f27073i = new TreeMap(comparator);
        this.f27074j = new TreeMap(comparator);
        this.f27075k = new TreeMap(comparator);
        this.f27076l = new TreeMap(comparator);
        this.f27077m = new TreeMap(comparator);
        this.f27078n = new TreeMap(comparator);
        this.f27079o = new x3.l();
        this.f27080p = new x3.l();
        this.f27081q = new i3.a();
        this.f27082r = new j3.b();
    }

    private void d() {
        Iterator it = this.f27078n.values().iterator();
        while (it.hasNext()) {
            ((p3.l) it.next()).a();
        }
    }

    private a0 m(Class cls, String str) {
        a0 a0Var = (a0) this.f27072h.get(str);
        if (cls.isInstance(a0Var)) {
            return (a0) cls.cast(a0Var);
        }
        return null;
    }

    public boolean A() {
        return this.f27065a;
    }

    public boolean B() {
        return this.f27066b;
    }

    public e3.d C(e3.d dVar) {
        return (e3.d) this.f27075k.put(dVar.getName(), dVar);
    }

    public void D(t0 t0Var) {
        this.f27073i.put(t0Var.getName(), t0Var);
    }

    public void E(String str, String str2) {
        this.f27077m.put(str, str2);
    }

    public v F(v vVar) {
        return (v) this.f27076l.put(vVar.getName(), vVar);
    }

    public void G(a0 a0Var) {
        this.f27072h.put(a0Var.getName(), a0Var);
    }

    public void H(f0 f0Var, l3.i iVar, String str) {
        d dVar = new d(f0Var, iVar, str);
        this.f27069e.put(f0Var.getName(), dVar);
        if (f0Var instanceof x0) {
            for (c0 c0Var : ((x0) f0Var).c()) {
                C0201c c0201c = new C0201c(dVar, c0Var);
                this.f27071g.put(c0Var.getName(), c0201c);
                Iterator<E> it = c0Var.j().iterator();
                while (it.hasNext()) {
                    b0 b0Var = (b0) it.next();
                    this.f27070f.put(b0Var.getName(), new b(c0201c, b0Var));
                    h().a(b0Var);
                }
            }
        }
    }

    public void I(f0 f0Var, l3.i iVar, String str) {
        H(f0Var, iVar, str);
    }

    public void J(o3.c cVar) {
        this.f27067c = cVar;
    }

    public void K(s0 s0Var) {
        this.f27074j.put(s0Var.getName(), s0Var);
    }

    public p3.l L(p3.l lVar) {
        return (p3.l) this.f27078n.put(lVar.j(), lVar);
    }

    public void M(String str, String str2) {
        this.f27079o.put(str.toLowerCase(), str2);
        d();
    }

    public void N(i3.a aVar) {
        this.f27081q = aVar;
    }

    public void O(j3.b bVar) {
        this.f27082r = bVar;
    }

    public void P(boolean z10) {
        this.f27065a = z10;
    }

    public void Q(boolean z10) {
        this.f27066b = z10;
    }

    public void R(String str, String str2) {
        this.f27080p.put(str.toLowerCase(), str2);
        d();
    }

    public void b() {
        this.f27079o.clear();
    }

    public void c(String str) {
        this.f27080p.remove(str.toLowerCase());
        d();
    }

    public e3.d e(String str) {
        return (e3.d) this.f27075k.get(str);
    }

    public t0 f(String str) {
        return (t0) this.f27073i.get(str);
    }

    public j0 g(String str, String str2) {
        return f(str).h(str2);
    }

    public x4.b h() {
        if (this.f27083s == null) {
            this.f27083s = new x4.b(u3.g0.f34456a.get().k());
        }
        return this.f27083s;
    }

    public b0 i(String str) {
        b bVar;
        if (x3.v.d(str) && (bVar = (b) this.f27070f.get(str)) != null) {
            return bVar.a();
        }
        return null;
    }

    public c0 j(String str) {
        C0201c c0201c;
        if (x3.v.d(str) && (c0201c = (C0201c) this.f27071g.get(str)) != null) {
            return c0201c.a();
        }
        return null;
    }

    public String k(String str) {
        return (String) this.f27077m.get(str);
    }

    public v l(String str) {
        return (v) this.f27076l.get(str);
    }

    public a0 n(String str) {
        return m(a0.class, str);
    }

    public i3.a o() {
        return this.f27081q;
    }

    public j3.b p() {
        return this.f27082r;
    }

    public f0 q(String str) {
        d dVar;
        if (x3.v.d(str) && (dVar = (d) this.f27069e.get(str)) != null) {
            return dVar.b();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String r(String str) {
        return (String) (this.f27080p.containsKey(str) ? this.f27080p : this.f27079o).get(str);
    }

    public f0 s(String str) {
        return q(str);
    }

    public o3.c t() {
        o3.c cVar = this.f27067c;
        if (cVar != null) {
            return cVar;
        }
        if (!u3.g0.f34456a.get().Y()) {
            u3.g0.f34465j.c("Settings have not been loaded. Returning empty settings.");
        }
        return o3.c.a();
    }

    public o0 u(String str) {
        return (o0) m(o0.class, str);
    }

    public s0 v(String str) {
        return (s0) this.f27074j.get(str);
    }

    public p3.l w(String str) {
        return (p3.l) this.f27078n.get(str);
    }

    public h0 x(String str) {
        v0 e10;
        if (!x3.v.d(str)) {
            return null;
        }
        c0 j10 = j(str);
        if (j10 != null) {
            return j10;
        }
        f0 q10 = q(str);
        if (!(q10 instanceof x0)) {
            return q10 instanceof g ? (g) q10 : j10;
        }
        x0 x0Var = (x0) q10;
        return (x0Var.g().size() == 0 || (e10 = x0Var.e(0)) == null) ? j10 : e10.b() != null ? e10.b() : e10.a() != null ? e10.a() : j10;
    }

    public x0 y(String str) {
        for (d dVar : this.f27069e.values()) {
            if (dVar.a() != null && dVar.a().equalsIgnoreCase(str)) {
                return (x0) dVar.b();
            }
        }
        return null;
    }

    public boolean z() {
        return this.f27073i.size() > 0;
    }
}
