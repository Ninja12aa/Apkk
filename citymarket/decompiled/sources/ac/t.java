package ac;

import wb.b0;
import wb.c0;

/* loaded from: classes3.dex */
class t extends i {
    t(o oVar, f fVar) {
        super(oVar, fVar);
    }

    b0 q(he.j jVar, u uVar, wb.e eVar) {
        b0 b0Var;
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        c0 s10 = s(jVar, a10, uVar, eVar);
        if (s10 != null) {
            int a11 = ((bc.d) a10[f.f703x]).a();
            int a12 = ((bc.d) a10[f.f701v]).a();
            if (a12 != 0) {
                this.f717a.getClass();
                b0Var = new b0();
                b0Var.f35498a = (short) 2;
                b0Var.f35499b = s10;
                b0Var.f35500c = a11;
                b0Var.f35501d = a12;
                b0Var.f35502e = s10.f35512d;
                this.f719c.g(a10, uVar);
                return b0Var;
            }
        }
        b0Var = null;
        this.f719c.g(a10, uVar);
        return b0Var;
    }

    c0 r(he.j jVar, u uVar, wb.e eVar) {
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        c0 s10 = s(jVar, a10, uVar, eVar);
        this.f719c.g(a10, uVar);
        return s10;
    }

    c0 s(he.j jVar, Object[] objArr, u uVar, wb.e eVar) {
        bc.f fVar;
        c0 c0Var = new c0();
        c0Var.f35509a = ((bc.d) objArr[f.A]).b();
        c0Var.f35511c = (String[]) objArr[f.B];
        c0Var.f35510b = ((bc.d) objArr[f.E]).b();
        he.j f10 = hc.c.f(jVar);
        wb.l lVar = null;
        if (f10 != null) {
            if (hc.c.h(f10).equals(wb.g.f35564h)) {
                lVar = m(f10, objArr, false, uVar);
                f10 = hc.c.k(f10);
            } else {
                String p10 = hc.c.p(jVar);
                if (p10 != null) {
                    lVar = p(jVar, p10, objArr, false, uVar);
                }
            }
            if (f10 != null) {
                j("s4s-elt-must-match.1", new Object[]{"wildcard", "(annotation?)", hc.c.h(f10)}, jVar);
            }
        } else {
            String p11 = hc.c.p(jVar);
            if (p11 != null) {
                lVar = p(jVar, p11, objArr, false, uVar);
            }
        }
        if (lVar != null) {
            fVar = new bc.f();
            fVar.q(lVar);
        } else {
            fVar = bc.f.f5314c;
        }
        c0Var.f35512d = fVar;
        return c0Var;
    }
}
