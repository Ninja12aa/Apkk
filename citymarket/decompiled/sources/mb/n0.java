package mb;

import java.io.Serializable;
import java.util.Hashtable;

/* loaded from: classes3.dex */
public abstract class n0 implements he.n, he.o, ie.c, Cloneable, Serializable {

    /* renamed from: a, reason: collision with root package name */
    protected n0 f31384a;

    /* renamed from: b, reason: collision with root package name */
    protected short f31385b;

    protected n0(i iVar) {
        this.f31384a = iVar;
    }

    protected Hashtable A0() {
        return W0().C1(this);
    }

    final void C0(boolean z10) {
        this.f31385b = (short) (z10 ? this.f31385b | 128 : this.f31385b & (-129));
    }

    @Override // he.n
    public String D() {
        return null;
    }

    final boolean D0() {
        return (this.f31385b & 128) != 0;
    }

    final void E0(boolean z10) {
        this.f31385b = (short) (z10 ? this.f31385b | 16 : this.f31385b & (-17));
    }

    final boolean F0() {
        return (this.f31385b & 16) != 0;
    }

    final void G0(boolean z10) {
        this.f31385b = (short) (z10 ? this.f31385b | 512 : this.f31385b & (-513));
    }

    final boolean H0() {
        return (this.f31385b & 512) != 0;
    }

    final void I0(boolean z10) {
        this.f31385b = (short) (z10 ? this.f31385b | 64 : this.f31385b & (-65));
    }

    final void J0(boolean z10) {
        n0 n0Var;
        if (!z10 && K0() && (n0Var = this.f31384a) != null) {
            n0Var.J0(false);
        }
        this.f31385b = (short) (z10 ? this.f31385b | 256 : this.f31385b & (-257));
    }

    final boolean K0() {
        return (this.f31385b & 256) != 0;
    }

    final void L0(boolean z10) {
        this.f31385b = (short) (z10 ? this.f31385b | 8 : this.f31385b & (-9));
    }

    final boolean M0() {
        return (this.f31385b & 8) != 0;
    }

    final void N0(boolean z10) {
        this.f31385b = (short) (z10 ? this.f31385b | 1 : this.f31385b & (-2));
    }

    final boolean O0() {
        return (this.f31385b & 1) != 0;
    }

    @Override // he.n
    public String P() {
        return null;
    }

    final void P0(boolean z10) {
        this.f31385b = (short) (z10 ? this.f31385b | 32 : this.f31385b & (-33));
    }

    final boolean Q0() {
        return (this.f31385b & 32) != 0;
    }

    public final void R0(boolean z10) {
        this.f31385b = (short) (z10 ? this.f31385b | 4 : this.f31385b & (-5));
    }

    final boolean S0() {
        return (this.f31385b & 4) != 0;
    }

    @Override // he.n
    public String T() {
        return null;
    }

    final void T0(boolean z10) {
        this.f31385b = (short) (z10 ? this.f31385b | 2 : this.f31385b & (-3));
    }

    @Override // he.n
    public abstract String U();

    final boolean V0() {
        return (this.f31385b & 2) != 0;
    }

    i W0() {
        return M0() ? this.f31384a.W0() : (i) this.f31384a;
    }

    n0 X0() {
        return null;
    }

    public void Y0(boolean z10, boolean z11) {
        if (V0()) {
            Z0();
        }
        N0(z10);
    }

    protected void Z0() {
        T0(false);
    }

    public he.n d(int i10) {
        return null;
    }

    @Override // he.n
    public he.n d0(he.n nVar) {
        return k0(nVar, null);
    }

    @Override // he.n
    public he.m e() {
        return null;
    }

    @Override // he.n
    public String g() {
        return null;
    }

    @Override // he.n
    public he.n g0() {
        return null;
    }

    @Override // he.n
    public he.n getFirstChild() {
        return null;
    }

    public int getLength() {
        return 0;
    }

    @Override // he.n
    public he.n h0() {
        return null;
    }

    @Override // he.n
    public he.n j(boolean z10) {
        if (V0()) {
            Z0();
        }
        try {
            n0 n0Var = (n0) clone();
            n0Var.f31384a = W0();
            n0Var.L0(false);
            n0Var.N0(false);
            W0().k1(this, n0Var, (short) 1);
            return n0Var;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException("**Internal Error**" + e10);
        }
    }

    @Override // he.n
    public he.n k0(he.n nVar, he.n nVar2) {
        throw new he.e((short) 3, l.a("http://www.w3.org/dom/DOMTR", "HIERARCHY_REQUEST_ERR", null));
    }

    @Override // he.n
    public he.n l0(he.n nVar) {
        throw new he.e((short) 8, l.a("http://www.w3.org/dom/DOMTR", "NOT_FOUND_ERR", null));
    }

    @Override // he.n
    public he.n m() {
        return null;
    }

    @Override // he.n
    public void m0(String str) {
    }

    @Override // he.n
    public he.o o0() {
        return this;
    }

    @Override // he.n
    public he.g r0() {
        return M0() ? this.f31384a.W0() : (he.g) this.f31384a;
    }

    @Override // he.n
    public abstract short t0();

    public String toString() {
        return "[" + U() + ": " + D() + "]";
    }

    @Override // he.n
    public boolean w0() {
        return false;
    }

    protected void y0() {
        W0().y0();
    }

    @Override // he.n
    public he.n z() {
        return null;
    }

    public boolean z0(ie.a aVar) {
        return W0().x1(this, aVar);
    }
}
