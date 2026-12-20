package mb;

import hc.r;

/* loaded from: classes3.dex */
public class k0 extends v0 implements he.l {

    /* renamed from: h, reason: collision with root package name */
    protected String f31370h;

    /* renamed from: i, reason: collision with root package name */
    protected String f31371i;

    public k0(i iVar, String str) {
        super(iVar);
        this.f31370h = str;
        N0(true);
        R0(true);
    }

    @Override // mb.n0, he.n
    public String U() {
        if (V0()) {
            Z0();
        }
        return this.f31370h;
    }

    @Override // mb.v0, mb.n0
    public void Y0(boolean z10, boolean z11) {
        if (V0()) {
            Z0();
        }
        if (z11) {
            if (S0()) {
                j1();
            }
            for (f fVar = this.f31431f; fVar != null; fVar = fVar.f31308d) {
                fVar.Y0(z10, true);
            }
        }
        N0(z10);
    }

    @Override // mb.v0, mb.f, mb.n0, he.n
    public he.n j(boolean z10) {
        k0 k0Var = (k0) super.j(z10);
        k0Var.Y0(true, z10);
        return k0Var;
    }

    @Override // mb.v0
    protected void j1() {
        he.m S;
        j0 j0Var;
        R0(false);
        he.i k10 = r0().k();
        if (k10 == null || (S = k10.S()) == null || (j0Var = (j0) S.g(U())) == null) {
            return;
        }
        N0(false);
        for (he.n firstChild = j0Var.getFirstChild(); firstChild != null; firstChild = firstChild.m()) {
            k0(firstChild.j(true), null);
        }
        Y0(true, true);
    }

    public String k1() {
        he.m S;
        j0 j0Var;
        if (V0()) {
            Z0();
        }
        String str = this.f31371i;
        if (str == null) {
            he.i k10 = r0().k();
            if (k10 != null && (S = k10.S()) != null && (j0Var = (j0) S.g(U())) != null) {
                return j0Var.k1();
            }
        } else if (str != null && str.length() != 0) {
            try {
                return new hc.r(this.f31371i).toString();
            } catch (r.a unused) {
                return null;
            }
        }
        return this.f31371i;
    }

    protected String l1() {
        String D;
        String D2;
        if (S0()) {
            j1();
        }
        f fVar = this.f31431f;
        if (fVar == null) {
            return "";
        }
        if (fVar.t0() == 5) {
            D = ((k0) this.f31431f).l1();
        } else {
            if (this.f31431f.t0() != 3) {
                return null;
            }
            D = this.f31431f.D();
        }
        if (this.f31431f.f31308d == null) {
            return D;
        }
        StringBuffer stringBuffer = new StringBuffer(D);
        f fVar2 = this.f31431f;
        while (true) {
            fVar2 = fVar2.f31308d;
            if (fVar2 == null) {
                return stringBuffer.toString();
            }
            if (fVar2.t0() == 5) {
                D2 = ((k0) fVar2).l1();
            } else {
                if (fVar2.t0() != 3) {
                    return null;
                }
                D2 = fVar2.D();
            }
            stringBuffer.append(D2);
        }
    }

    public void m1(String str) {
        if (V0()) {
            Z0();
        }
        this.f31371i = str;
    }

    @Override // mb.n0, he.n
    public short t0() {
        return (short) 5;
    }
}
