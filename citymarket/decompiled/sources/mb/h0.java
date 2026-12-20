package mb;

/* loaded from: classes3.dex */
public class h0 extends v0 implements he.j {

    /* renamed from: h, reason: collision with root package name */
    protected String f31337h;

    /* renamed from: i, reason: collision with root package name */
    protected c f31338i;

    public h0(i iVar, String str) {
        super(iVar);
        this.f31337h = str;
        T0(true);
    }

    @Override // he.j
    public he.a E(he.a aVar) {
        if (V0()) {
            Z0();
        }
        if (this.f31430e.f31353u) {
            if (O0()) {
                throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            if (aVar.r0() != this.f31430e) {
                throw new he.e((short) 4, l.a("http://www.w3.org/dom/DOMTR", "WRONG_DOCUMENT_ERR", null));
            }
        }
        if (this.f31338i == null) {
            this.f31338i = new c(this, null);
        }
        return (he.a) this.f31338i.e(aVar);
    }

    @Override // he.j
    public he.a M(he.a aVar) {
        if (V0()) {
            Z0();
        }
        if (this.f31430e.f31353u) {
            if (O0()) {
                throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            if (aVar.r0() != this.f31430e) {
                throw new he.e((short) 4, l.a("http://www.w3.org/dom/DOMTR", "WRONG_DOCUMENT_ERR", null));
            }
        }
        if (this.f31338i == null) {
            this.f31338i = new c(this, null);
        }
        return (he.a) this.f31338i.f(aVar);
    }

    @Override // mb.n0, he.n
    public String U() {
        if (V0()) {
            Z0();
        }
        return this.f31337h;
    }

    @Override // mb.v0, mb.n0
    public void Y0(boolean z10, boolean z11) {
        super.Y0(z10, z11);
        c cVar = this.f31338i;
        if (cVar != null) {
            cVar.n(z10, true);
        }
    }

    @Override // mb.n0
    protected void Z0() {
        T0(false);
        boolean A1 = this.f31430e.A1();
        this.f31430e.U1(false);
        m1();
        this.f31430e.U1(A1);
    }

    @Override // he.j
    public String b(String str) {
        he.a aVar;
        if (V0()) {
            Z0();
        }
        c cVar = this.f31338i;
        return (cVar == null || (aVar = (he.a) cVar.g(str)) == null) ? "" : aVar.getValue();
    }

    @Override // he.j
    public he.a c0(String str, String str2) {
        if (V0()) {
            Z0();
        }
        c cVar = this.f31338i;
        if (cVar == null) {
            return null;
        }
        return (he.a) cVar.i(str, str2);
    }

    @Override // mb.n0, he.n
    public he.m e() {
        if (V0()) {
            Z0();
        }
        if (this.f31338i == null) {
            this.f31338i = new c(this, null);
        }
        return this.f31338i;
    }

    @Override // he.j
    public void f0(String str, String str2, String str3) {
        String substring;
        String substring2;
        if (this.f31430e.f31353u && O0()) {
            throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
        }
        if (V0()) {
            Z0();
        }
        int indexOf = str2.indexOf(58);
        if (indexOf < 0) {
            substring2 = str2;
            substring = null;
        } else {
            substring = str2.substring(0, indexOf);
            substring2 = str2.substring(indexOf + 1);
        }
        he.a c02 = c0(str, substring2);
        if (c02 == null) {
            he.a X = r0().X(str, str2);
            if (this.f31338i == null) {
                this.f31338i = new c(this, null);
            }
            X.m0(str3);
            this.f31338i.e(X);
            return;
        }
        if (c02 instanceof b) {
            b bVar = (b) c02;
            if (substring != null) {
                substring2 = substring + ":" + substring2;
            }
            bVar.f31295d = substring2;
        } else {
            c02 = ((i) r0()).q1(str, str2, substring2);
            this.f31338i.e(c02);
        }
        c02.m0(str3);
    }

    @Override // mb.v0, mb.f, mb.n0, he.n
    public he.n j(boolean z10) {
        h0 h0Var = (h0) super.j(z10);
        c cVar = this.f31338i;
        if (cVar != null) {
            h0Var.f31338i = (c) cVar.b(h0Var);
        }
        return h0Var;
    }

    protected m0 k1() {
        g0 g0Var;
        f0 f0Var = (f0) this.f31430e.k();
        if (f0Var == null || (g0Var = (g0) f0Var.k1().g(U())) == null) {
            return null;
        }
        return (m0) g0Var.e();
    }

    public void l1(he.a aVar, boolean z10) {
        if (V0()) {
            Z0();
        }
        if (this.f31430e.f31353u) {
            if (O0()) {
                throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            if (aVar.I() != this) {
                throw new he.e((short) 8, l.a("http://www.w3.org/dom/DOMTR", "NOT_FOUND_ERR", null));
            }
        }
        ((a) aVar).G0(z10);
        if (z10) {
            this.f31430e.M1(aVar.getValue(), this);
        } else {
            this.f31430e.N1(aVar.getValue());
        }
    }

    protected void m1() {
        m0 k12 = k1();
        if (k12 != null) {
            this.f31338i = new c(this, k12);
        }
    }

    @Override // he.j
    public String n(String str, String str2) {
        he.a aVar;
        if (V0()) {
            Z0();
        }
        c cVar = this.f31338i;
        return (cVar == null || (aVar = (he.a) cVar.i(str, str2)) == null) ? "" : aVar.getValue();
    }

    @Override // he.j
    public he.a n0(String str) {
        if (V0()) {
            Z0();
        }
        c cVar = this.f31338i;
        if (cVar == null) {
            return null;
        }
        return (he.a) cVar.g(str);
    }

    @Override // he.j
    public void p0(String str, String str2) {
        if (this.f31430e.f31353u && O0()) {
            throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
        }
        if (V0()) {
            Z0();
        }
        he.a n02 = n0(str);
        if (n02 != null) {
            n02.m0(str2);
            return;
        }
        he.a q02 = r0().q0(str);
        if (this.f31338i == null) {
            this.f31338i = new c(this, null);
        }
        q02.m0(str2);
        this.f31338i.f(q02);
    }

    @Override // mb.n0, he.n
    public short t0() {
        return (short) 1;
    }
}
