package e3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class s extends r3.k implements c0 {

    /* renamed from: g, reason: collision with root package name */
    private b0 f27199g;

    /* renamed from: h, reason: collision with root package name */
    private final n f27200h = new n();

    /* renamed from: i, reason: collision with root package name */
    private final List f27201i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private final n3.e f27202j = new n3.e(this);

    /* renamed from: k, reason: collision with root package name */
    private final List f27203k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    private final List f27204l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    private final List f27205m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    private final x3.l f27206n = new x3.l();

    private static k3.b0 N0(String str, List list) {
        ArrayList arrayList;
        if (list == null || list.size() == 0) {
            return k3.b0.c();
        }
        if (str == null || str.equals("")) {
            arrayList = new ArrayList(list);
        } else {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                k3.v vVar = (k3.v) it.next();
                if (vVar.t().equalsIgnoreCase(str)) {
                    vVar.a();
                    arrayList.add(vVar);
                }
            }
        }
        return x3.n.c(arrayList);
    }

    @Override // e3.h0
    public List E() {
        return this.f27204l;
    }

    @Override // e3.c0
    public boolean M() {
        return super.R("@showAds");
    }

    public h O0(String str) {
        if (z() != null) {
            return z().l(str);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k3.v P0(String str) {
        k3.b0 b0Var = (k3.b0) this.f27206n.get(str);
        if (b0Var == null) {
            b0Var = N0(str, this.f27203k);
            this.f27206n.put(str, b0Var);
        }
        return b0Var.a();
    }

    public void Q0(b0 b0Var) {
        this.f27199g = b0Var;
    }

    @Override // e3.h0
    public u0 U(String str) {
        String c10 = i.c(str);
        for (u0 u0Var : E()) {
            if (u0Var.getName().equalsIgnoreCase(c10)) {
                return u0Var;
            }
        }
        return null;
    }

    @Override // e3.h0
    public String Y() {
        return g().getName();
    }

    @Override // e3.c0
    public List a0() {
        return this.f27203k;
    }

    @Override // e3.h0
    public List c() {
        return this.f27201i;
    }

    @Override // e3.c0
    public k3.v d0(short s10) {
        k3.v P0 = P0(s10 == 0 ? "View" : "Edit");
        return P0 == null ? P0("") : P0;
    }

    @Override // e3.h0
    public a f(String str) {
        return y.a(this.f27205m, str);
    }

    @Override // e3.c0
    public n3.e f0() {
        return this.f27202j;
    }

    @Override // r3.k
    public void g0(t3.b bVar) {
        super.g0(bVar);
        C0();
    }

    @Override // e3.h0
    public String getCaption() {
        return u3.g0.f34463h.d(k("@caption"));
    }

    @Override // e3.d0
    public f3.b h0() {
        return g().d().h0();
    }

    public t0 i() {
        if (z() != null) {
            return z().i();
        }
        return null;
    }

    @Override // e3.c0
    public n j() {
        return this.f27200h;
    }

    @Override // e3.h0
    public i0 l0() {
        return g().d();
    }

    @Override // e3.h0
    public boolean r() {
        if (!u3.g0.f34456a.get().b0() || g().d().Y0()) {
            return false;
        }
        String l10 = u3.g0.f34456a.get().l();
        return l10 == null || !l10.equalsIgnoreCase(g().getName());
    }

    @Override // e3.h0
    public a s() {
        return f("ClientStart");
    }

    @Override // e3.c0
    public List t() {
        return this.f27205m;
    }

    public String toString() {
        return getName();
    }

    @Override // e3.c0
    public b0 z() {
        return this.f27199g;
    }
}
