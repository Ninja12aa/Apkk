package ac;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import hc.y;

/* loaded from: classes3.dex */
class j extends i {
    j(o oVar, f fVar) {
        super(oVar, fVar);
    }

    wb.n q(he.j jVar, u uVar, wb.e eVar) {
        String str;
        String str2;
        wb.l lVar;
        bc.f fVar;
        Object[] s10;
        wb.n nVar = new wb.n();
        Object[] a10 = this.f719c.a(jVar, true, uVar);
        String str3 = (String) a10[f.f705z];
        if (str3 == null) {
            j("s4s-att-must-appear", new Object[]{"attributeGroup (global)", AppMeasurementSdk.ConditionalUserProperty.NAME}, jVar);
            str = "(no name)";
        } else {
            str = str3;
        }
        nVar.f35739a = str;
        nVar.f35740b = uVar.f813h;
        he.j f10 = hc.c.f(jVar);
        if (f10 == null || !hc.c.h(f10).equals(wb.g.f35564h)) {
            String p10 = hc.c.p(jVar);
            if (p10 != null) {
                str2 = str;
                lVar = p(jVar, p10, a10, false, uVar);
                f10 = f10;
            } else {
                str2 = str;
                lVar = null;
            }
        } else {
            wb.l m10 = m(f10, a10, false, uVar);
            f10 = hc.c.k(f10);
            str2 = str;
            lVar = m10;
        }
        he.j jVar2 = f10;
        wb.l lVar2 = lVar;
        he.j n10 = n(f10, nVar, uVar, eVar, null);
        if (n10 != null) {
            j("s4s-elt-must-match.1", new Object[]{str2, "(annotation?, ((attribute | attributeGroup)*, anyAttribute?))", hc.c.h(n10)}, n10);
        }
        if (str2.equals("(no name)")) {
            this.f719c.g(a10, uVar);
            return null;
        }
        nVar.o();
        wb.n nVar2 = (wb.n) this.f717a.G(2, new ic.c(y.f28836a, str2, str2, uVar.f813h), uVar, jVar);
        if (nVar2 != null && (s10 = nVar.s(str2, nVar2)) != null) {
            j((String) s10[s10.length - 1], s10, jVar2);
            j("src-redefine.7.2.2", new Object[]{str2, s10[s10.length - 1]}, jVar2);
        }
        if (lVar2 != null) {
            fVar = new bc.f();
            fVar.q(lVar2);
        } else {
            fVar = bc.f.f5314c;
        }
        nVar.f35745g = fVar;
        if (eVar.y(nVar.f35739a) == null) {
            eVar.f(nVar);
        }
        String f02 = this.f717a.f0(uVar);
        wb.n z10 = eVar.z(nVar.f35739a, f02);
        if (z10 == null) {
            eVar.g(nVar, f02);
        }
        o oVar = this.f717a;
        if (oVar.I) {
            if (z10 != null) {
                nVar = z10;
            }
            oVar.b(nVar);
        }
        this.f719c.g(a10, uVar);
        return nVar;
    }

    wb.n r(he.j jVar, u uVar, wb.e eVar) {
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        ic.c cVar = (ic.c) a10[f.G];
        if (cVar == null) {
            j("s4s-att-must-appear", new Object[]{"attributeGroup (local)", "ref"}, jVar);
            this.f719c.g(a10, uVar);
            return null;
        }
        wb.n nVar = (wb.n) this.f717a.y(uVar, 2, cVar, jVar);
        he.j f10 = hc.c.f(jVar);
        if (f10 != null) {
            if (hc.c.h(f10).equals(wb.g.f35564h)) {
                m(f10, a10, false, uVar);
                f10 = hc.c.k(f10);
            } else {
                String p10 = hc.c.p(f10);
                if (p10 != null) {
                    p(f10, p10, a10, false, uVar);
                }
            }
            if (f10 != null) {
                j("s4s-elt-must-match.1", new Object[]{cVar.f29470c, "(annotation?)", hc.c.h(f10)}, f10);
            }
        }
        this.f719c.g(a10, uVar);
        return nVar;
    }
}
