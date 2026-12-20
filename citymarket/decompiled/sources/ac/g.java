package ac;

import xb.a;
import xb.e;

/* loaded from: classes3.dex */
abstract class g extends i {
    public g(o oVar, f fVar) {
        super(oVar, fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean q(xb.c cVar, he.j jVar, u uVar, Object[] objArr) {
        String str;
        ?? r14;
        String h10;
        String str2;
        Object[] objArr2;
        String str3;
        String str4;
        String str5;
        Object[] objArr3;
        String str6;
        String str7;
        char c10;
        char c11;
        he.j f10 = hc.c.f(jVar);
        if (f10 == null) {
            j("s4s-elt-must-match.2", new Object[]{"identity constraint", "(annotation?, selector, field+)"}, jVar);
            return false;
        }
        String h11 = hc.c.h(f10);
        String str8 = wb.g.f35564h;
        if (h11.equals(str8)) {
            cVar.j(m(f10, objArr, false, uVar));
            f10 = hc.c.k(f10);
            if (f10 == null) {
                j("s4s-elt-must-match.2", new Object[]{"identity constraint", "(annotation?, selector, field+)"}, jVar);
                return false;
            }
        } else {
            String p10 = hc.c.p(jVar);
            if (p10 != null) {
                str = str8;
                r14 = 0;
                cVar.j(p(jVar, p10, objArr, false, uVar));
                h10 = hc.c.h(f10);
                str2 = wb.g.O;
                if (h10.equals(str2)) {
                    Object[] objArr4 = new Object[3];
                    objArr4[r14] = "identity constraint";
                    objArr4[1] = "(annotation?, selector, field+)";
                    objArr4[2] = str2;
                    j("s4s-elt-must-match.1", objArr4, f10);
                    return r14;
                }
                Object[] a10 = this.f719c.a(f10, r14, uVar);
                he.j f11 = hc.c.f(f10);
                if (f11 != null) {
                    if (hc.c.h(f11).equals(str)) {
                        cVar.j(m(f11, a10, r14, uVar));
                        f11 = hc.c.k(f11);
                        c10 = 1;
                        c11 = 2;
                    } else {
                        Object[] objArr5 = new Object[3];
                        objArr5[r14] = str2;
                        c10 = 1;
                        objArr5[1] = "(annotation?)";
                        c11 = 2;
                        objArr5[2] = hc.c.h(f11);
                        j("s4s-elt-must-match.1", objArr5, f11);
                    }
                    if (f11 != null) {
                        Object[] objArr6 = new Object[3];
                        objArr6[r14] = str2;
                        objArr6[c10] = "(annotation?)";
                        objArr6[c11] = hc.c.h(f11);
                        j("s4s-elt-must-match.1", objArr6, f11);
                    }
                } else {
                    String p11 = hc.c.p(f10);
                    if (p11 != null) {
                        objArr2 = a10;
                        str3 = "s4s-elt-must-match.1";
                        str4 = str2;
                        cVar.j(p(jVar, p11, objArr2, false, uVar));
                        Object[] objArr7 = objArr2;
                        str5 = (String) objArr7[f.T];
                        String str9 = "s4s-att-must-appear";
                        if (str5 != null) {
                            Object[] objArr8 = new Object[2];
                            objArr8[r14] = str4;
                            objArr8[1] = wb.g.E0;
                            j("s4s-att-must-appear", objArr8, f10);
                            return r14;
                        }
                        String v10 = hc.u.v(str5);
                        try {
                            cVar.s(new xb.e(new e.b(v10, this.f718b, uVar.f806a), cVar));
                            this.f719c.g(objArr7, uVar);
                            he.j k10 = hc.c.k(f10);
                            if (k10 == null) {
                                Object[] objArr9 = new Object[2];
                                objArr9[r14] = "identity constraint";
                                objArr9[1] = "(annotation?, selector, field+)";
                                j("s4s-elt-must-match.2", objArr9, f10);
                                return r14;
                            }
                            char c12 = 1;
                            he.j jVar2 = k10;
                            while (jVar2 != null) {
                                String h12 = hc.c.h(jVar2);
                                String str10 = wb.g.f35590u;
                                if (h12.equals(str10)) {
                                    Object[] a11 = this.f719c.a(jVar2, r14, uVar);
                                    he.j f12 = hc.c.f(jVar2);
                                    if (f12 != null && hc.c.h(f12).equals(wb.g.f35564h)) {
                                        cVar.j(m(f12, a11, r14, uVar));
                                        f12 = hc.c.k(f12);
                                    }
                                    if (f12 != null) {
                                        Object[] objArr10 = new Object[3];
                                        objArr10[r14] = str10;
                                        objArr10[1] = "(annotation?)";
                                        objArr10[2] = hc.c.h(f12);
                                        j(str3, objArr10, f12);
                                    } else {
                                        String p12 = hc.c.p(jVar2);
                                        if (p12 != null) {
                                            objArr3 = a11;
                                            str6 = str9;
                                            cVar.j(p(jVar, p12, a11, false, uVar));
                                            Object[] objArr11 = objArr3;
                                            str7 = (String) objArr11[f.T];
                                            if (str7 != null) {
                                                Object[] objArr12 = new Object[2];
                                                objArr12[r14] = str10;
                                                objArr12[1] = wb.g.E0;
                                                j(str6, objArr12, jVar2);
                                                this.f719c.g(objArr11, uVar);
                                                return r14;
                                            }
                                            String str11 = str6;
                                            String v11 = hc.u.v(str7);
                                            try {
                                                cVar.k(new xb.a(new a.b(v11, this.f718b, uVar.f806a), cVar));
                                                jVar2 = hc.c.k(jVar2);
                                                this.f719c.g(objArr11, uVar);
                                                str9 = str11;
                                            } catch (vb.b e10) {
                                                String a12 = e10.a();
                                                Object[] objArr13 = new Object[1];
                                                objArr13[r14] = v11;
                                                j(a12, objArr13, jVar2);
                                                this.f719c.g(objArr11, uVar);
                                                return r14;
                                            }
                                        }
                                    }
                                    objArr3 = a11;
                                    str6 = str9;
                                    Object[] objArr112 = objArr3;
                                    str7 = (String) objArr112[f.T];
                                    if (str7 != null) {
                                    }
                                } else {
                                    Object[] objArr14 = new Object[3];
                                    objArr14[r14] = "identity constraint";
                                    objArr14[c12] = "(annotation?, selector, field+)";
                                    objArr14[2] = str10;
                                    j(str3, objArr14, jVar2);
                                    jVar2 = hc.c.k(jVar2);
                                }
                                c12 = 1;
                            }
                            return cVar.o() > 0;
                        } catch (vb.b e11) {
                            String a13 = e11.a();
                            Object[] objArr15 = new Object[1];
                            objArr15[r14] = v10;
                            j(a13, objArr15, f10);
                            this.f719c.g(objArr7, uVar);
                            return r14;
                        }
                    }
                }
                objArr2 = a10;
                str3 = "s4s-elt-must-match.1";
                str4 = str2;
                Object[] objArr72 = objArr2;
                str5 = (String) objArr72[f.T];
                String str92 = "s4s-att-must-appear";
                if (str5 != null) {
                }
            }
        }
        str = str8;
        r14 = 0;
        h10 = hc.c.h(f10);
        str2 = wb.g.O;
        if (h10.equals(str2)) {
        }
    }
}
