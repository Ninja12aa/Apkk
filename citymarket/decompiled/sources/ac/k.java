package ac;

import hc.y;

/* loaded from: classes3.dex */
class k extends i {
    public k(o oVar, f fVar) {
        super(oVar, fVar);
    }

    void q(wb.m mVar) {
        mVar.m();
        String str = mVar.n().f32451a;
        mVar.n();
        throw null;
    }

    void r(wb.o oVar) {
        oVar.f35748a.m();
        String str = oVar.f35751d.f32451a;
        throw null;
    }

    protected wb.m s(he.j jVar, u uVar, wb.e eVar) {
        Object[] a10 = this.f719c.a(jVar, true, uVar);
        wb.m u10 = u(jVar, a10, uVar, eVar, true, null);
        this.f719c.g(a10, uVar);
        return u10;
    }

    protected wb.o t(he.j jVar, u uVar, wb.e eVar, wb.p pVar) {
        String str;
        int i10;
        wb.m u10;
        wb.l lVar;
        short s10;
        wb.o oVar;
        short s11;
        Throwable th;
        bc.f fVar;
        wb.l lVar2;
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        String str2 = (String) a10[f.f688n];
        String str3 = (String) a10[f.f696r];
        Object obj = (String) a10[f.f705z];
        ic.c cVar = (ic.c) a10[f.G];
        bc.d dVar = (bc.d) a10[f.O];
        String str4 = wb.g.f35585r0;
        if (jVar.n0(str4) == null) {
            str = str4;
            i10 = 1;
            u10 = u(jVar, a10, uVar, eVar, false, pVar);
            lVar = null;
        } else if (cVar != null) {
            wb.m mVar = (wb.m) this.f717a.y(uVar, 1, cVar, jVar);
            he.j f10 = hc.c.f(jVar);
            if (f10 == null || !hc.c.h(f10).equals(wb.g.f35564h)) {
                String p10 = hc.c.p(jVar);
                if (p10 != null) {
                    i10 = 1;
                    str = str4;
                    lVar2 = p(jVar, p10, a10, false, uVar);
                    f10 = f10;
                } else {
                    str = str4;
                    i10 = 1;
                    lVar2 = null;
                }
            } else {
                wb.l m10 = m(f10, a10, false, uVar);
                f10 = hc.c.k(f10);
                lVar2 = m10;
                str = str4;
                i10 = 1;
            }
            if (f10 != null) {
                Object[] objArr = new Object[i10];
                objArr[0] = cVar.f29470c;
                j("src-attribute.3.2", objArr, f10);
            }
            obj = cVar.f29469b;
            lVar = lVar2;
            u10 = mVar;
        } else {
            str = str4;
            i10 = 1;
            lVar = null;
            u10 = null;
        }
        if (str2 != null) {
            s10 = 1;
        } else if (str3 != null) {
            str2 = str3;
            s10 = 2;
            str3 = null;
        } else {
            s10 = 0;
        }
        if (u10 != null) {
            this.f717a.getClass();
            oVar = new wb.o();
            oVar.f35748a = u10;
            oVar.f35749b = dVar.b();
            oVar.f35750c = s10;
            if (str2 != null) {
                org.apache.xerces.impl.dv.h hVar = new org.apache.xerces.impl.dv.h();
                oVar.f35751d = hVar;
                hVar.f32451a = str2;
            }
            if (jVar.n0(str) == null) {
                oVar.f35752e = u10.j();
            } else {
                if (lVar != null) {
                    fVar = new bc.f();
                    fVar.q(lVar);
                } else {
                    fVar = bc.f.f5314c;
                }
                oVar.f35752e = fVar;
            }
        } else {
            oVar = null;
        }
        if (str2 == null || str3 == null) {
            s11 = 0;
        } else {
            Object[] objArr2 = new Object[i10];
            s11 = 0;
            objArr2[0] = obj;
            j("src-attribute.1", objArr2, jVar);
        }
        if (s10 == i10 && dVar != null && dVar.a() != 0) {
            Object[] objArr3 = new Object[i10];
            objArr3[s11] = obj;
            j("src-attribute.2", objArr3, jVar);
            oVar.f35749b = s11;
        }
        if (str2 == null || oVar == null) {
            this.f719c.g(a10, uVar);
            return oVar;
        }
        this.f721e.m(uVar.f806a);
        try {
            r(oVar);
            th = null;
        } catch (org.apache.xerces.impl.dv.e e10) {
            j(e10.b(), e10.a(), jVar);
            Object[] objArr4 = new Object[2];
            objArr4[0] = obj;
            objArr4[i10] = str2;
            j("a-props-correct.2", objArr4, jVar);
            th = null;
            oVar.f35751d = null;
            oVar.f35750c = (short) 0;
        }
        u10.m();
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0183 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0190 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00cf  */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object[], java.lang.Throwable, wb.m] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    wb.m u(he.j jVar, Object[] objArr, u uVar, wb.e eVar, boolean z10, wb.p pVar) {
        wb.p pVar2;
        short s10;
        wb.p pVar3;
        short s11;
        String str;
        org.apache.xerces.impl.dv.h hVar;
        short s12;
        he.j f10;
        String p10;
        org.apache.xerces.impl.dv.h hVar2;
        String str2;
        char c10;
        wb.l lVar;
        boolean z11;
        int i10;
        bc.f fVar;
        String str3;
        org.apache.xerces.impl.dv.h hVar3;
        Object obj;
        wb.m mVar;
        ?? r62;
        org.apache.xerces.impl.dv.h hVar4;
        String str4 = (String) objArr[f.f688n];
        String str5 = (String) objArr[f.f696r];
        bc.d dVar = (bc.d) objArr[f.f698s];
        String str6 = (String) objArr[f.f705z];
        ic.c cVar = (ic.c) objArr[f.N];
        this.f717a.getClass();
        wb.m mVar2 = new wb.m();
        if (str6 != null) {
            str6 = this.f718b.a(str6);
        }
        String str7 = str6;
        if (z10) {
            str = uVar.f813h;
            s11 = 1;
            pVar3 = null;
        } else {
            if (pVar != null) {
                pVar2 = pVar;
                s10 = 2;
            } else {
                pVar2 = null;
                s10 = 0;
            }
            if (dVar == null ? !uVar.f809d : dVar.a() != 1) {
                pVar3 = pVar2;
                s11 = s10;
                str = null;
            } else {
                pVar3 = pVar2;
                s11 = s10;
                str = uVar.f813h;
            }
        }
        if (z10) {
            if (str5 != null) {
                org.apache.xerces.impl.dv.h hVar5 = new org.apache.xerces.impl.dv.h();
                hVar5.f32451a = str5;
                hVar = hVar5;
                s12 = 2;
            } else if (str4 != null) {
                org.apache.xerces.impl.dv.h hVar6 = new org.apache.xerces.impl.dv.h();
                hVar6.f32451a = str4;
                hVar = hVar6;
                s12 = 1;
            }
            f10 = hc.c.f(jVar);
            if (f10 == null && hc.c.h(f10).equals(wb.g.f35564h)) {
                wb.l m10 = m(f10, objArr, false, uVar);
                f10 = hc.c.k(f10);
                lVar = m10;
                hVar2 = hVar;
                str2 = str;
                c10 = 0;
            } else {
                p10 = hc.c.p(jVar);
                if (p10 == null) {
                    hVar2 = hVar;
                    str2 = str;
                    c10 = 0;
                    lVar = p(jVar, p10, objArr, false, uVar);
                    f10 = f10;
                } else {
                    hVar2 = hVar;
                    str2 = str;
                    c10 = 0;
                    lVar = null;
                }
            }
            if (f10 == null && hc.c.h(f10).equals(wb.g.R)) {
                this.f717a.X.w(f10, uVar, eVar);
                f10 = hc.c.k(f10);
                z11 = true;
            } else {
                z11 = false;
            }
            if (cVar != null) {
                lc.u uVar2 = (lc.u) this.f717a.y(uVar, 7, cVar, jVar);
                if (uVar2 == null || uVar2.g() != 16) {
                    Object[] objArr2 = new Object[2];
                    objArr2[c10] = cVar.f29470c;
                    i10 = 1;
                    objArr2[1] = "simpleType definition";
                    j("src-resolve", objArr2, jVar);
                    if (uVar2 == null) {
                        mVar2.f35732c = cVar;
                    }
                    wb.p pVar4 = wb.e.L;
                    if (lVar != null) {
                        fVar = new bc.f();
                        fVar.q(lVar);
                    } else {
                        fVar = bc.f.f5314c;
                    }
                    bc.f fVar2 = fVar;
                    mVar2.p(str7, str2, null, s12, s11, hVar2, pVar3, fVar2);
                    if (str7 == null) {
                        if (z10) {
                            Object[] objArr3 = new Object[2];
                            objArr3[c10] = wb.g.f35572l;
                            objArr3[i10] = wb.g.f35577n0;
                            j("s4s-att-must-appear", objArr3, jVar);
                        } else {
                            j("src-attribute.3.1", null, jVar);
                        }
                        str3 = "(no name)";
                    } else {
                        str3 = str7;
                    }
                    if (f10 != null) {
                        Object[] objArr4 = new Object[3];
                        objArr4[c10] = str3;
                        objArr4[i10] = "(annotation?, (simpleType?))";
                        objArr4[2] = hc.c.h(f10);
                        j("s4s-elt-must-match.1", objArr4, f10);
                    }
                    if (str4 != null && str5 != null) {
                        Object[] objArr5 = new Object[i10];
                        objArr5[c10] = str3;
                        j("src-attribute.1", objArr5, jVar);
                    }
                    if (z11 && cVar != null) {
                        Object[] objArr6 = new Object[i10];
                        objArr6[c10] = str3;
                        j("src-attribute.4", objArr6, jVar);
                    }
                    d(str3, null, jVar);
                    hVar3 = hVar2;
                    if (hVar3 != null) {
                        this.f721e.m(uVar.f806a);
                        mVar = mVar2;
                        try {
                            q(mVar);
                            obj = "(no name)";
                        } catch (org.apache.xerces.impl.dv.e e10) {
                            j(e10.b(), e10.a(), jVar);
                            Object[] objArr7 = new Object[2];
                            objArr7[c10] = str3;
                            objArr7[i10] = hVar3.f32451a;
                            j("a-props-correct.2", objArr7, jVar);
                            hVar4 = null;
                            r62 = 0;
                            obj = "(no name)";
                            mVar.p(str3, str2, null, (short) 0, s11, null, pVar3, fVar2);
                        }
                    } else {
                        obj = "(no name)";
                        mVar = mVar2;
                    }
                    r62 = 0;
                    hVar4 = hVar3;
                    if (hVar4 != null) {
                        throw r62;
                    }
                    if (str3.equals(y.f28838c)) {
                        j("no-xmlns", r62, jVar);
                        return r62;
                    }
                    String str8 = str2;
                    if (str8 != null) {
                        String str9 = wb.g.f35550a;
                        if (str8.equals(str9)) {
                            Object[] objArr8 = new Object[i10];
                            objArr8[c10] = str9;
                            j("no-xsi", objArr8, jVar);
                            return r62;
                        }
                    }
                    if (str3.equals(obj)) {
                        return r62;
                    }
                    if (z10) {
                        if (eVar.w(str3) == null) {
                            eVar.d(mVar);
                        }
                        String f02 = this.f717a.f0(uVar);
                        wb.m x10 = eVar.x(str3, f02);
                        if (x10 == null) {
                            eVar.e(mVar, f02);
                        }
                        o oVar = this.f717a;
                        if (oVar.I) {
                            if (x10 == null) {
                                x10 = mVar;
                            }
                            oVar.a(x10);
                            return x10;
                        }
                    }
                    return mVar;
                }
                android.support.v4.media.session.b.a(uVar2);
            }
            i10 = 1;
            wb.p pVar42 = wb.e.L;
            if (lVar != null) {
            }
            bc.f fVar22 = fVar;
            mVar2.p(str7, str2, null, s12, s11, hVar2, pVar3, fVar22);
            if (str7 == null) {
            }
            if (f10 != null) {
            }
            if (str4 != null) {
                Object[] objArr52 = new Object[i10];
                objArr52[c10] = str3;
                j("src-attribute.1", objArr52, jVar);
            }
            if (z11) {
                Object[] objArr62 = new Object[i10];
                objArr62[c10] = str3;
                j("src-attribute.4", objArr62, jVar);
            }
            d(str3, null, jVar);
            hVar3 = hVar2;
            if (hVar3 != null) {
            }
            r62 = 0;
            hVar4 = hVar3;
            if (hVar4 != null) {
            }
        }
        hVar = null;
        s12 = 0;
        f10 = hc.c.f(jVar);
        if (f10 == null) {
        }
        p10 = hc.c.p(jVar);
        if (p10 == null) {
        }
        if (f10 == null) {
        }
        z11 = false;
        if (cVar != null) {
        }
        i10 = 1;
        wb.p pVar422 = wb.e.L;
        if (lVar != null) {
        }
        bc.f fVar222 = fVar;
        mVar2.p(str7, str2, null, s12, s11, hVar2, pVar3, fVar222);
        if (str7 == null) {
        }
        if (f10 != null) {
        }
        if (str4 != null) {
        }
        if (z11) {
        }
        d(str3, null, jVar);
        hVar3 = hVar2;
        if (hVar3 != null) {
        }
        r62 = 0;
        hVar4 = hVar3;
        if (hVar4 != null) {
        }
    }
}
