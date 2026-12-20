package ac;

/* loaded from: classes3.dex */
class p extends g {
    public p(o oVar, f fVar) {
        super(oVar, fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void r(he.j jVar, wb.t tVar, u uVar, wb.e eVar) {
        xb.f fVar;
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        String str = (String) a10[f.f705z];
        if (str == null) {
            j("s4s-att-must-appear", new Object[]{wb.g.A, wb.g.f35577n0}, jVar);
        } else {
            ic.c cVar = (ic.c) a10[f.H];
            if (cVar == null) {
                j("s4s-att-must-appear", new Object[]{wb.g.A, wb.g.f35587s0}, jVar);
            } else {
                xb.c cVar2 = (xb.c) this.f717a.y(uVar, 5, cVar, jVar);
                if (cVar2 != null) {
                    if (cVar2.l() == 1 || cVar2.l() == 3) {
                        fVar = (xb.f) cVar2;
                        if (fVar != null) {
                            xb.c dVar = new xb.d(uVar.f813h, str, tVar.f35774a, fVar);
                            if (q(dVar, jVar, uVar, a10)) {
                                if (fVar.o() != dVar.o()) {
                                    j("c-props-correct.2", new Object[]{str, fVar.p()}, jVar);
                                } else {
                                    if (eVar.I(dVar.p()) == null) {
                                        eVar.q(tVar, dVar);
                                    }
                                    String f02 = this.f717a.f0(uVar);
                                    xb.c J = eVar.J(dVar.p(), f02);
                                    if (J == null) {
                                        eVar.r(tVar, dVar, f02);
                                    }
                                    o oVar = this.f717a;
                                    if (oVar.I) {
                                        if (J != null && (J instanceof xb.d)) {
                                            dVar = (xb.d) J;
                                        }
                                        oVar.g(dVar);
                                    }
                                }
                            }
                        }
                    } else {
                        j("src-resolve", new Object[]{cVar.f29470c, "identity constraint key/unique"}, jVar);
                    }
                }
                fVar = null;
                if (fVar != null) {
                }
            }
        }
        this.f719c.g(a10, uVar);
    }
}
