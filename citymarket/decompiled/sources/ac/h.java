package ac;

import wb.b0;
import wb.y;

/* loaded from: classes3.dex */
abstract class h extends i {

    /* renamed from: h, reason: collision with root package name */
    a f713h;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        b0[] f714a = new b0[10];

        /* renamed from: b, reason: collision with root package name */
        int[] f715b = new int[5];

        /* renamed from: c, reason: collision with root package name */
        int f716c = 0;

        a() {
        }

        void a(b0 b0Var) {
            int i10 = this.f715b[this.f716c];
            b0[] b0VarArr = this.f714a;
            if (i10 == b0VarArr.length) {
                b0[] b0VarArr2 = new b0[i10 * 2];
                System.arraycopy(b0VarArr, 0, b0VarArr2, 0, i10);
                this.f714a = b0VarArr2;
            }
            b0[] b0VarArr3 = this.f714a;
            int[] iArr = this.f715b;
            int i11 = this.f716c;
            int i12 = iArr[i11];
            iArr[i11] = i12 + 1;
            b0VarArr3[i12] = b0Var;
        }

        int b() {
            int[] iArr = this.f715b;
            int i10 = this.f716c;
            return iArr[i10] - iArr[i10 - 1];
        }

        b0[] c() {
            int[] iArr = this.f715b;
            int i10 = this.f716c;
            int i11 = iArr[i10] - iArr[i10 - 1];
            b0[] b0VarArr = null;
            if (i11 != 0) {
                b0[] b0VarArr2 = new b0[i11];
                System.arraycopy(this.f714a, iArr[i10 - 1], b0VarArr2, 0, i11);
                for (int i12 = this.f715b[this.f716c - 1]; i12 < this.f715b[this.f716c]; i12++) {
                    this.f714a[i12] = null;
                }
                b0VarArr = b0VarArr2;
            }
            this.f716c--;
            return b0VarArr;
        }

        void d() {
            int i10 = this.f716c + 1;
            this.f716c = i10;
            int[] iArr = this.f715b;
            if (i10 == iArr.length) {
                int[] iArr2 = new int[i10 * 2];
                System.arraycopy(iArr, 0, iArr2, 0, i10);
                this.f715b = iArr2;
            }
            int[] iArr3 = this.f715b;
            int i11 = this.f716c;
            iArr3[i11] = iArr3[i11 - 1];
        }
    }

    h(o oVar, f fVar) {
        super(oVar, fVar);
        this.f713h = new a();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private b0 t(he.j jVar, u uVar, wb.e eVar, int i10, boolean z10, lc.p pVar) {
        he.j jVar2;
        wb.l lVar;
        wb.l p10;
        he.j jVar3;
        bc.f fVar;
        b0 q10;
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        he.j f10 = hc.c.f(jVar);
        if (f10 == null || !hc.c.h(f10).equals(wb.g.f35564h)) {
            String p11 = hc.c.p(jVar);
            if (p11 == null) {
                jVar2 = f10;
                lVar = null;
                this.f713h.d();
                for (jVar3 = jVar2; jVar3 != null; jVar3 = hc.c.k(jVar3)) {
                    String h10 = hc.c.h(jVar3);
                    if (h10.equals(wb.g.f35584r)) {
                        q10 = this.f717a.T.r(jVar3, uVar, eVar, 0, pVar);
                    } else if (h10.equals(wb.g.f35594w)) {
                        q10 = this.f717a.U.w(jVar3, uVar, eVar);
                        if (q(q10)) {
                            j("cos-all-limited.1.2", null, jVar3);
                            q10 = null;
                        }
                    } else if (h10.equals(wb.g.f35576n)) {
                        q10 = s(jVar3, uVar, eVar, 0, pVar);
                    } else if (h10.equals(wb.g.P)) {
                        q10 = u(jVar3, uVar, eVar, 0, pVar);
                    } else if (h10.equals(wb.g.f35566i)) {
                        q10 = this.f717a.Z.q(jVar3, uVar, eVar);
                    } else {
                        Object[] objArr = new Object[3];
                        if (z10) {
                            objArr[0] = "choice";
                            objArr[1] = "(annotation?, (element | group | choice | sequence | any)*)";
                            objArr[2] = hc.c.h(jVar3);
                        } else {
                            objArr[0] = "sequence";
                            objArr[1] = "(annotation?, (element | group | choice | sequence | any)*)";
                            objArr[2] = hc.c.h(jVar3);
                        }
                        j("s4s-elt-must-match.1", objArr, jVar3);
                        q10 = null;
                    }
                    if (q10 != null) {
                        this.f713h.a(q10);
                    }
                }
                bc.d dVar = (bc.d) a10[f.f703x];
                bc.d dVar2 = (bc.d) a10[f.f701v];
                Long l10 = (Long) a10[f.U];
                y yVar = new y();
                yVar.f35799a = !z10 ? (short) 101 : (short) 102;
                yVar.f35801c = this.f713h.b();
                yVar.f35800b = this.f713h.c();
                if (lVar == null) {
                    fVar = new bc.f();
                    fVar.q(lVar);
                } else {
                    fVar = bc.f.f5314c;
                }
                yVar.f35802d = fVar;
                b0 b0Var = new b0();
                b0Var.f35498a = (short) 3;
                b0Var.f35500c = dVar.a();
                b0Var.f35501d = dVar2.a();
                b0Var.f35499b = yVar;
                b0Var.f35502e = fVar;
                b0 e10 = e(b0Var, !z10 ? wb.g.f35576n : wb.g.P, (he.j) jVar.z(), i10, l10.longValue());
                this.f719c.g(a10, uVar);
                return e10;
            }
            p10 = p(jVar, p11, a10, false, uVar);
        } else {
            p10 = m(f10, a10, false, uVar);
            f10 = hc.c.k(f10);
        }
        he.j jVar4 = f10;
        lVar = p10;
        jVar2 = jVar4;
        this.f713h.d();
        while (jVar3 != null) {
        }
        bc.d dVar3 = (bc.d) a10[f.f703x];
        bc.d dVar22 = (bc.d) a10[f.f701v];
        Long l102 = (Long) a10[f.U];
        y yVar2 = new y();
        yVar2.f35799a = !z10 ? (short) 101 : (short) 102;
        yVar2.f35801c = this.f713h.b();
        yVar2.f35800b = this.f713h.c();
        if (lVar == null) {
        }
        yVar2.f35802d = fVar;
        b0 b0Var2 = new b0();
        b0Var2.f35498a = (short) 3;
        b0Var2.f35500c = dVar3.a();
        b0Var2.f35501d = dVar22.a();
        b0Var2.f35499b = yVar2;
        b0Var2.f35502e = fVar;
        b0 e102 = e(b0Var2, !z10 ? wb.g.f35576n : wb.g.P, (he.j) jVar.z(), i10, l102.longValue());
        this.f719c.g(a10, uVar);
        return e102;
    }

    protected boolean q(b0 b0Var) {
        return b0Var != null && b0Var.f35498a == 3 && ((y) b0Var.f35499b).f35799a == 103;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    b0 r(he.j jVar, u uVar, wb.e eVar, int i10, lc.p pVar) {
        he.j jVar2;
        wb.l lVar;
        wb.l p10;
        he.j jVar3;
        bc.f fVar;
        b0 b0Var;
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        he.j f10 = hc.c.f(jVar);
        if (f10 == null || !hc.c.h(f10).equals(wb.g.f35564h)) {
            String p11 = hc.c.p(jVar);
            if (p11 == null) {
                jVar2 = f10;
                lVar = null;
                this.f713h.d();
                for (jVar3 = jVar2; jVar3 != null; jVar3 = hc.c.k(jVar3)) {
                    if (hc.c.h(jVar3).equals(wb.g.f35584r)) {
                        b0Var = this.f717a.T.r(jVar3, uVar, eVar, 1, pVar);
                    } else {
                        j("s4s-elt-must-match.1", new Object[]{"all", "(annotation?, element*)", hc.c.h(jVar3)}, jVar3);
                        b0Var = null;
                    }
                    if (b0Var != null) {
                        this.f713h.a(b0Var);
                    }
                }
                bc.d dVar = (bc.d) a10[f.f703x];
                bc.d dVar2 = (bc.d) a10[f.f701v];
                Long l10 = (Long) a10[f.U];
                y yVar = new y();
                yVar.f35799a = (short) 103;
                yVar.f35801c = this.f713h.b();
                yVar.f35800b = this.f713h.c();
                if (lVar == null) {
                    fVar = new bc.f();
                    fVar.q(lVar);
                } else {
                    fVar = bc.f.f5314c;
                }
                yVar.f35802d = fVar;
                b0 b0Var2 = new b0();
                b0Var2.f35498a = (short) 3;
                b0Var2.f35500c = dVar.a();
                b0Var2.f35501d = dVar2.a();
                b0Var2.f35499b = yVar;
                b0Var2.f35502e = fVar;
                b0 e10 = e(b0Var2, wb.g.f35562g, (he.j) jVar.z(), i10, l10.longValue());
                this.f719c.g(a10, uVar);
                return e10;
            }
            p10 = p(jVar, p11, a10, false, uVar);
        } else {
            p10 = m(f10, a10, false, uVar);
            f10 = hc.c.k(f10);
        }
        he.j jVar4 = f10;
        lVar = p10;
        jVar2 = jVar4;
        this.f713h.d();
        while (jVar3 != null) {
        }
        bc.d dVar3 = (bc.d) a10[f.f703x];
        bc.d dVar22 = (bc.d) a10[f.f701v];
        Long l102 = (Long) a10[f.U];
        y yVar2 = new y();
        yVar2.f35799a = (short) 103;
        yVar2.f35801c = this.f713h.b();
        yVar2.f35800b = this.f713h.c();
        if (lVar == null) {
        }
        yVar2.f35802d = fVar;
        b0 b0Var22 = new b0();
        b0Var22.f35498a = (short) 3;
        b0Var22.f35500c = dVar3.a();
        b0Var22.f35501d = dVar22.a();
        b0Var22.f35499b = yVar2;
        b0Var22.f35502e = fVar;
        b0 e102 = e(b0Var22, wb.g.f35562g, (he.j) jVar.z(), i10, l102.longValue());
        this.f719c.g(a10, uVar);
        return e102;
    }

    b0 s(he.j jVar, u uVar, wb.e eVar, int i10, lc.p pVar) {
        return t(jVar, uVar, eVar, i10, true, pVar);
    }

    b0 u(he.j jVar, u uVar, wb.e eVar, int i10, lc.p pVar) {
        return t(jVar, uVar, eVar, i10, false, pVar);
    }
}
