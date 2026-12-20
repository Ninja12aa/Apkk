package ac;

import java.util.Locale;
import wb.b0;

/* loaded from: classes3.dex */
class m extends i {

    /* renamed from: h, reason: collision with root package name */
    protected final wb.t f746h;

    /* renamed from: i, reason: collision with root package name */
    boolean f747i;

    m(o oVar, f fVar) {
        super(oVar, fVar);
        this.f746h = new wb.t();
    }

    @Override // ac.i
    void l(hc.q qVar, boolean z10, Locale locale) {
        super.l(qVar, z10, locale);
        this.f747i = true;
    }

    wb.t q(he.j jVar, u uVar, wb.e eVar) {
        Object[] a10 = this.f719c.a(jVar, true, uVar);
        wb.t t10 = t(jVar, a10, uVar, eVar, true, null);
        this.f719c.g(a10, uVar);
        return t10;
    }

    b0 r(he.j jVar, u uVar, wb.e eVar, int i10, lc.p pVar) {
        this.f717a.getClass();
        b0 b0Var = new b0();
        if (!this.f747i) {
            s(b0Var, jVar, uVar, eVar, i10, pVar, null);
            if (b0Var.f35498a == 0) {
                return null;
            }
            return b0Var;
        }
        b0Var.f35498a = (short) 1;
        he.a n02 = jVar.n0(wb.g.f35573l0);
        if (n02 != null) {
            try {
                int parseInt = Integer.parseInt(hc.u.v(n02.getValue()));
                if (parseInt >= 0) {
                    b0Var.f35500c = parseInt;
                }
            } catch (NumberFormatException unused) {
            }
        }
        this.f717a.s(jVar, uVar, i10, pVar, b0Var);
        return b0Var;
    }

    protected void s(b0 b0Var, he.j jVar, u uVar, wb.e eVar, int i10, lc.p pVar, String[] strArr) {
        short s10;
        wb.t t10;
        wb.l lVar;
        lc.q qVar;
        if (strArr != null) {
            uVar.f806a.l(strArr);
        }
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        ic.c cVar = (ic.c) a10[f.G];
        bc.d dVar = (bc.d) a10[f.f703x];
        bc.d dVar2 = (bc.d) a10[f.f701v];
        wb.l lVar2 = null;
        if (jVar.n0(wb.g.f35585r0) != null) {
            if (cVar != null) {
                wb.t tVar = (wb.t) this.f717a.y(uVar, 3, cVar, jVar);
                he.j f10 = hc.c.f(jVar);
                if (f10 == null || !hc.c.h(f10).equals(wb.g.f35564h)) {
                    String p10 = hc.c.p(jVar);
                    if (p10 != null) {
                        lVar2 = p(jVar, p10, a10, false, uVar);
                        f10 = f10;
                    }
                } else {
                    lVar2 = m(f10, a10, false, uVar);
                    f10 = hc.c.k(f10);
                }
                if (f10 != null) {
                    j("src-element.2.2", new Object[]{cVar.f29470c, hc.c.h(f10)}, f10);
                }
                lVar = lVar2;
                t10 = tVar;
            } else {
                t10 = null;
                lVar = null;
            }
            s10 = 1;
        } else {
            s10 = 1;
            t10 = t(jVar, a10, uVar, eVar, false, pVar);
            lVar = null;
        }
        b0Var.f35500c = dVar.a();
        b0Var.f35501d = dVar2.a();
        if (t10 != null) {
            b0Var.f35498a = s10;
            b0Var.f35499b = t10;
        } else {
            b0Var.f35498a = (short) 0;
        }
        if (cVar != null) {
            if (lVar != null) {
                bc.f fVar = new bc.f();
                fVar.q(lVar);
                qVar = fVar;
            }
            qVar = bc.f.f5314c;
        } else {
            if (t10 != null) {
                qVar = t10.f35783j;
            }
            qVar = bc.f.f5314c;
        }
        b0Var.f35502e = qVar;
        e(b0Var, wb.g.f35584r, (he.j) jVar.z(), i10, ((Long) a10[f.U]).longValue());
        this.f719c.g(a10, uVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0390 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0184 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02f4  */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Throwable, org.apache.xerces.impl.dv.h, wb.t] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    wb.t t(he.j jVar, Object[] objArr, u uVar, wb.e eVar, boolean z10, lc.p pVar) {
        String str;
        lc.u uVar2;
        he.j f10;
        String p10;
        int i10;
        wb.l lVar;
        bc.f fVar;
        wb.e eVar2;
        lc.u uVar3;
        boolean z11;
        ic.c cVar;
        wb.t tVar;
        ic.c cVar2;
        String str2;
        String str3;
        Object obj;
        short s10;
        String str4;
        u uVar4;
        ?? r42;
        wb.t tVar2;
        ic.c cVar3;
        String str5;
        String sb2;
        String str6;
        String str7;
        String str8;
        ic.c cVar4;
        wb.t tVar3;
        wb.t tVar4;
        u uVar5 = uVar;
        Boolean bool = (Boolean) objArr[f.f678i];
        bc.d dVar = (bc.d) objArr[f.f684l];
        String str9 = (String) objArr[f.f688n];
        bc.d dVar2 = (bc.d) objArr[f.f692p];
        String str10 = (String) objArr[f.f696r];
        bc.d dVar3 = (bc.d) objArr[f.f698s];
        String str11 = (String) objArr[f.f705z];
        Boolean bool2 = (Boolean) objArr[f.C];
        ic.c cVar5 = (ic.c) objArr[f.K];
        ic.c cVar6 = (ic.c) objArr[f.N];
        this.f717a.getClass();
        wb.t tVar5 = new wb.t();
        if (str11 != null) {
            tVar5.f35774a = this.f718b.a(str11);
        }
        if (z10) {
            tVar5.f35775b = uVar5.f813h;
            tVar5.r();
        } else {
            if (pVar instanceof wb.p) {
                tVar5.s((wb.p) pVar);
            }
            if (dVar3 == null) {
                str = 0;
                uVar2 = null;
                if (uVar5.f810e) {
                    tVar5.f35775b = uVar5.f813h;
                    tVar5.f35781h = dVar == null ? uVar5.f811f : dVar.b();
                    short b10 = dVar2 == null ? uVar5.f812g : dVar2.b();
                    tVar5.f35781h = (short) (tVar5.f35781h & 7);
                    tVar5.f35782i = (short) (b10 & 3);
                    if (bool2.booleanValue()) {
                        tVar5.t();
                    }
                    if (bool != null && bool.booleanValue()) {
                        tVar5.q();
                    }
                    if (str10 != null) {
                        org.apache.xerces.impl.dv.h hVar = new org.apache.xerces.impl.dv.h();
                        tVar5.f35784k = hVar;
                        hVar.f32451a = str10;
                        tVar5.p((short) 2);
                    } else if (str9 != null) {
                        org.apache.xerces.impl.dv.h hVar2 = new org.apache.xerces.impl.dv.h();
                        tVar5.f35784k = hVar2;
                        hVar2.f32451a = str9;
                        tVar5.p((short) 1);
                    } else {
                        tVar5.p((short) 0);
                    }
                    if (cVar5 != null) {
                        tVar5.f35785l = (wb.t) this.f717a.y(uVar5, 3, cVar5, jVar);
                    }
                    f10 = hc.c.f(jVar);
                    if (f10 == null && hc.c.h(f10).equals(wb.g.f35564h)) {
                        lVar = m(f10, objArr, false, uVar5);
                        f10 = hc.c.k(f10);
                        i10 = 7;
                    } else {
                        p10 = hc.c.p(jVar);
                        if (p10 != null) {
                            i10 = 7;
                            lVar = p(jVar, p10, objArr, false, uVar);
                            f10 = f10;
                        } else {
                            i10 = 7;
                            lVar = uVar2;
                        }
                    }
                    if (lVar != null) {
                        fVar = new bc.f();
                        fVar.q(lVar);
                    } else {
                        fVar = bc.f.f5314c;
                    }
                    tVar5.f35783j = fVar;
                    if (f10 != null) {
                        String h10 = hc.c.h(f10);
                        if (h10.equals(wb.g.f35580p)) {
                            eVar2 = eVar;
                            uVar3 = this.f717a.S.I(f10, uVar5, eVar2);
                            f10 = hc.c.k(f10);
                        } else {
                            eVar2 = eVar;
                            if (h10.equals(wb.g.R)) {
                                this.f717a.X.w(f10, uVar5, eVar2);
                                f10 = hc.c.k(f10);
                                uVar3 = uVar2;
                            }
                        }
                        z11 = true;
                        if (uVar3 == null || cVar6 == null) {
                            cVar = cVar6;
                        } else {
                            cVar = cVar6;
                            uVar3 = (lc.u) this.f717a.y(uVar5, i10, cVar, jVar);
                            if (uVar3 == null) {
                                tVar5.f35777d = cVar;
                            }
                        }
                        if (uVar3 == null && (tVar4 = tVar5.f35785l) != null) {
                            uVar3 = tVar4.f35776c;
                        }
                        if (uVar3 == null) {
                            uVar3 = wb.e.L;
                        }
                        tVar5.f35776c = uVar3;
                        if (f10 != null) {
                            String h11 = hc.c.h(f10);
                            while (f10 != null) {
                                String str12 = wb.g.f35600z;
                                if (!h11.equals(str12) && !h11.equals(wb.g.A) && !h11.equals(wb.g.U)) {
                                    break;
                                }
                                if (h11.equals(str12) || h11.equals(wb.g.U)) {
                                    hc.c.s(f10, this.f717a.f792v);
                                    this.f717a.Y.r(f10, tVar5, uVar5, eVar2);
                                    String str13 = wb.g.f35577n0;
                                    if (hc.c.c(f10, str13).length() != 0) {
                                        o oVar = this.f717a;
                                        cVar3 = cVar;
                                        if (uVar5.f813h == null) {
                                            sb2 = "," + hc.c.c(f10, str13);
                                            str5 = h11;
                                        } else {
                                            StringBuilder sb3 = new StringBuilder();
                                            str5 = h11;
                                            sb3.append(uVar5.f813h);
                                            sb3.append(",");
                                            sb3.append(hc.c.c(f10, str13));
                                            sb2 = sb3.toString();
                                        }
                                        wb.t tVar6 = tVar5;
                                        String str14 = sb2;
                                        str6 = str11;
                                        str7 = str10;
                                        str8 = str9;
                                        cVar4 = cVar5;
                                        tVar3 = tVar6;
                                        oVar.k(str14, 1, this.f717a.I(), this.f717a.J(), f10, uVar);
                                        f10 = hc.c.k(f10);
                                        if (f10 == null) {
                                            uVar5 = uVar;
                                            tVar5 = tVar3;
                                            str11 = str6;
                                            str10 = str7;
                                            h11 = hc.c.h(f10);
                                            cVar = cVar3;
                                            cVar5 = cVar4;
                                        } else {
                                            uVar5 = uVar;
                                            tVar5 = tVar3;
                                            str11 = str6;
                                            str10 = str7;
                                            cVar = cVar3;
                                            cVar5 = cVar4;
                                            h11 = str5;
                                        }
                                        str9 = str8;
                                        eVar2 = eVar;
                                    }
                                } else if (h11.equals(wb.g.A)) {
                                    this.f717a.k0(f10, uVar5, tVar5);
                                }
                                cVar3 = cVar;
                                str5 = h11;
                                tVar3 = tVar5;
                                cVar4 = cVar5;
                                str6 = str11;
                                str7 = str10;
                                str8 = str9;
                                f10 = hc.c.k(f10);
                                if (f10 == null) {
                                }
                                str9 = str8;
                                eVar2 = eVar;
                            }
                        }
                        ic.c cVar7 = cVar;
                        tVar = tVar5;
                        cVar2 = cVar5;
                        str2 = str11;
                        String str15 = str10;
                        str3 = str9;
                        if (str2 != null) {
                            if (z10) {
                                s10 = 0;
                                j("s4s-att-must-appear", new Object[]{wb.g.f35584r, wb.g.f35577n0}, jVar);
                                obj = null;
                            } else {
                                s10 = 0;
                                obj = null;
                                j("src-element.2.1", null, jVar);
                            }
                            str4 = "(no name)";
                        } else {
                            obj = null;
                            s10 = 0;
                            str4 = str2;
                        }
                        if (f10 != null) {
                            Object[] objArr2 = new Object[3];
                            objArr2[s10] = str4;
                            objArr2[1] = "(annotation?, (simpleType | complexType)?, (unique | key | keyref)*))";
                            objArr2[2] = hc.c.h(f10);
                            j("s4s-elt-must-match.1", objArr2, f10);
                        }
                        if (str3 != null && str15 != null) {
                            Object[] objArr3 = new Object[1];
                            objArr3[s10] = str4;
                            j("src-element.1", objArr3, jVar);
                        }
                        if (z11 && cVar7 != null) {
                            Object[] objArr4 = new Object[1];
                            objArr4[s10] = str4;
                            j("src-element.3", objArr4, jVar);
                        }
                        d(str4, uVar3, jVar);
                        if (tVar.f35784k == null) {
                            uVar4 = uVar;
                            org.apache.xerces.impl.dv.h hVar3 = obj;
                            this.f721e.m(uVar4.f806a);
                            lc.u uVar6 = tVar.f35776c;
                            org.apache.xerces.impl.dv.h hVar4 = tVar.f35784k;
                            r42 = hVar3;
                            if (wb.q.a(uVar6, hVar4.f32451a, this.f721e, hVar4) == null) {
                                Object[] objArr5 = new Object[2];
                                objArr5[s10] = str4;
                                objArr5[1] = tVar.f35784k.f32451a;
                                j("e-props-correct.2", objArr5, jVar);
                                tVar.f35784k = hVar3;
                                tVar.p(s10);
                                r42 = hVar3;
                            }
                        } else {
                            uVar4 = uVar;
                            r42 = obj;
                        }
                        tVar2 = tVar.f35785l;
                        if (tVar2 != null && !wb.q.p(tVar.f35776c, tVar2.f35776c, tVar2.f35782i)) {
                            Object[] objArr6 = new Object[2];
                            objArr6[s10] = str4;
                            objArr6[1] = cVar2.f29468a + ":" + cVar2.f29469b;
                            j("e-props-correct.4", objArr6, jVar);
                            tVar.f35785l = r42;
                        }
                        if (tVar.f35784k != null) {
                            if (uVar3.g() == 16) {
                                android.support.v4.media.session.b.a(uVar3);
                                throw r42;
                            }
                            if (uVar3.g() == 15 && ((wb.p) uVar3).k()) {
                                Object[] objArr7 = new Object[1];
                                objArr7[s10] = tVar.f35774a;
                                j("e-props-correct.5", objArr7, jVar);
                                tVar.f35784k = r42;
                                tVar.p(s10);
                            }
                        }
                        if (tVar.f35774a != null) {
                            return r42;
                        }
                        if (z10) {
                            eVar.l(tVar);
                            if (eVar.A(tVar.f35774a) == null) {
                                eVar.j(tVar);
                            }
                            String f02 = this.f717a.f0(uVar4);
                            wb.t B = eVar.B(tVar.f35774a, f02);
                            if (B == null) {
                                eVar.k(tVar, f02);
                            }
                            o oVar2 = this.f717a;
                            if (oVar2.I) {
                                if (B == null) {
                                    B = tVar;
                                }
                                oVar2.c(B);
                                return B;
                            }
                        }
                        return tVar;
                    }
                    eVar2 = eVar;
                    uVar3 = uVar2;
                    z11 = false;
                    if (uVar3 == null) {
                    }
                    cVar = cVar6;
                    if (uVar3 == null) {
                        uVar3 = tVar4.f35776c;
                    }
                    if (uVar3 == null) {
                    }
                    tVar5.f35776c = uVar3;
                    if (f10 != null) {
                    }
                    ic.c cVar72 = cVar;
                    tVar = tVar5;
                    cVar2 = cVar5;
                    str2 = str11;
                    String str152 = str10;
                    str3 = str9;
                    if (str2 != null) {
                    }
                    if (f10 != null) {
                    }
                    if (str3 != null) {
                        Object[] objArr32 = new Object[1];
                        objArr32[s10] = str4;
                        j("src-element.1", objArr32, jVar);
                    }
                    if (z11) {
                        Object[] objArr42 = new Object[1];
                        objArr42[s10] = str4;
                        j("src-element.3", objArr42, jVar);
                    }
                    d(str4, uVar3, jVar);
                    if (tVar.f35784k == null) {
                    }
                    tVar2 = tVar.f35785l;
                    if (tVar2 != null) {
                        Object[] objArr62 = new Object[2];
                        objArr62[s10] = str4;
                        objArr62[1] = cVar2.f29468a + ":" + cVar2.f29469b;
                        j("e-props-correct.4", objArr62, jVar);
                        tVar.f35785l = r42;
                    }
                    if (tVar.f35784k != null) {
                    }
                    if (tVar.f35774a != null) {
                    }
                }
            } else if (dVar3.a() == 1) {
                tVar5.f35775b = uVar5.f813h;
            } else {
                str = 0;
            }
            tVar5.f35775b = str;
            uVar2 = str;
            tVar5.f35781h = dVar == null ? uVar5.f811f : dVar.b();
            if (dVar2 == null) {
            }
            tVar5.f35781h = (short) (tVar5.f35781h & 7);
            tVar5.f35782i = (short) (b10 & 3);
            if (bool2.booleanValue()) {
            }
            if (bool != null) {
                tVar5.q();
            }
            if (str10 != null) {
            }
            if (cVar5 != null) {
            }
            f10 = hc.c.f(jVar);
            if (f10 == null) {
            }
            p10 = hc.c.p(jVar);
            if (p10 != null) {
            }
            if (lVar != null) {
            }
            tVar5.f35783j = fVar;
            if (f10 != null) {
            }
            uVar3 = uVar2;
            z11 = false;
            if (uVar3 == null) {
            }
            cVar = cVar6;
            if (uVar3 == null) {
            }
            if (uVar3 == null) {
            }
            tVar5.f35776c = uVar3;
            if (f10 != null) {
            }
            ic.c cVar722 = cVar;
            tVar = tVar5;
            cVar2 = cVar5;
            str2 = str11;
            String str1522 = str10;
            str3 = str9;
            if (str2 != null) {
            }
            if (f10 != null) {
            }
            if (str3 != null) {
            }
            if (z11) {
            }
            d(str4, uVar3, jVar);
            if (tVar.f35784k == null) {
            }
            tVar2 = tVar.f35785l;
            if (tVar2 != null) {
            }
            if (tVar.f35784k != null) {
            }
            if (tVar.f35774a != null) {
            }
        }
        uVar2 = null;
        tVar5.f35781h = dVar == null ? uVar5.f811f : dVar.b();
        if (dVar2 == null) {
        }
        tVar5.f35781h = (short) (tVar5.f35781h & 7);
        tVar5.f35782i = (short) (b10 & 3);
        if (bool2.booleanValue()) {
        }
        if (bool != null) {
        }
        if (str10 != null) {
        }
        if (cVar5 != null) {
        }
        f10 = hc.c.f(jVar);
        if (f10 == null) {
        }
        p10 = hc.c.p(jVar);
        if (p10 != null) {
        }
        if (lVar != null) {
        }
        tVar5.f35783j = fVar;
        if (f10 != null) {
        }
        uVar3 = uVar2;
        z11 = false;
        if (uVar3 == null) {
        }
        cVar = cVar6;
        if (uVar3 == null) {
        }
        if (uVar3 == null) {
        }
        tVar5.f35776c = uVar3;
        if (f10 != null) {
        }
        ic.c cVar7222 = cVar;
        tVar = tVar5;
        cVar2 = cVar5;
        str2 = str11;
        String str15222 = str10;
        str3 = str9;
        if (str2 != null) {
        }
        if (f10 != null) {
        }
        if (str3 != null) {
        }
        if (z11) {
        }
        d(str4, uVar3, jVar);
        if (tVar.f35784k == null) {
        }
        tVar2 = tVar.f35785l;
        if (tVar2 != null) {
        }
        if (tVar.f35784k != null) {
        }
        if (tVar.f35774a != null) {
        }
    }
}
