package ac;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import wb.b0;
import wb.w;
import wb.y;

/* loaded from: classes3.dex */
class n extends h {
    n(o oVar, f fVar) {
        super(oVar, fVar);
    }

    w v(he.j jVar, u uVar, wb.e eVar) {
        String str;
        w wVar;
        he.j jVar2;
        wb.l lVar;
        String str2;
        he.j jVar3;
        int i10;
        he.j jVar4;
        String str3;
        b0 u10;
        wb.l lVar2;
        w wVar2;
        Object G;
        bc.f fVar;
        Object[] a10 = this.f719c.a(jVar, true, uVar);
        String str4 = (String) a10[f.f705z];
        if (str4 == null) {
            j("s4s-att-must-appear", new Object[]{"group (global)", AppMeasurementSdk.ConditionalUserProperty.NAME}, jVar);
        }
        w wVar3 = new w();
        he.j f10 = hc.c.f(jVar);
        if (f10 == null) {
            j("s4s-elt-must-match.2", new Object[]{"group (global)", "(annotation?, (all | choice | sequence))"}, jVar);
            wVar = wVar3;
            u10 = null;
            lVar2 = null;
        } else {
            String T = f10.T();
            if (T.equals(wb.g.f35564h)) {
                wb.l m10 = m(f10, a10, true, uVar);
                he.j k10 = hc.c.k(f10);
                if (k10 != null) {
                    T = k10.T();
                }
                lVar = m10;
                str = "s4s-elt-must-match.2";
                wVar = wVar3;
                jVar2 = k10;
            } else {
                String p10 = hc.c.p(jVar);
                if (p10 != null) {
                    str = "s4s-elt-must-match.2";
                    wVar = wVar3;
                    jVar2 = f10;
                    T = T;
                    lVar = p(jVar, p10, a10, false, uVar);
                } else {
                    str = "s4s-elt-must-match.2";
                    wVar = wVar3;
                    jVar2 = f10;
                    lVar = null;
                }
            }
            if (jVar2 == null) {
                j(str, new Object[]{"group (global)", "(annotation?, (all | choice | sequence))"}, jVar);
                str3 = "s4s-elt-must-match.1";
                jVar4 = jVar2;
                i10 = 3;
            } else {
                if (T.equals(wb.g.f35562g)) {
                    str2 = "s4s-elt-must-match.1";
                    i10 = 3;
                    jVar3 = jVar2;
                    u10 = r(jVar2, uVar, eVar, 4, wVar);
                } else {
                    str2 = "s4s-elt-must-match.1";
                    jVar3 = jVar2;
                    i10 = 3;
                    if (T.equals(wb.g.f35576n)) {
                        u10 = s(jVar3, uVar, eVar, 4, wVar);
                    } else if (T.equals(wb.g.P)) {
                        u10 = u(jVar3, uVar, eVar, 4, wVar);
                    } else {
                        jVar4 = jVar3;
                        str3 = str2;
                        j(str3, new Object[]{"group (global)", "(annotation?, (all | choice | sequence))", hc.c.h(jVar3)}, jVar4);
                    }
                }
                jVar4 = jVar3;
                str3 = str2;
                if (jVar4 != null && hc.c.k(jVar4) != null) {
                    Object[] objArr = new Object[i10];
                    objArr[0] = "group (global)";
                    objArr[1] = "(annotation?, (all | choice | sequence))";
                    objArr[2] = hc.c.h(hc.c.k(jVar4));
                    j(str3, objArr, hc.c.k(jVar4));
                }
                lVar2 = lVar;
            }
            u10 = null;
            if (jVar4 != null) {
                Object[] objArr2 = new Object[i10];
                objArr2[0] = "group (global)";
                objArr2[1] = "(annotation?, (all | choice | sequence))";
                objArr2[2] = hc.c.h(hc.c.k(jVar4));
                j(str3, objArr2, hc.c.k(jVar4));
            }
            lVar2 = lVar;
        }
        if (str4 != null) {
            w wVar4 = wVar;
            wVar4.f35792a = str4;
            wVar4.f35793b = uVar.f813h;
            if (u10 == null) {
                u10 = wb.q.t();
            }
            wVar4.f35794c = (y) u10.f35499b;
            if (lVar2 != null) {
                fVar = new bc.f();
                fVar.q(lVar2);
            } else {
                fVar = bc.f.f5314c;
            }
            wVar4.f35795d = fVar;
            if (eVar.C(wVar4.f35792a) == null) {
                eVar.m(wVar4);
            }
            String f02 = this.f717a.f0(uVar);
            wVar2 = eVar.D(wVar4.f35792a, f02);
            if (wVar2 == null) {
                eVar.n(wVar4, f02);
            }
            o oVar = this.f717a;
            if (oVar.I) {
                if (wVar2 == null) {
                    wVar2 = wVar4;
                }
                oVar.d(wVar2);
            } else {
                wVar2 = wVar4;
            }
        } else {
            wVar2 = null;
        }
        if (wVar2 != null && (G = this.f717a.G(4, new ic.c(hc.y.f28836a, str4, str4, uVar.f813h), uVar, jVar)) != null) {
            eVar.s(wVar2, (w) G, this.f717a.p(jVar));
        }
        this.f719c.g(a10, uVar);
        return wVar2;
    }

    b0 w(he.j jVar, u uVar, wb.e eVar) {
        w wVar;
        w wVar2;
        char c10;
        wb.l lVar;
        wb.l lVar2;
        b0 b0Var;
        lc.q qVar;
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        ic.c cVar = (ic.c) a10[f.G];
        bc.d dVar = (bc.d) a10[f.f703x];
        bc.d dVar2 = (bc.d) a10[f.f701v];
        b0 b0Var2 = null;
        if (cVar == null) {
            j("s4s-att-must-appear", new Object[]{"group (local)", "ref"}, jVar);
            wVar = null;
        } else {
            wVar = (w) this.f717a.y(uVar, 4, cVar, jVar);
        }
        he.j f10 = hc.c.f(jVar);
        if (f10 == null || !hc.c.h(f10).equals(wb.g.f35564h)) {
            String p10 = hc.c.p(jVar);
            if (p10 != null) {
                wVar2 = wVar;
                c10 = 2;
                lVar = p(jVar, p10, a10, false, uVar);
                f10 = f10;
            } else {
                wVar2 = wVar;
                c10 = 2;
                lVar = null;
            }
        } else {
            wb.l m10 = m(f10, a10, false, uVar);
            f10 = hc.c.k(f10);
            lVar = m10;
            wVar2 = wVar;
            c10 = 2;
        }
        if (f10 != null) {
            Object[] objArr = new Object[3];
            objArr[0] = "group (local)";
            objArr[1] = "(annotation?)";
            objArr[c10] = hc.c.h(jVar);
            j("s4s-elt-must-match.1", objArr, jVar);
        }
        int a11 = dVar.a();
        int a12 = dVar2.a();
        w wVar3 = wVar2;
        if (wVar3 != null && wVar3.f35794c != null && (a11 != 0 || a12 != 0)) {
            this.f717a.getClass();
            b0 b0Var3 = new b0();
            b0Var3.f35498a = (short) 3;
            y yVar = wVar3.f35794c;
            b0Var3.f35499b = yVar;
            b0Var3.f35500c = a11;
            b0Var3.f35501d = a12;
            if (yVar.f35799a == 103) {
                lVar2 = lVar;
                b0Var = e(b0Var3, wb.g.f35594w, (he.j) jVar.z(), 2, ((Long) a10[f.U]).longValue());
            } else {
                lVar2 = lVar;
                b0Var = b0Var3;
            }
            if (cVar == null) {
                qVar = wVar3.f35795d;
            } else if (lVar2 != null) {
                bc.f fVar = new bc.f();
                fVar.q(lVar2);
                qVar = fVar;
            } else {
                qVar = bc.f.f5314c;
            }
            b0Var.f35502e = qVar;
            b0Var2 = b0Var;
        }
        this.f719c.g(a10, uVar);
        return b0Var2;
    }
}
