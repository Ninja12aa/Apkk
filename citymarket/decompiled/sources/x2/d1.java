package x2;

import g3.q;

/* loaded from: classes.dex */
public final class d1 extends r {
    public d1(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
    }

    @Override // x2.r
    protected boolean S(e3.b bVar) {
        return bVar != null && bVar.h();
    }

    @Override // x2.r
    protected void X(b bVar, e3.k0 k0Var, e3.b bVar2, q.b bVar3) {
        String str = null;
        if (O(p()) instanceof e3.k) {
            if (bVar2 != null) {
                str = bVar2.getName();
            }
        } else if (k0Var != null) {
            str = k0Var.getName();
        }
        if (str == null || str.length() == 0 || bVar == null) {
            return;
        }
        bVar.F(str, bVar3);
    }

    @Override // x2.b
    protected q.b v(e3.b bVar, r3.b bVar2) {
        aa.k.f(bVar, "parameter");
        q.b b10 = bVar.b();
        aa.k.e(b10, "parameter.expressionValue");
        return b10;
    }
}
