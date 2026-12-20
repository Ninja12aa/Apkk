package e3;

import g3.q;
import java.util.List;

/* loaded from: classes.dex */
public class s0 extends q implements q3.c {

    /* renamed from: h, reason: collision with root package name */
    private t0 f27207h;

    /* renamed from: i, reason: collision with root package name */
    private j0 f27208i;

    public s0(t3.b bVar) {
        super(bVar);
    }

    private void N0(j0 j0Var, t3.a aVar) {
        for (int i10 = 0; i10 < aVar.length(); i10++) {
            t3.b M = aVar.M(i10);
            t3.a d10 = M.d("Items");
            boolean a10 = M.a("IsCollection");
            String l10 = M.l("JsonNullSerialization");
            if (d10 != null) {
                j0 j0Var2 = new j0(this);
                j0Var2.w1(j0Var);
                j0Var2.setName(M.getString("Name"));
                j0Var2.h1(a10);
                j0Var2.t1(M.l("CollectionItemName"));
                j0Var2.i1(l10);
                j0Var.f27143t.add(j0Var2);
                N0(j0Var2, d10);
            } else {
                r3.k kVar = new r3.k();
                kVar.g0(M);
                h hVar = new h(f3.c.a(kVar.z0()));
                hVar.h1(a10);
                hVar.i1(l10);
                j0Var.f27142s.add(hVar);
                hVar.g0(M);
            }
        }
    }

    public j0 O0(String str) {
        return P0().getName().equalsIgnoreCase(str) ? P0() : P0().p1(str);
    }

    public j0 P0() {
        if (this.f27208i == null) {
            this.f27208i = new j0(this);
        }
        return this.f27208i;
    }

    @Override // e3.q, e3.g0
    public boolean W() {
        return false;
    }

    @Override // q3.c
    public boolean d() {
        return P0().d();
    }

    @Override // r3.k
    public void g0(t3.b bVar) {
        j0 P0 = P0();
        P0.setName(bVar.getString("Name"));
        P0.h1(bVar.a("IsCollection"));
        P0.t1(bVar.l("CollectionItemName"));
        P0.i1(bVar.l("JsonNullSerialization"));
        N0(P0, bVar.e("Items"));
    }

    @Override // q3.c
    public List getItems() {
        return P0().l1();
    }

    @Override // e3.q, e3.g0
    public int getLength() {
        return 0;
    }

    @Override // e3.q, e3.g0
    public String getType() {
        return "gx_sdt";
    }

    @Override // q3.c
    public h h(String str) {
        return P0().k1(str);
    }

    @Override // q3.c
    public t0 i() {
        if (this.f27207h == null) {
            t0 t0Var = new t0(getName());
            t0Var.f27214c = P0();
            this.f27207h = t0Var;
        }
        return this.f27207h;
    }

    @Override // e3.q, e3.g0
    public int l() {
        return 0;
    }

    @Override // e3.q, e3.g0
    public boolean n(Object obj) {
        if (!(obj instanceof r3.b)) {
            return obj instanceof List ? ((List) obj).size() == 0 : obj == null;
        }
        r3.b bVar = (r3.b) obj;
        for (h hVar : this.f27208i.f27142s) {
            if (!hVar.n(bVar.a(hVar.getName()))) {
                return false;
            }
        }
        for (j0 j0Var : this.f27208i.f27143t) {
            if (!j0Var.n(bVar.t0(j0Var.getName()))) {
                return false;
            }
        }
        return true;
    }

    @Override // e3.q, e3.g0
    public Object v0(boolean z10) {
        if (z10 || d()) {
            r3.f fVar = new r3.f(i());
            fVar.H(q.a.SDT);
            return fVar;
        }
        r3.b f10 = r3.d.f(i());
        f10.initialize();
        return f10;
    }
}
