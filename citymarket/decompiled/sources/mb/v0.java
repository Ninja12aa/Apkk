package mb;

/* loaded from: classes3.dex */
public abstract class v0 extends f {

    /* renamed from: e, reason: collision with root package name */
    protected i f31430e;

    /* renamed from: f, reason: collision with root package name */
    protected f f31431f;

    /* renamed from: g, reason: collision with root package name */
    protected transient o0 f31432g;

    protected v0(i iVar) {
        super(iVar);
        this.f31431f = null;
        this.f31432g = null;
        this.f31430e = iVar;
    }

    private int h1() {
        f fVar;
        int i10 = 0;
        if (this.f31432g == null) {
            if (S0()) {
                j1();
            }
            f fVar2 = this.f31431f;
            if (fVar2 == null) {
                return 0;
            }
            if (fVar2 == f1()) {
                return 1;
            }
            this.f31432g = this.f31430e.B1(this);
        }
        o0 o0Var = this.f31432g;
        if (o0Var.f31387a == -1) {
            int i11 = o0Var.f31388b;
            if (i11 == -1 || (fVar = o0Var.f31389c) == null) {
                fVar = this.f31431f;
            } else {
                i10 = i11;
            }
            while (fVar != null) {
                i10++;
                fVar = fVar.f31308d;
            }
            this.f31432g.f31387a = i10;
        }
        return this.f31432g.f31387a;
    }

    private he.n i1(int i10) {
        if (this.f31432g == null) {
            if (S0()) {
                j1();
            }
            if (this.f31431f == f1()) {
                if (i10 == 0) {
                    return this.f31431f;
                }
                return null;
            }
            this.f31432g = this.f31430e.B1(this);
        }
        o0 o0Var = this.f31432g;
        int i11 = o0Var.f31388b;
        f fVar = o0Var.f31389c;
        boolean z10 = false;
        if (i11 == -1 || fVar == null) {
            if (i10 < 0) {
                return null;
            }
            fVar = this.f31431f;
            i11 = 0;
            while (i11 < i10 && fVar != null) {
                fVar = fVar.f31308d;
                i11++;
            }
            z10 = true;
        } else if (i11 < i10) {
            while (i11 < i10 && fVar != null) {
                i11++;
                fVar = fVar.f31308d;
            }
        } else if (i11 > i10) {
            while (i11 > i10 && fVar != null) {
                i11--;
                fVar = fVar.a1();
            }
        }
        if (z10 || !(fVar == this.f31431f || fVar == f1())) {
            o0 o0Var2 = this.f31432g;
            o0Var2.f31388b = i11;
            o0Var2.f31389c = fVar;
        } else {
            o0 o0Var3 = this.f31432g;
            o0Var3.f31388b = -1;
            o0Var3.f31389c = null;
            this.f31430e.y1(o0Var3);
        }
        return fVar;
    }

    @Override // mb.n0
    i W0() {
        return this.f31430e;
    }

    @Override // mb.n0
    public void Y0(boolean z10, boolean z11) {
        super.Y0(z10, z11);
        if (z11) {
            if (S0()) {
                j1();
            }
            for (f fVar = this.f31431f; fVar != null; fVar = fVar.f31308d) {
                if (fVar.t0() != 5) {
                    fVar.Y0(z10, true);
                }
            }
        }
    }

    void b1(f fVar) {
        if (fVar.t0() == 3) {
            f a12 = fVar.a1();
            f fVar2 = fVar.f31308d;
            if ((a12 == null || a12.t0() != 3) && (fVar2 == null || fVar2.t0() != 3)) {
                return;
            }
        } else if (fVar.K0()) {
            return;
        }
        J0(false);
    }

    void c1(f fVar) {
        f fVar2;
        if (fVar == null || fVar.t0() != 3 || (fVar2 = fVar.f31308d) == null || fVar2.t0() != 3) {
            return;
        }
        J0(false);
    }

    @Override // mb.n0, he.o
    public he.n d(int i10) {
        return i1(i10);
    }

    he.n d1(he.n nVar, he.n nVar2, boolean z10) {
        boolean z11 = this.f31430e.f31353u;
        if (nVar.t0() == 11) {
            if (z11) {
                for (he.n firstChild = nVar.getFirstChild(); firstChild != null; firstChild = firstChild.m()) {
                    if (!this.f31430e.H1(this, firstChild)) {
                        throw new he.e((short) 3, l.a("http://www.w3.org/dom/DOMTR", "HIERARCHY_REQUEST_ERR", null));
                    }
                }
            }
            while (nVar.w0()) {
                k0(nVar.getFirstChild(), nVar2);
            }
            return nVar;
        }
        if (nVar == nVar2) {
            he.n m10 = nVar2.m();
            l0(nVar);
            k0(nVar, m10);
            return nVar;
        }
        if (S0()) {
            j1();
        }
        if (z11) {
            if (O0()) {
                throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            he.g r02 = nVar.r0();
            i iVar = this.f31430e;
            if (r02 != iVar && nVar != iVar) {
                throw new he.e((short) 4, l.a("http://www.w3.org/dom/DOMTR", "WRONG_DOCUMENT_ERR", null));
            }
            if (!iVar.H1(this, nVar)) {
                throw new he.e((short) 3, l.a("http://www.w3.org/dom/DOMTR", "HIERARCHY_REQUEST_ERR", null));
            }
            if (nVar2 != null && nVar2.z() != this) {
                throw new he.e((short) 8, l.a("http://www.w3.org/dom/DOMTR", "NOT_FOUND_ERR", null));
            }
            n0 n0Var = this;
            boolean z12 = true;
            while (z12 && n0Var != null) {
                z12 = nVar != n0Var;
                n0Var = n0Var.X0();
            }
            if (!z12) {
                throw new he.e((short) 3, l.a("http://www.w3.org/dom/DOMTR", "HIERARCHY_REQUEST_ERR", null));
            }
        }
        this.f31430e.G1(this, z10);
        f fVar = (f) nVar;
        n0 X0 = fVar.X0();
        if (X0 != null) {
            X0.l0(fVar);
        }
        f fVar2 = (f) nVar2;
        fVar.f31384a = this;
        fVar.L0(true);
        f fVar3 = this.f31431f;
        if (fVar3 == null) {
            this.f31431f = fVar;
            fVar.E0(true);
            fVar.f31307c = fVar;
        } else if (fVar2 == null) {
            f fVar4 = fVar3.f31307c;
            fVar4.f31308d = fVar;
            fVar.f31307c = fVar4;
            fVar3.f31307c = fVar;
        } else if (nVar2 == fVar3) {
            fVar3.E0(false);
            f fVar5 = this.f31431f;
            fVar.f31308d = fVar5;
            fVar.f31307c = fVar5.f31307c;
            fVar5.f31307c = fVar;
            this.f31431f = fVar;
            fVar.E0(true);
        } else {
            f fVar6 = fVar2.f31307c;
            fVar.f31308d = fVar2;
            fVar6.f31308d = fVar;
            fVar2.f31307c = fVar;
            fVar.f31307c = fVar6;
        }
        y0();
        o0 o0Var = this.f31432g;
        if (o0Var != null) {
            int i10 = o0Var.f31387a;
            if (i10 != -1) {
                o0Var.f31387a = i10 + 1;
            }
            if (o0Var.f31388b != -1) {
                if (o0Var.f31389c == fVar2) {
                    o0Var.f31389c = fVar;
                } else {
                    o0Var.f31388b = -1;
                }
            }
        }
        this.f31430e.F1(this, fVar, z10);
        b1(fVar);
        return nVar;
    }

    he.n e1(he.n nVar, boolean z10) {
        f fVar;
        i W0 = W0();
        if (W0.f31353u) {
            if (O0()) {
                throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            if (nVar != null && nVar.z() != this) {
                throw new he.e((short) 8, l.a("http://www.w3.org/dom/DOMTR", "NOT_FOUND_ERR", null));
            }
        }
        f fVar2 = (f) nVar;
        W0.P1(this, fVar2, z10);
        f a12 = fVar2.a1();
        o0 o0Var = this.f31432g;
        if (o0Var != null) {
            int i10 = o0Var.f31387a;
            if (i10 != -1) {
                o0Var.f31387a = i10 - 1;
            }
            int i11 = o0Var.f31388b;
            if (i11 != -1) {
                if (o0Var.f31389c == fVar2) {
                    o0Var.f31388b = i11 - 1;
                    o0Var.f31389c = a12;
                } else {
                    o0Var.f31388b = -1;
                }
            }
        }
        f fVar3 = this.f31431f;
        if (fVar2 == fVar3) {
            fVar2.E0(false);
            f fVar4 = fVar2.f31308d;
            this.f31431f = fVar4;
            if (fVar4 != null) {
                fVar4.E0(true);
                fVar3 = this.f31431f;
                fVar = fVar2.f31307c;
                fVar3.f31307c = fVar;
            }
            fVar2.f31384a = W0;
            fVar2.L0(false);
            fVar2.f31308d = null;
            fVar2.f31307c = null;
            y0();
            W0.O1(this, z10);
            c1(a12);
            return fVar2;
        }
        fVar = fVar2.f31307c;
        f fVar5 = fVar2.f31308d;
        fVar.f31308d = fVar5;
        if (fVar5 != null) {
            fVar5.f31307c = fVar;
            fVar2.f31384a = W0;
            fVar2.L0(false);
            fVar2.f31308d = null;
            fVar2.f31307c = null;
            y0();
            W0.O1(this, z10);
            c1(a12);
            return fVar2;
        }
        fVar3.f31307c = fVar;
        fVar2.f31384a = W0;
        fVar2.L0(false);
        fVar2.f31308d = null;
        fVar2.f31307c = null;
        y0();
        W0.O1(this, z10);
        c1(a12);
        return fVar2;
    }

    final f f1() {
        f fVar = this.f31431f;
        if (fVar != null) {
            return fVar.f31307c;
        }
        return null;
    }

    final void g1(f fVar) {
        f fVar2 = this.f31431f;
        if (fVar2 != null) {
            fVar2.f31307c = fVar;
        }
    }

    @Override // mb.n0, he.n
    public he.n getFirstChild() {
        if (S0()) {
            j1();
        }
        return this.f31431f;
    }

    @Override // mb.n0, he.o
    public int getLength() {
        return h1();
    }

    @Override // mb.n0, he.n
    public he.n h0() {
        if (S0()) {
            j1();
        }
        return f1();
    }

    @Override // mb.f, mb.n0, he.n
    public he.n j(boolean z10) {
        if (S0()) {
            j1();
        }
        v0 v0Var = (v0) super.j(z10);
        v0Var.f31430e = this.f31430e;
        v0Var.f31431f = null;
        v0Var.f31432g = null;
        if (z10) {
            for (f fVar = this.f31431f; fVar != null; fVar = fVar.f31308d) {
                v0Var.d0(fVar.j(true));
            }
        }
        return v0Var;
    }

    protected void j1() {
        R0(false);
    }

    @Override // mb.n0, he.n
    public he.n k0(he.n nVar, he.n nVar2) {
        return d1(nVar, nVar2, false);
    }

    @Override // mb.n0, he.n
    public he.n l0(he.n nVar) {
        return e1(nVar, false);
    }

    @Override // mb.n0, he.n
    public he.o o0() {
        if (S0()) {
            j1();
        }
        return this;
    }

    @Override // mb.n0, he.n
    public he.g r0() {
        return this.f31430e;
    }

    @Override // mb.n0, he.n
    public boolean w0() {
        if (S0()) {
            j1();
        }
        return this.f31431f != null;
    }
}
