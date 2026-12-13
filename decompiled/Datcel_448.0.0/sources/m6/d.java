package m6;

import N1.g0;
import l5.g;

/* loaded from: classes.dex */
public final class d extends g {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14268d;

    public d(b bVar, boolean z8) {
        super(bVar);
        this.f14268d = z8;
    }

    public final g0 A() {
        C0994a c0994a = new C0994a();
        C0994a c0994a2 = new C0994a();
        C0994a c0994a3 = new C0994a();
        C0994a c0994a4 = new C0994a();
        g0[] g0VarArr = (g0[]) this.f14179c;
        for (g0 g0Var : g0VarArr) {
            if (g0Var != null) {
                g0Var.c();
                int i9 = g0Var.f4579e % 30;
                int i10 = g0Var.f4580f;
                if (!this.f14268d) {
                    i10 += 2;
                }
                int i11 = i10 % 3;
                if (i11 == 0) {
                    c0994a2.b((i9 * 3) + 1);
                } else if (i11 == 1) {
                    c0994a4.b(i9 / 3);
                    c0994a3.b(i9 % 3);
                } else if (i11 == 2) {
                    c0994a.b(i9 + 1);
                }
            }
        }
        if (c0994a.a().length == 0 || c0994a2.a().length == 0 || c0994a3.a().length == 0 || c0994a4.a().length == 0 || c0994a.a()[0] <= 0 || c0994a2.a()[0] + c0994a3.a()[0] < 3 || c0994a2.a()[0] + c0994a3.a()[0] > 90) {
            return null;
        }
        g0 g0Var2 = new g0(c0994a.a()[0], c0994a2.a()[0], c0994a3.a()[0], c0994a4.a()[0], 1);
        B(g0VarArr, g0Var2);
        return g0Var2;
    }

    public final void B(g0[] g0VarArr, g0 g0Var) {
        for (int i9 = 0; i9 < g0VarArr.length; i9++) {
            g0 g0Var2 = g0VarArr[i9];
            if (g0Var2 != null) {
                int i10 = g0Var2.f4579e % 30;
                int i11 = g0Var2.f4580f;
                if (i11 > g0Var.f4580f) {
                    g0VarArr[i9] = null;
                } else {
                    if (!this.f14268d) {
                        i11 += 2;
                    }
                    int i12 = i11 % 3;
                    if (i12 != 0) {
                        if (i12 != 1) {
                            if (i12 == 2 && i10 + 1 != g0Var.f4576b) {
                                g0VarArr[i9] = null;
                            }
                        } else if (i10 / 3 != g0Var.f4577c || i10 % 3 != g0Var.f4579e) {
                            g0VarArr[i9] = null;
                        }
                    } else if ((i10 * 3) + 1 != g0Var.f4578d) {
                        g0VarArr[i9] = null;
                    }
                }
            }
        }
    }

    @Override // l5.g
    public final String toString() {
        return "IsLeft: " + this.f14268d + '\n' + super.toString();
    }
}
