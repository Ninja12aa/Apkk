package ac;

import wb.a0;

/* loaded from: classes3.dex */
class q extends i {
    q(o oVar, f fVar) {
        super(oVar, fVar);
    }

    a0 q(he.j jVar, u uVar, wb.e eVar) {
        bc.f fVar;
        Object[] a10 = this.f719c.a(jVar, true, uVar);
        String str = (String) a10[f.f705z];
        String str2 = (String) a10[f.F];
        String str3 = (String) a10[f.L];
        wb.l lVar = null;
        if (str == null) {
            j("s4s-att-must-appear", new Object[]{wb.g.J, wb.g.f35577n0}, jVar);
            this.f719c.g(a10, uVar);
            return null;
        }
        if (str3 == null && str2 == null) {
            j("PublicSystemOnNotation", null, jVar);
            str2 = "missing";
        }
        a0 a0Var = new a0();
        a0Var.f35480a = str;
        a0Var.f35481b = uVar.f813h;
        a0Var.f35482c = str2;
        a0Var.f35483d = str3;
        he.j f10 = hc.c.f(jVar);
        if (f10 == null || !hc.c.h(f10).equals(wb.g.f35564h)) {
            String p10 = hc.c.p(jVar);
            if (p10 != null) {
                lVar = p(jVar, p10, a10, false, uVar);
            }
        } else {
            lVar = m(f10, a10, false, uVar);
            f10 = hc.c.k(f10);
        }
        if (lVar != null) {
            fVar = new bc.f();
            fVar.q(lVar);
        } else {
            fVar = bc.f.f5314c;
        }
        a0Var.f35484e = fVar;
        if (f10 != null) {
            j("s4s-elt-must-match.1", new Object[]{wb.g.J, "(annotation?)", hc.c.h(f10)}, f10);
        }
        if (eVar.E(a0Var.f35480a) == null) {
            eVar.o(a0Var);
        }
        String f02 = this.f717a.f0(uVar);
        a0 F = eVar.F(a0Var.f35480a, f02);
        if (F == null) {
            eVar.p(a0Var, f02);
        }
        o oVar = this.f717a;
        if (oVar.I) {
            if (F != null) {
                a0Var = F;
            }
            oVar.e(a0Var);
        }
        this.f719c.g(a10, uVar);
        return a0Var;
    }
}
