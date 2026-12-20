package ac;

import java.util.ArrayList;
import java.util.Vector;

/* loaded from: classes3.dex */
class r extends i {

    /* renamed from: h, reason: collision with root package name */
    private boolean f805h;

    r(o oVar, f fVar) {
        super(oVar, fVar);
        this.f805h = false;
    }

    private org.apache.xerces.impl.dv.k q(String str, String str2, short s10) {
        android.support.v4.media.session.b.a(wb.e.M.Q("string"));
        if (s10 == 2) {
            this.f717a.getClass();
            throw null;
        }
        if (s10 == 8) {
            this.f717a.getClass();
            throw null;
        }
        if (s10 != 16) {
            return null;
        }
        this.f717a.getClass();
        throw null;
    }

    private org.apache.xerces.impl.dv.k r(he.j jVar, String str, ic.c cVar, short s10, u uVar) {
        lc.u uVar2;
        if (cVar == null || (uVar2 = (lc.u) this.f717a.y(uVar, 7, cVar, jVar)) == null) {
            return null;
        }
        if (uVar2.g() != 16) {
            j("cos-st-restricts.1.1", new Object[]{cVar.f29470c, str}, jVar);
            return null;
        }
        wb.p pVar = wb.e.L;
        if ((uVar2.c() & s10) == 0) {
            android.support.v4.media.session.b.a(uVar2);
            return null;
        }
        if (s10 == 2) {
            j("st-props-correct.3", new Object[]{str, cVar.f29470c}, jVar);
        } else if (s10 == 16) {
            j("cos-st-restricts.2.3.1.1", new Object[]{cVar.f29470c, str}, jVar);
        } else if (s10 == 8) {
            j("cos-st-restricts.3.3.1.1", new Object[]{cVar.f29470c, str}, jVar);
        }
        return null;
    }

    private String s(he.j jVar) {
        StringBuffer stringBuffer = new StringBuffer("#AnonType_");
        while (true) {
            jVar = hc.c.m(jVar);
            if (jVar == null || jVar == hc.c.o(hc.c.e(jVar))) {
                break;
            }
            stringBuffer.append(jVar.b(wb.g.f35577n0));
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0202 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0225 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private org.apache.xerces.impl.dv.k t(String str, he.j jVar, Object[] objArr, u uVar, wb.e eVar) {
        he.j jVar2;
        wb.l[] lVarArr;
        wb.l[] lVarArr2;
        short s10;
        boolean z10;
        boolean z11;
        boolean z12;
        he.j k10;
        ic.c cVar;
        he.j f10;
        String p10;
        he.j jVar3;
        Vector vector;
        Object[] objArr2;
        wb.l[] lVarArr3;
        he.j jVar4;
        wb.l[] lVarArr4;
        int i10;
        ArrayList arrayList;
        String str2;
        Object[] objArr3;
        bc.d dVar = (bc.d) objArr[f.f692p];
        if (dVar == null) {
            short s11 = uVar.f812g;
        } else {
            dVar.a();
        }
        he.j f11 = hc.c.f(jVar);
        if (f11 == null || !hc.c.h(f11).equals(wb.g.f35564h)) {
            String p11 = hc.c.p(jVar);
            if (p11 == null) {
                jVar2 = f11;
                lVarArr = null;
                if (jVar2 != null) {
                    j("s4s-elt-must-match.2", new Object[]{wb.g.R, "(annotation?, (restriction | list | union))"}, jVar);
                    q(str, uVar.f813h, (short) 2);
                    return null;
                }
                String h10 = hc.c.h(jVar2);
                if (h10.equals(wb.g.M)) {
                    s10 = 2;
                    z10 = true;
                    z11 = false;
                } else {
                    if (!h10.equals(wb.g.C)) {
                        if (!h10.equals(wb.g.T)) {
                            j("s4s-elt-must-match.1", new Object[]{wb.g.R, "(annotation?, (restriction | list | union))", h10}, jVar);
                            q(str, uVar.f813h, (short) 2);
                            return null;
                        }
                        s10 = 8;
                        z10 = false;
                        z11 = false;
                        z12 = true;
                        k10 = hc.c.k(jVar2);
                        if (k10 != null) {
                            j("s4s-elt-must-match.1", new Object[]{wb.g.R, "(annotation?, (restriction | list | union))", hc.c.h(k10)}, k10);
                        }
                        Object[] a10 = this.f719c.a(jVar2, false, uVar);
                        cVar = (ic.c) a10[!z10 ? f.f682k : f.f700u];
                        Vector vector2 = (Vector) a10[f.f702w];
                        f10 = hc.c.f(jVar2);
                        if (f10 == null && hc.c.h(f10).equals(wb.g.f35564h)) {
                            wb.l m10 = m(f10, a10, false, uVar);
                            if (m10 != null) {
                                lVarArr = lVarArr == null ? new wb.l[]{m10} : new wb.l[]{lVarArr[0], m10};
                            }
                            vector = vector2;
                            objArr2 = a10;
                            lVarArr3 = lVarArr;
                            jVar4 = hc.c.k(f10);
                        } else {
                            p10 = hc.c.p(jVar2);
                            if (p10 == null) {
                                jVar3 = f10;
                                vector = vector2;
                                objArr2 = a10;
                                wb.l p12 = p(jVar2, p10, objArr2, false, uVar);
                                if (lVarArr == null) {
                                    lVarArr3 = new wb.l[]{p12};
                                    jVar4 = jVar3;
                                } else {
                                    lVarArr3 = new wb.l[]{lVarArr[0], p12};
                                }
                            } else {
                                jVar3 = f10;
                                vector = vector2;
                                objArr2 = a10;
                                lVarArr3 = lVarArr;
                            }
                            jVar4 = jVar3;
                        }
                        if ((!z10 || z11) && cVar != null) {
                            lVarArr4 = lVarArr3;
                            short s12 = s10;
                            i10 = 2;
                            r(jVar2, str, cVar, s12, uVar);
                            if (this.f805h) {
                                this.f805h = false;
                                return null;
                            }
                        } else {
                            lVarArr4 = lVarArr3;
                            i10 = 2;
                        }
                        if (z12) {
                            Vector vector3 = vector;
                            if (vector3 != null && vector3.size() > 0) {
                                int size = vector3.size();
                                ArrayList arrayList2 = new ArrayList(size);
                                int i11 = 0;
                                while (i11 < size) {
                                    r(jVar2, str, (ic.c) vector3.elementAt(i11), (short) 8, uVar);
                                    i11++;
                                    size = size;
                                    vector3 = vector3;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                vector = vector3;
                                if (jVar4 != null || !hc.c.h(jVar4).equals(wb.g.R)) {
                                    if ((!z10 || z11) && cVar == null) {
                                        str2 = z11 ? "src-simple-type.3.b" : "src-simple-type.2.b";
                                        objArr3 = null;
                                    } else {
                                        objArr3 = null;
                                        if (z12 && (vector == null || vector.size() == 0)) {
                                            str2 = "src-union-memberTypes-or-simpleTypes";
                                        }
                                    }
                                    j(str2, objArr3, jVar2);
                                } else if (z10 || z11) {
                                    if (cVar != null) {
                                        j(z11 ? "src-simple-type.3.a" : "src-simple-type.2.a", null, jVar4);
                                    }
                                    w(jVar4, uVar, eVar);
                                    jVar4 = hc.c.k(jVar4);
                                } else if (z12) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList(i10);
                                    }
                                    do {
                                        w(jVar4, uVar, eVar);
                                        jVar4 = hc.c.k(jVar4);
                                        if (jVar4 == null) {
                                            break;
                                        }
                                    } while (hc.c.h(jVar4).equals(wb.g.R));
                                }
                                ArrayList arrayList3 = arrayList;
                                if (!z10 || z11) {
                                    this.f719c.g(objArr2, uVar);
                                    q(str, uVar.f813h, z10 ? (short) 2 : (short) 16);
                                    return null;
                                }
                                if (z12 && (arrayList3 == null || arrayList3.size() == 0)) {
                                    this.f719c.g(objArr2, uVar);
                                    q(str, uVar.f813h, (short) 8);
                                    return null;
                                }
                                Object[] objArr4 = objArr2;
                                if (z11 && u(null)) {
                                    throw null;
                                }
                                if (z10) {
                                    this.f717a.getClass();
                                    String str3 = uVar.f813h;
                                    if (lVarArr4 != null) {
                                        new bc.f(lVarArr4, lVarArr4.length);
                                    }
                                    throw null;
                                }
                                if (z11) {
                                    this.f717a.getClass();
                                    String str4 = uVar.f813h;
                                    if (lVarArr4 == null) {
                                        throw null;
                                    }
                                    new bc.f(lVarArr4, lVarArr4.length);
                                    throw null;
                                }
                                if (z12) {
                                    this.f717a.getClass();
                                    String str5 = uVar.f813h;
                                    if (lVarArr4 != null) {
                                        new bc.f(lVarArr4, lVarArr4.length);
                                    }
                                    throw null;
                                }
                                if (z10 && jVar4 != null) {
                                    he.j jVar5 = o(jVar4, null, null, uVar).f725b;
                                    this.f721e.m(uVar.f806a);
                                    throw null;
                                }
                                if (jVar4 != null) {
                                    if (z10) {
                                        Object[] objArr5 = new Object[3];
                                        objArr5[0] = wb.g.M;
                                        objArr5[1] = "(annotation?, (simpleType?, (minExclusive | minInclusive | maxExclusive | maxInclusive | totalDigits | fractionDigits | length | minLength | maxLength | enumeration | whiteSpace | pattern)*))";
                                        objArr5[i10] = hc.c.h(jVar4);
                                        j("s4s-elt-must-match.1", objArr5, jVar4);
                                    } else if (z11) {
                                        Object[] objArr6 = new Object[3];
                                        objArr6[0] = wb.g.C;
                                        objArr6[1] = "(annotation?, (simpleType?))";
                                        objArr6[i10] = hc.c.h(jVar4);
                                        j("s4s-elt-must-match.1", objArr6, jVar4);
                                    } else if (z12) {
                                        Object[] objArr7 = new Object[3];
                                        objArr7[0] = wb.g.T;
                                        objArr7[1] = "(annotation?, (simpleType*))";
                                        objArr7[i10] = hc.c.h(jVar4);
                                        j("s4s-elt-must-match.1", objArr7, jVar4);
                                    }
                                }
                                this.f719c.g(objArr4, uVar);
                                return null;
                            }
                            vector = vector3;
                        }
                        arrayList = null;
                        if (jVar4 != null) {
                        }
                        if (z10) {
                        }
                        if (z11) {
                        }
                        objArr3 = null;
                        j(str2, objArr3, jVar2);
                        ArrayList arrayList32 = arrayList;
                        if (z10) {
                        }
                        this.f719c.g(objArr2, uVar);
                        q(str, uVar.f813h, z10 ? (short) 2 : (short) 16);
                        return null;
                    }
                    s10 = 16;
                    z10 = false;
                    z11 = true;
                }
                z12 = false;
                k10 = hc.c.k(jVar2);
                if (k10 != null) {
                }
                Object[] a102 = this.f719c.a(jVar2, false, uVar);
                cVar = (ic.c) a102[!z10 ? f.f682k : f.f700u];
                Vector vector22 = (Vector) a102[f.f702w];
                f10 = hc.c.f(jVar2);
                if (f10 == null) {
                }
                p10 = hc.c.p(jVar2);
                if (p10 == null) {
                }
                jVar4 = jVar3;
                if (z10) {
                }
                lVarArr4 = lVarArr3;
                short s122 = s10;
                i10 = 2;
                r(jVar2, str, cVar, s122, uVar);
                if (this.f805h) {
                }
                if (z12) {
                }
                arrayList = null;
                if (jVar4 != null) {
                }
                if (z10) {
                }
                if (z11) {
                }
                objArr3 = null;
                j(str2, objArr3, jVar2);
                ArrayList arrayList322 = arrayList;
                if (z10) {
                }
                this.f719c.g(objArr2, uVar);
                q(str, uVar.f813h, z10 ? (short) 2 : (short) 16);
                return null;
            }
            lVarArr2 = new wb.l[]{p(jVar, p11, objArr, false, uVar)};
        } else {
            wb.l m11 = m(f11, objArr, false, uVar);
            lVarArr2 = m11 != null ? new wb.l[]{m11} : null;
            f11 = hc.c.k(f11);
        }
        jVar2 = f11;
        lVarArr = lVarArr2;
        if (jVar2 != null) {
        }
    }

    private boolean u(org.apache.xerces.impl.dv.k kVar) {
        if (kVar.a() == 2) {
            return true;
        }
        if (kVar.a() == 3) {
            lc.q d10 = kVar.d();
            if (d10.getLength() > 0) {
                android.support.v4.media.session.b.a(d10.d(0));
                throw null;
            }
        }
        return false;
    }

    private org.apache.xerces.impl.dv.k x(he.j jVar, Object[] objArr, u uVar, wb.e eVar) {
        t((String) objArr[f.f705z], jVar, objArr, uVar, eVar);
        return null;
    }

    org.apache.xerces.impl.dv.k v(he.j jVar, u uVar, wb.e eVar) {
        Object[] a10 = this.f719c.a(jVar, true, uVar);
        int i10 = f.f705z;
        String str = (String) a10[i10];
        if (str == null) {
            a10[i10] = "(no name)";
        }
        x(jVar, a10, uVar, eVar);
        this.f719c.g(a10, uVar);
        if (str != null) {
            return null;
        }
        j("s4s-att-must-appear", new Object[]{wb.g.R, wb.g.f35577n0}, jVar);
        return null;
    }

    org.apache.xerces.impl.dv.k w(he.j jVar, u uVar, wb.e eVar) {
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        t(s(jVar), jVar, a10, uVar, eVar);
        this.f719c.g(a10, uVar);
        return null;
    }
}
