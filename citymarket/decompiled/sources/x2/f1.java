package x2;

import g3.q;

/* loaded from: classes.dex */
public final class f1 extends i1 {
    public f1(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
    }

    @Override // x2.i1
    protected boolean R(e3.b bVar) {
        return bVar != null && bVar.h();
    }

    @Override // x2.i1
    protected void S(e3.k0 k0Var, e3.b bVar, q.b bVar2) {
        F(k0Var != null ? k0Var.getName() : null, bVar2);
    }

    @Override // x2.b
    protected q.b v(e3.b bVar, r3.b bVar2) {
        aa.k.f(bVar, "parameter");
        q.b b10 = bVar.b();
        aa.k.e(b10, "parameter.expressionValue");
        return b10;
    }
}
