package C0;

import v0.C1372o;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f1030a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1031b;

    /* renamed from: c, reason: collision with root package name */
    public int f1032c;

    /* renamed from: d, reason: collision with root package name */
    public int f1033d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1034e;

    /* renamed from: f, reason: collision with root package name */
    public Object f1035f;

    public static boolean g(t0 t0Var) {
        return t0Var.getState() != 0;
    }

    public static void k(t0 t0Var, long j9) {
        t0Var.t();
        if (t0Var instanceof U0.f) {
            U0.f fVar = (U0.f) t0Var;
            AbstractC1506a.i(fVar.f848A);
            fVar.f6747X = j9;
        }
    }

    public void a(t0 t0Var, C0019l c0019l) {
        AbstractC1506a.i(((t0) this.f1034e) == t0Var || ((t0) this.f1035f) == t0Var);
        if (g(t0Var)) {
            if (t0Var == ((t0) c0019l.f940e)) {
                c0019l.f941f = null;
                c0019l.f940e = null;
                c0019l.f936a = true;
            }
            if (t0Var.getState() == 2) {
                t0Var.stop();
            }
            t0Var.d();
        }
    }

    public int b() {
        boolean g2 = g((t0) this.f1034e);
        t0 t0Var = (t0) this.f1035f;
        return (g2 ? 1 : 0) + ((t0Var == null || !g(t0Var)) ? 0 : 1);
    }

    public t0 c(C0007a0 c0007a0) {
        if (c0007a0 == null) {
            return null;
        }
        S0.j0[] j0VarArr = c0007a0.f793c;
        int i9 = this.f1032c;
        if (j0VarArr[i9] == null) {
            return null;
        }
        t0 t0Var = (t0) this.f1034e;
        if (t0Var.r() == j0VarArr[i9]) {
            return t0Var;
        }
        t0 t0Var2 = (t0) this.f1035f;
        if (t0Var2 == null || t0Var2.r() != j0VarArr[i9]) {
            return null;
        }
        return t0Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r9.w() >= r1.e()) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean d(C0007a0 c0007a0, t0 t0Var) {
        if (t0Var != null) {
            S0.j0[] j0VarArr = c0007a0.f793c;
            int i9 = this.f1032c;
            S0.j0 j0Var = j0VarArr[i9];
            if (t0Var.r() != null) {
                if (t0Var.r() == j0Var) {
                    if (j0Var != null && !t0Var.i()) {
                        C0007a0 c0007a02 = c0007a0.m;
                        if (c0007a0.f797g.f814g) {
                            if (c0007a02 != null) {
                                if (c0007a02.f795e) {
                                    if (!(t0Var instanceof U0.f)) {
                                        if (!(t0Var instanceof M0.b)) {
                                        }
                                    }
                                    return true;
                                }
                            }
                        }
                    }
                }
                C0007a0 c0007a03 = c0007a0.m;
                if (c0007a03 == null || c0007a03.f793c[i9] != t0Var.r()) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean e() {
        int i9 = this.f1033d;
        return i9 == 2 || i9 == 4 || i9 == 3;
    }

    public boolean f() {
        int i9 = this.f1033d;
        if (i9 == 0 || i9 == 2 || i9 == 4) {
            return g((t0) this.f1034e);
        }
        t0 t0Var = (t0) this.f1035f;
        t0Var.getClass();
        return t0Var.getState() != 0;
    }

    public void h(boolean z8) {
        if (z8) {
            if (this.f1030a) {
                ((t0) this.f1034e).a();
                this.f1030a = false;
                return;
            }
            return;
        }
        if (this.f1031b) {
            t0 t0Var = (t0) this.f1035f;
            t0Var.getClass();
            t0Var.a();
            this.f1031b = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int i(t0 t0Var, C0007a0 c0007a0, V0.u uVar, C0019l c0019l) {
        t0 t0Var2;
        int i9;
        if (t0Var == null || t0Var.getState() == 0 || (t0Var == (t0Var2 = (t0) this.f1034e) && ((i9 = this.f1033d) == 2 || i9 == 4))) {
            return 1;
        }
        if (t0Var == ((t0) this.f1035f) && this.f1033d == 3) {
            return 1;
        }
        S0.j0 r9 = t0Var.r();
        S0.j0[] j0VarArr = c0007a0.f793c;
        int i10 = this.f1032c;
        Object[] objArr = r9 != j0VarArr[i10];
        boolean b9 = uVar.b(i10);
        if (!b9 || objArr != false) {
            if (!t0Var.y()) {
                V0.r rVar = uVar.f7021c[i10];
                int length = rVar != null ? rVar.length() : 0;
                C1372o[] c1372oArr = new C1372o[length];
                for (int i11 = 0; i11 < length; i11++) {
                    rVar.getClass();
                    c1372oArr[i11] = rVar.c(i11);
                }
                S0.j0 j0Var = c0007a0.f793c[i10];
                j0Var.getClass();
                t0Var.u(c1372oArr, j0Var, c0007a0.e(), c0007a0.f804p, c0007a0.f797g.f808a);
                return 3;
            }
            if (!t0Var.b()) {
                return 0;
            }
            a(t0Var, c0019l);
            if (!b9 || e()) {
                h(t0Var == t0Var2);
                return 1;
            }
        }
        return 1;
    }

    public void j() {
        if (!g((t0) this.f1034e)) {
            h(true);
        }
        t0 t0Var = (t0) this.f1035f;
        if (t0Var == null || t0Var.getState() != 0) {
            return;
        }
        h(false);
    }

    public void l() {
        t0 t0Var = (t0) this.f1034e;
        if (t0Var.getState() == 1 && this.f1033d != 4) {
            t0Var.start();
            return;
        }
        t0 t0Var2 = (t0) this.f1035f;
        if (t0Var2 == null || t0Var2.getState() != 1 || this.f1033d == 3) {
            return;
        }
        t0Var2.start();
    }
}
