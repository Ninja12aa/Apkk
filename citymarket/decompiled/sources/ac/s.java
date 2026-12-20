package ac;

/* loaded from: classes3.dex */
class s extends g {
    public s(o oVar, f fVar) {
        super(oVar, fVar);
    }

    void r(he.j jVar, wb.t tVar, u uVar, wb.e eVar) {
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        String str = (String) a10[f.f705z];
        if (str == null) {
            j("s4s-att-must-appear", new Object[]{hc.c.h(jVar), wb.g.f35577n0}, jVar);
        } else {
            xb.f fVar = hc.c.h(jVar).equals(wb.g.U) ? new xb.f(uVar.f813h, str, tVar.f35774a, (short) 3) : new xb.f(uVar.f813h, str, tVar.f35774a, (short) 1);
            if (q(fVar, jVar, uVar, a10)) {
                if (eVar.I(fVar.p()) == null) {
                    eVar.q(tVar, fVar);
                }
                String f02 = this.f717a.f0(uVar);
                xb.c J = eVar.J(fVar.p(), f02);
                if (J == null) {
                    eVar.r(tVar, fVar, f02);
                }
                o oVar = this.f717a;
                if (oVar.I) {
                    if (J != null) {
                        boolean z10 = J instanceof xb.f;
                    }
                    oVar.g(fVar);
                }
            }
        }
        this.f719c.g(a10, uVar);
    }
}
