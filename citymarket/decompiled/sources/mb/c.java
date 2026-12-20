package mb;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class c extends m0 {
    protected c(h0 h0Var, m0 m0Var) {
        super(h0Var);
        if (m0Var != null) {
            a(m0Var);
            if (this.f31381b != null) {
                j(true);
            }
        }
    }

    @Override // mb.m0
    protected void a(m0 m0Var) {
        int size;
        List list = m0Var.f31381b;
        if (list == null || (size = list.size()) == 0) {
            return;
        }
        List list2 = this.f31381b;
        if (list2 == null) {
            this.f31381b = new ArrayList(size);
        } else {
            list2.clear();
        }
        for (int i10 = 0; i10 < size; i10++) {
            n0 n0Var = (n0) list.get(i10);
            n0 n0Var2 = (n0) n0Var.j(true);
            n0Var2.P0(n0Var.Q0());
            this.f31381b.add(n0Var2);
            n0Var2.f31384a = this.f31382c;
            n0Var2.L0(true);
        }
    }

    @Override // mb.m0
    public m0 b(n0 n0Var) {
        c cVar = new c((h0) n0Var, null);
        cVar.j(k());
        cVar.a(this);
        return cVar;
    }

    @Override // mb.m0, he.m
    public he.n e(he.n nVar) {
        boolean z10 = this.f31382c.W0().f31353u;
        a aVar = null;
        if (z10) {
            if (m()) {
                throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            if (nVar.r0() != this.f31382c.W0()) {
                throw new he.e((short) 4, l.a("http://www.w3.org/dom/DOMTR", "WRONG_DOCUMENT_ERR", null));
            }
            if (nVar.t0() != 2) {
                throw new he.e((short) 3, l.a("http://www.w3.org/dom/DOMTR", "HIERARCHY_REQUEST_ERR", null));
            }
        }
        a aVar2 = (a) nVar;
        if (aVar2.M0()) {
            if (!z10 || aVar2.I() == this.f31382c) {
                return nVar;
            }
            throw new he.e((short) 10, l.a("http://www.w3.org/dom/DOMTR", "INUSE_ATTRIBUTE_ERR", null));
        }
        aVar2.f31384a = this.f31382c;
        aVar2.L0(true);
        int h10 = h(aVar2.P(), aVar2.T());
        if (h10 >= 0) {
            aVar = (a) this.f31381b.get(h10);
            this.f31381b.set(h10, nVar);
            aVar.f31384a = this.f31382c.W0();
            aVar.L0(false);
            aVar.P0(true);
        } else {
            int c10 = c(nVar.U(), 0);
            if (c10 >= 0) {
                aVar = (a) this.f31381b.get(c10);
            } else {
                c10 = (-1) - c10;
                if (this.f31381b == null) {
                    this.f31381b = new ArrayList(5);
                }
            }
            this.f31381b.add(c10, nVar);
        }
        this.f31382c.W0().R1(aVar2, aVar);
        if (!aVar2.K0()) {
            this.f31382c.J0(false);
        }
        return aVar;
    }

    @Override // mb.m0, he.m
    public he.n f(he.n nVar) {
        boolean z10 = this.f31382c.W0().f31353u;
        a aVar = null;
        if (z10) {
            if (m()) {
                throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            if (nVar.r0() != this.f31382c.W0()) {
                throw new he.e((short) 4, l.a("http://www.w3.org/dom/DOMTR", "WRONG_DOCUMENT_ERR", null));
            }
            if (nVar.t0() != 2) {
                throw new he.e((short) 3, l.a("http://www.w3.org/dom/DOMTR", "HIERARCHY_REQUEST_ERR", null));
            }
        }
        a aVar2 = (a) nVar;
        if (aVar2.M0()) {
            if (!z10 || aVar2.I() == this.f31382c) {
                return nVar;
            }
            throw new he.e((short) 10, l.a("http://www.w3.org/dom/DOMTR", "INUSE_ATTRIBUTE_ERR", null));
        }
        aVar2.f31384a = this.f31382c;
        aVar2.L0(true);
        int c10 = c(aVar2.U(), 0);
        if (c10 >= 0) {
            aVar = (a) this.f31381b.get(c10);
            this.f31381b.set(c10, nVar);
            aVar.f31384a = this.f31382c.W0();
            aVar.L0(false);
            aVar.P0(true);
        } else {
            int i10 = (-1) - c10;
            if (this.f31381b == null) {
                this.f31381b = new ArrayList(5);
            }
            this.f31381b.add(i10, nVar);
        }
        this.f31382c.W0().R1(aVar2, aVar);
        if (!aVar2.K0()) {
            this.f31382c.J0(false);
        }
        return aVar;
    }
}
