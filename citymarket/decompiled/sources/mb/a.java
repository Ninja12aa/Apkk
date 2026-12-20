package mb;

/* loaded from: classes3.dex */
public class a extends n0 implements he.a {

    /* renamed from: c, reason: collision with root package name */
    protected Object f31294c;

    /* renamed from: d, reason: collision with root package name */
    protected String f31295d;

    /* renamed from: e, reason: collision with root package name */
    transient Object f31296e;

    protected a(i iVar, String str) {
        super(iVar);
        this.f31294c = null;
        this.f31295d = str;
        P0(true);
        C0(true);
    }

    @Override // mb.n0, he.n
    public String D() {
        return getValue();
    }

    @Override // he.a
    public he.j I() {
        return (he.j) (M0() ? this.f31384a : null);
    }

    @Override // mb.n0, he.n
    public String U() {
        if (V0()) {
            Z0();
        }
        return this.f31295d;
    }

    @Override // mb.n0
    public void Y0(boolean z10, boolean z11) {
        super.Y0(z10, z11);
        if (z11) {
            if (S0()) {
                k1();
            }
            if (D0()) {
                return;
            }
            for (f fVar = (f) this.f31294c; fVar != null; fVar = fVar.f31308d) {
                if (fVar.t0() != 5) {
                    fVar.Y0(z10, true);
                }
            }
        }
    }

    void a1(f fVar) {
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

    void b1(f fVar) {
        f fVar2;
        if (fVar == null || fVar.t0() != 3 || (fVar2 = fVar.f31308d) == null || fVar2.t0() != 3) {
            return;
        }
        J0(false);
    }

    he.n c1(he.n nVar, he.n nVar2, boolean z10) {
        i W0 = W0();
        boolean z11 = W0.f31353u;
        if (nVar.t0() == 11) {
            if (z11) {
                for (he.n firstChild = nVar.getFirstChild(); firstChild != null; firstChild = firstChild.m()) {
                    if (!W0.H1(this, firstChild)) {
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
            k1();
        }
        if (z11) {
            if (O0()) {
                throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            if (nVar.r0() != W0) {
                throw new he.e((short) 4, l.a("http://www.w3.org/dom/DOMTR", "WRONG_DOCUMENT_ERR", null));
            }
            if (!W0.H1(this, nVar)) {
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
        g1();
        W0.G1(this, z10);
        f fVar = (f) nVar;
        n0 X0 = fVar.X0();
        if (X0 != null) {
            X0.l0(fVar);
        }
        f fVar2 = (f) nVar2;
        fVar.f31384a = this;
        fVar.L0(true);
        f fVar3 = (f) this.f31294c;
        if (fVar3 == null) {
            this.f31294c = fVar;
            fVar.E0(true);
            fVar.f31307c = fVar;
        } else if (fVar2 == null) {
            f fVar4 = fVar3.f31307c;
            fVar4.f31308d = fVar;
            fVar.f31307c = fVar4;
            fVar3.f31307c = fVar;
        } else if (nVar2 == fVar3) {
            fVar3.E0(false);
            fVar.f31308d = fVar3;
            fVar.f31307c = fVar3.f31307c;
            fVar3.f31307c = fVar;
            this.f31294c = fVar;
            fVar.E0(true);
        } else {
            f fVar5 = fVar2.f31307c;
            fVar.f31308d = fVar2;
            fVar5.f31308d = fVar;
            fVar2.f31307c = fVar;
            fVar.f31307c = fVar5;
        }
        y0();
        W0.F1(this, fVar, z10);
        a1(fVar);
        return nVar;
    }

    @Override // mb.n0, he.o
    public he.n d(int i10) {
        if (D0()) {
            if (i10 != 0 || this.f31294c == null) {
                return null;
            }
            g1();
            return (he.n) this.f31294c;
        }
        if (i10 < 0) {
            return null;
        }
        f fVar = (f) this.f31294c;
        for (int i11 = 0; i11 < i10 && fVar != null; i11++) {
            fVar = fVar.f31308d;
        }
        return fVar;
    }

    he.n d1(he.n nVar, boolean z10) {
        f fVar;
        f fVar2;
        i W0 = W0();
        if (W0.f31353u) {
            if (O0()) {
                throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
            }
            if (nVar != null && nVar.z() != this) {
                throw new he.e((short) 8, l.a("http://www.w3.org/dom/DOMTR", "NOT_FOUND_ERR", null));
            }
        }
        f fVar3 = (f) nVar;
        W0.P1(this, fVar3, z10);
        Object obj = this.f31294c;
        if (fVar3 == obj) {
            fVar3.E0(false);
            fVar2 = fVar3.f31308d;
            this.f31294c = fVar2;
            if (fVar2 != null) {
                fVar2.E0(true);
                fVar = fVar3.f31307c;
                fVar2.f31307c = fVar;
            }
            f a12 = fVar3.a1();
            fVar3.f31384a = W0;
            fVar3.L0(false);
            fVar3.f31308d = null;
            fVar3.f31307c = null;
            y0();
            W0.O1(this, z10);
            b1(a12);
            return fVar3;
        }
        fVar = fVar3.f31307c;
        f fVar4 = fVar3.f31308d;
        fVar.f31308d = fVar4;
        if (fVar4 != null) {
            fVar4.f31307c = fVar;
            f a122 = fVar3.a1();
            fVar3.f31384a = W0;
            fVar3.L0(false);
            fVar3.f31308d = null;
            fVar3.f31307c = null;
            y0();
            W0.O1(this, z10);
            b1(a122);
            return fVar3;
        }
        fVar2 = (f) obj;
        fVar2.f31307c = fVar;
        f a1222 = fVar3.a1();
        fVar3.f31384a = W0;
        fVar3.L0(false);
        fVar3.f31308d = null;
        fVar3.f31307c = null;
        y0();
        W0.O1(this, z10);
        b1(a1222);
        return fVar3;
    }

    final f e1() {
        g1();
        Object obj = this.f31294c;
        if (obj != null) {
            return ((f) obj).f31307c;
        }
        return null;
    }

    final void f1(f fVar) {
        Object obj = this.f31294c;
        if (obj != null) {
            ((f) obj).f31307c = fVar;
        }
    }

    protected void g1() {
        if (D0()) {
            if (this.f31294c != null) {
                y0 y0Var = (y0) W0().x((String) this.f31294c);
                this.f31294c = y0Var;
                y0Var.E0(true);
                y0Var.f31307c = y0Var;
                y0Var.f31384a = this;
                y0Var.L0(true);
            }
            C0(false);
        }
    }

    @Override // mb.n0, he.n
    public he.n getFirstChild() {
        if (S0()) {
            k1();
        }
        g1();
        return (he.n) this.f31294c;
    }

    @Override // mb.n0, he.o
    public int getLength() {
        if (D0()) {
            return 1;
        }
        int i10 = 0;
        for (f fVar = (f) this.f31294c; fVar != null; fVar = fVar.f31308d) {
            i10++;
        }
        return i10;
    }

    @Override // he.a
    public String getName() {
        if (V0()) {
            Z0();
        }
        return this.f31295d;
    }

    @Override // he.a
    public String getValue() {
        String D;
        if (V0()) {
            Z0();
        }
        if (S0()) {
            k1();
        }
        if (this.f31294c == null) {
            return "";
        }
        if (D0()) {
            return (String) this.f31294c;
        }
        f fVar = (f) this.f31294c;
        String l12 = fVar.t0() == 5 ? ((k0) fVar).l1() : fVar.D();
        f fVar2 = fVar.f31308d;
        if (fVar2 == null || l12 == null) {
            return l12 == null ? "" : l12;
        }
        StringBuffer stringBuffer = new StringBuffer(l12);
        while (fVar2 != null) {
            if (fVar2.t0() == 5) {
                D = ((k0) fVar2).l1();
                if (D == null) {
                    return "";
                }
            } else {
                D = fVar2.D();
            }
            stringBuffer.append(D);
            fVar2 = fVar2.f31308d;
        }
        return stringBuffer.toString();
    }

    @Override // mb.n0, he.n
    public he.n h0() {
        if (S0()) {
            k1();
        }
        return e1();
    }

    public void h1(boolean z10) {
        if (V0()) {
            Z0();
        }
        G0(z10);
    }

    @Override // he.a
    public void i0(String str) {
        String str2;
        y0 y0Var;
        String value;
        i W0 = W0();
        if (W0.f31353u && O0()) {
            throw new he.e((short) 7, l.a("http://www.w3.org/dom/DOMTR", "NO_MODIFICATION_ALLOWED_ERR", null));
        }
        he.j I = I();
        if (V0()) {
            Z0();
        }
        if (S0()) {
            k1();
        }
        if (this.f31294c != null) {
            if (!W0.A1()) {
                if (D0()) {
                    value = (String) this.f31294c;
                } else {
                    value = getValue();
                    f fVar = (f) this.f31294c;
                    fVar.f31307c = null;
                    fVar.E0(false);
                    fVar.f31384a = W0;
                }
                str2 = value;
                this.f31294c = null;
                R0(false);
            } else if (!D0()) {
                str2 = getValue();
                while (true) {
                    Object obj = this.f31294c;
                    if (obj == null) {
                        break;
                    } else {
                        d1((he.n) obj, true);
                    }
                }
            } else {
                Object obj2 = this.f31294c;
                str2 = (String) obj2;
                y0Var = (y0) W0.x((String) obj2);
                this.f31294c = y0Var;
                y0Var.E0(true);
                y0Var.f31307c = y0Var;
                y0Var.f31384a = this;
                y0Var.L0(true);
                C0(false);
                d1(y0Var, true);
                if (H0() && I != null) {
                    W0.N1(str2);
                }
            }
            y0Var = null;
            if (H0()) {
                W0.N1(str2);
            }
        } else {
            str2 = "";
            y0Var = null;
        }
        P0(true);
        if (W0.A1()) {
            if (y0Var == null) {
                y0Var = (y0) W0.x(str);
            } else {
                y0Var.f31303e = str;
            }
            c1(y0Var, null, true);
            C0(false);
            W0.J1(this, str2);
        } else {
            this.f31294c = str;
            C0(true);
            y0();
        }
        if (!H0() || I == null) {
            return;
        }
        W0.M1(str, I);
    }

    public void i1(boolean z10) {
        if (V0()) {
            Z0();
        }
        P0(z10);
    }

    @Override // mb.n0, he.n
    public he.n j(boolean z10) {
        if (S0()) {
            k1();
        }
        a aVar = (a) super.j(z10);
        if (!aVar.D0()) {
            aVar.f31294c = null;
            for (he.n nVar = (he.n) this.f31294c; nVar != null; nVar = nVar.m()) {
                aVar.d0(nVar.j(true));
            }
        }
        aVar.P0(true);
        return aVar;
    }

    public void j1(Object obj) {
        this.f31296e = obj;
    }

    @Override // mb.n0, he.n
    public he.n k0(he.n nVar, he.n nVar2) {
        return c1(nVar, nVar2, false);
    }

    protected void k1() {
        R0(false);
    }

    @Override // mb.n0, he.n
    public he.n l0(he.n nVar) {
        if (D0()) {
            throw new he.e((short) 8, l.a("http://www.w3.org/dom/DOMTR", "NOT_FOUND_ERR", null));
        }
        return d1(nVar, false);
    }

    @Override // mb.n0, he.n
    public void m0(String str) {
        i0(str);
    }

    @Override // mb.n0, he.n
    public he.o o0() {
        if (S0()) {
            k1();
        }
        return this;
    }

    @Override // he.a
    public boolean r() {
        if (V0()) {
            Z0();
        }
        return Q0();
    }

    @Override // mb.n0, he.n
    public short t0() {
        return (short) 2;
    }

    @Override // mb.n0
    public String toString() {
        return getName() + "=\"" + getValue() + "\"";
    }

    @Override // mb.n0, he.n
    public boolean w0() {
        if (S0()) {
            k1();
        }
        return this.f31294c != null;
    }
}
