package mb;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class m0 implements he.m, Serializable {

    /* renamed from: a, reason: collision with root package name */
    protected short f31380a;

    /* renamed from: b, reason: collision with root package name */
    protected List f31381b;

    /* renamed from: c, reason: collision with root package name */
    protected n0 f31382c;

    protected m0(n0 n0Var) {
        this.f31382c = n0Var;
    }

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
            n0 n0Var = (n0) m0Var.f31381b.get(i10);
            n0 n0Var2 = (n0) n0Var.j(true);
            n0Var2.P0(n0Var.Q0());
            this.f31381b.add(n0Var2);
        }
    }

    public m0 b(n0 n0Var) {
        m0 m0Var = new m0(n0Var);
        m0Var.a(this);
        return m0Var;
    }

    protected int c(String str, int i10) {
        List list = this.f31381b;
        int i11 = 0;
        if (list != null) {
            int size = list.size() - 1;
            while (i10 <= size) {
                i11 = (i10 + size) / 2;
                int compareTo = str.compareTo(((he.n) this.f31381b.get(i11)).U());
                if (compareTo == 0) {
                    return i11;
                }
                if (compareTo < 0) {
                    size = i11 - 1;
                } else {
                    i10 = i11 + 1;
                }
            }
            if (i10 > i11) {
                i11 = i10;
            }
        }
        return (-1) - i11;
    }

    @Override // he.m
    public he.n d(int i10) {
        List list = this.f31381b;
        if (list == null || i10 >= list.size()) {
            return null;
        }
        return (he.n) this.f31381b.get(i10);
    }

    @Override // he.m
    public he.n e(he.n nVar) {
        i W0 = this.f31382c.W0();
        n0 n0Var = null;
        if (W0.f31353u) {
            if (m()) {
                throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            if (nVar.r0() != W0) {
                throw new he.e((short) 4, l.a("http://www.w3.org/dom/DOMTR", "WRONG_DOCUMENT_ERR", null));
            }
        }
        int h10 = h(nVar.P(), nVar.T());
        if (h10 >= 0) {
            n0 n0Var2 = (n0) this.f31381b.get(h10);
            this.f31381b.set(h10, nVar);
            return n0Var2;
        }
        int c10 = c(nVar.U(), 0);
        if (c10 >= 0) {
            n0Var = (n0) this.f31381b.get(c10);
        } else {
            c10 = (-1) - c10;
            if (this.f31381b == null) {
                this.f31381b = new ArrayList(5);
            }
        }
        this.f31381b.add(c10, nVar);
        return n0Var;
    }

    @Override // he.m
    public he.n f(he.n nVar) {
        i W0 = this.f31382c.W0();
        if (W0.f31353u) {
            if (m()) {
                throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            if (nVar.r0() != W0) {
                throw new he.e((short) 4, l.a("http://www.w3.org/dom/DOMTR", "WRONG_DOCUMENT_ERR", null));
            }
        }
        int c10 = c(nVar.U(), 0);
        if (c10 >= 0) {
            n0 n0Var = (n0) this.f31381b.get(c10);
            this.f31381b.set(c10, nVar);
            return n0Var;
        }
        int i10 = (-1) - c10;
        if (this.f31381b == null) {
            this.f31381b = new ArrayList(5);
        }
        this.f31381b.add(i10, nVar);
        return null;
    }

    @Override // he.m
    public he.n g(String str) {
        int c10 = c(str, 0);
        if (c10 < 0) {
            return null;
        }
        return (he.n) this.f31381b.get(c10);
    }

    @Override // he.m
    public int getLength() {
        List list = this.f31381b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    protected int h(String str, String str2) {
        List list = this.f31381b;
        if (list == null || str2 == null) {
            return -1;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            n0 n0Var = (n0) this.f31381b.get(i10);
            String P = n0Var.P();
            String T = n0Var.T();
            if (str == null) {
                if (P == null && (str2.equals(T) || (T == null && str2.equals(n0Var.U())))) {
                    return i10;
                }
            } else if (str.equals(P) && str2.equals(T)) {
                return i10;
            }
        }
        return -1;
    }

    public he.n i(String str, String str2) {
        int h10 = h(str, str2);
        if (h10 < 0) {
            return null;
        }
        return (he.n) this.f31381b.get(h10);
    }

    final void j(boolean z10) {
        this.f31380a = (short) (z10 ? this.f31380a | 4 : this.f31380a & (-5));
    }

    final boolean k() {
        return (this.f31380a & 4) != 0;
    }

    final void l(boolean z10) {
        this.f31380a = (short) (z10 ? this.f31380a | 1 : this.f31380a & (-2));
    }

    final boolean m() {
        return (this.f31380a & 1) != 0;
    }

    void n(boolean z10, boolean z11) {
        List list;
        l(z10);
        if (!z11 || (list = this.f31381b) == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            ((n0) this.f31381b.get(size)).Y0(z10, z11);
        }
    }
}
