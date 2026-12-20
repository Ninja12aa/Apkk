package ac;

import wb.b0;
import wb.c0;
import wb.y;

/* loaded from: classes3.dex */
class l extends h {

    /* renamed from: w, reason: collision with root package name */
    private static b0 f728w;

    /* renamed from: x, reason: collision with root package name */
    private static c0 f729x;

    /* renamed from: i, reason: collision with root package name */
    private String f730i;

    /* renamed from: j, reason: collision with root package name */
    private String f731j;

    /* renamed from: k, reason: collision with root package name */
    private short f732k;

    /* renamed from: l, reason: collision with root package name */
    private short f733l;

    /* renamed from: m, reason: collision with root package name */
    private short f734m;

    /* renamed from: n, reason: collision with root package name */
    private short f735n;

    /* renamed from: o, reason: collision with root package name */
    private lc.u f736o;

    /* renamed from: p, reason: collision with root package name */
    private wb.n f737p;

    /* renamed from: q, reason: collision with root package name */
    private b0 f738q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f739r;

    /* renamed from: s, reason: collision with root package name */
    private wb.p f740s;

    /* renamed from: t, reason: collision with root package name */
    private wb.l[] f741t;

    /* renamed from: u, reason: collision with root package name */
    private Object[] f742u;

    /* renamed from: v, reason: collision with root package name */
    private int f743v;

    private static final class a extends Exception {

        /* renamed from: a, reason: collision with root package name */
        Object[] f744a;

        /* renamed from: b, reason: collision with root package name */
        he.j f745b;

        a() {
            this.f744a = null;
            this.f745b = null;
        }

        a(String str, Object[] objArr, he.j jVar) {
            super(str);
            this.f744a = objArr;
            this.f745b = jVar;
        }
    }

    l(o oVar, f fVar) {
        super(oVar, fVar);
        this.f730i = null;
        this.f731j = null;
        this.f732k = (short) 2;
        this.f733l = (short) 0;
        this.f734m = (short) 0;
        this.f735n = (short) 0;
        this.f736o = null;
        this.f737p = null;
        this.f738q = null;
        this.f739r = false;
        this.f740s = null;
        this.f741t = null;
        this.f742u = null;
        this.f743v = 0;
    }

    private static c0 A() {
        if (f729x == null) {
            c0 c0Var = new c0();
            c0Var.f35510b = (short) 2;
            f729x = c0Var;
        }
        return f729x;
    }

    private void B(String str, Object[] objArr, he.j jVar) {
        if (str != null) {
            j(str, objArr, jVar);
        }
        this.f736o = wb.e.L;
        this.f735n = (short) 3;
        this.f738q = z();
        this.f737p.f35743e = A();
    }

    private boolean C(he.j jVar) {
        String h10 = hc.c.h(jVar);
        return h10.equals(wb.g.f35572l) || h10.equals(wb.g.f35574m) || h10.equals(wb.g.f35568j);
    }

    private void D(wb.n nVar, wb.n nVar2, String str, boolean z10, he.j jVar) {
        lc.q m10 = nVar.m();
        int length = m10.getLength();
        for (int i10 = 0; i10 < length; i10++) {
            wb.o oVar = (wb.o) m10.d(i10);
            lc.h k10 = nVar2.k(oVar.f35748a.i(), oVar.f35748a.getName());
            if (k10 == null) {
                String j10 = nVar2.j(oVar);
                if (j10 != null) {
                    throw new a("ct-props-correct.5", new Object[]{str, j10, oVar.f35748a.getName()}, jVar);
                }
            } else if (k10 != oVar && z10) {
                j("ct-props-correct.4", new Object[]{str, oVar.f35748a.getName()}, jVar);
                nVar2.p(k10, oVar);
            }
        }
        if (z10) {
            c0 c0Var = nVar2.f35743e;
            c0 c0Var2 = nVar.f35743e;
            if (c0Var == null) {
                nVar2.f35743e = c0Var2;
            } else if (c0Var2 != null) {
                c0 q10 = c0Var.q(c0Var2, c0Var.f35510b);
                nVar2.f35743e = q10;
                if (q10 == null) {
                    throw new a("src-ct.5", new Object[]{str}, jVar);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x00b9, code lost:
    
        if (r1 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0048, code lost:
    
        if (((wb.y) r0.f35499b).f35801c == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x004a, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0073, code lost:
    
        if (((wb.y) r0.f35499b).f35801c == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0094, code lost:
    
        if (((wb.y) r0.f35499b).f35801c == 0) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011c A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void E(he.j jVar, boolean z10, boolean z11, u uVar, wb.e eVar) {
        b0 b0Var;
        he.j jVar2;
        boolean z12;
        b0 b0Var2 = null;
        if (jVar != null) {
            String h10 = hc.c.h(jVar);
            if (!h10.equals(wb.g.f35594w)) {
                if (h10.equals(wb.g.P)) {
                    b0Var = u(jVar, uVar, eVar, 0, this.f740s);
                    if (b0Var != null) {
                    }
                    z12 = false;
                } else if (h10.equals(wb.g.f35576n)) {
                    b0Var = s(jVar, uVar, eVar, 0, this.f740s);
                    if (b0Var != null) {
                        if (b0Var.f35500c == 0) {
                        }
                    }
                    z12 = false;
                } else if (h10.equals(wb.g.f35562g)) {
                    b0Var = r(jVar, uVar, eVar, 8, this.f740s);
                    if (b0Var != null) {
                    }
                    z12 = false;
                } else {
                    jVar2 = jVar;
                    b0Var = null;
                }
                jVar2 = hc.c.k(jVar);
                if (z12) {
                    he.j f10 = hc.c.f(jVar);
                    if (f10 != null && hc.c.h(f10).equals(wb.g.f35564h)) {
                        f10 = hc.c.k(f10);
                    }
                }
                b0Var2 = b0Var;
                if (b0Var2 == null && z10) {
                    b0Var2 = wb.q.t();
                }
                this.f738q = b0Var2;
                if (b0Var2 != null) {
                    this.f735n = (short) 0;
                } else if (z10) {
                    this.f735n = (short) 3;
                } else {
                    this.f735n = (short) 2;
                }
                if (jVar2 == null) {
                    if (!C(jVar2)) {
                        throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, hc.c.h(jVar2)}, jVar2);
                    }
                    he.j n10 = n(jVar2, this.f737p, uVar, eVar, this.f740s);
                    if (n10 != null) {
                        throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, hc.c.h(n10)}, n10);
                    }
                    if (z11) {
                        return;
                    }
                    this.f737p.o();
                    return;
                }
                return;
            }
            b0Var = this.f717a.U.w(jVar, uVar, eVar);
            jVar2 = hc.c.k(jVar);
        } else {
            b0Var = null;
            jVar2 = null;
        }
        z12 = false;
        if (z12) {
        }
        b0Var2 = b0Var;
        if (b0Var2 == null) {
            b0Var2 = wb.q.t();
        }
        this.f738q = b0Var2;
        if (b0Var2 != null) {
        }
        if (jVar2 == null) {
        }
    }

    private void F(he.j jVar, boolean z10, u uVar, wb.e eVar) {
        Object[] objArr;
        Object[] s10;
        String str;
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        Boolean bool = (Boolean) a10[f.f704y];
        boolean booleanValue = bool != null ? bool.booleanValue() : z10;
        he.j f10 = hc.c.f(jVar);
        if (f10 == null || !hc.c.h(f10).equals(wb.g.f35564h)) {
            String p10 = hc.c.p(jVar);
            if (p10 != null) {
                v(p(jVar, p10, a10, false, uVar));
            }
        } else {
            v(m(f10, a10, false, uVar));
            f10 = hc.c.k(f10);
        }
        if (f10 == null) {
            this.f719c.g(a10, uVar);
            throw new a("s4s-elt-invalid-content.2", new Object[]{this.f730i, wb.g.f35578o}, jVar);
        }
        String h10 = hc.c.h(f10);
        if (h10.equals(wb.g.M)) {
            this.f732k = (short) 2;
        } else {
            if (!h10.equals(wb.g.f35588t)) {
                this.f719c.g(a10, uVar);
                throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, h10}, f10);
            }
            this.f732k = (short) 1;
        }
        he.j k10 = hc.c.k(f10);
        if (k10 != null) {
            this.f719c.g(a10, uVar);
            throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, hc.c.h(k10)}, k10);
        }
        Object[] a11 = this.f719c.a(f10, false, uVar);
        ic.c cVar = (ic.c) a11[f.f682k];
        if (cVar == null) {
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
            throw new a("s4s-att-must-appear", new Object[]{h10, "base"}, f10);
        }
        lc.u uVar2 = (lc.u) this.f717a.y(uVar, 7, cVar, f10);
        if (uVar2 == null) {
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
            throw new a();
        }
        if (!(uVar2 instanceof wb.p)) {
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
            throw new a("src-ct.1", new Object[]{this.f730i, uVar2.getName()}, f10);
        }
        wb.p pVar = (wb.p) uVar2;
        this.f736o = pVar;
        if ((pVar.c() & this.f732k) != 0) {
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
            throw new a(this.f732k == 1 ? "cos-ct-extends.1.1" : "derivation-ok-restriction.1", new Object[]{this.f730i, this.f736o.getName()}, f10);
        }
        he.j f11 = hc.c.f(f10);
        if (f11 != null) {
            String h11 = hc.c.h(f11);
            String str2 = wb.g.f35564h;
            if (h11.equals(str2)) {
                v(m(f11, a11, false, uVar));
                f11 = hc.c.k(f11);
            } else {
                String p11 = hc.c.p(f11);
                if (p11 != null) {
                    str = str2;
                    objArr = a11;
                    v(p(f11, p11, a11, false, uVar));
                    if (f11 != null && hc.c.h(f11).equals(str)) {
                        this.f719c.g(a10, uVar);
                        this.f719c.g(objArr, uVar);
                        throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, str}, f11);
                    }
                }
            }
            str = str2;
            objArr = a11;
            if (f11 != null) {
                this.f719c.g(a10, uVar);
                this.f719c.g(objArr, uVar);
                throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, str}, f11);
            }
        } else {
            objArr = a11;
            String p12 = hc.c.p(f11);
            if (p12 != null) {
                v(p(f11, p12, objArr, false, uVar));
            }
        }
        try {
            E(f11, booleanValue, true, uVar, eVar);
            b0 b0Var = (b0) pVar.r();
            if (this.f732k != 2) {
                if (this.f738q == null) {
                    this.f735n = pVar.getContentType();
                    pVar.s();
                    this.f738q = b0Var;
                } else if (pVar.getContentType() != 0) {
                    if (this.f735n == 2 && pVar.getContentType() != 2) {
                        this.f719c.g(a10, uVar);
                        this.f719c.g(objArr, uVar);
                        throw new a("cos-ct-extends.1.4.3.2.2.1.a", new Object[]{this.f730i}, f11);
                    }
                    if (this.f735n == 3 && pVar.getContentType() != 3) {
                        this.f719c.g(a10, uVar);
                        this.f719c.g(objArr, uVar);
                        throw new a("cos-ct-extends.1.4.3.2.2.1.b", new Object[]{this.f730i}, f11);
                    }
                    b0 b0Var2 = this.f738q;
                    if ((b0Var2.f35498a == 3 && ((y) b0Var2.f35499b).f35799a == 103) || (((b0) pVar.r()).f35498a == 3 && ((y) ((b0) pVar.r()).f35499b).f35799a == 103)) {
                        this.f719c.g(a10, uVar);
                        this.f719c.g(objArr, uVar);
                        throw new a("cos-all-limited.1.2", new Object[0], f11);
                    }
                    y yVar = new y();
                    yVar.f35799a = (short) 102;
                    yVar.f35801c = 2;
                    b0[] b0VarArr = new b0[2];
                    yVar.f35800b = b0VarArr;
                    b0VarArr[0] = (b0) pVar.r();
                    yVar.f35800b[1] = this.f738q;
                    bc.f fVar = bc.f.f5314c;
                    yVar.f35802d = fVar;
                    b0 b0Var3 = new b0();
                    b0Var3.f35498a = (short) 3;
                    b0Var3.f35499b = yVar;
                    b0Var3.f35502e = fVar;
                    this.f738q = b0Var3;
                }
                this.f737p.o();
                try {
                    D(pVar.n(), this.f737p, this.f730i, true, f11);
                } catch (a e10) {
                    this.f719c.g(a10, uVar);
                    this.f719c.g(objArr, uVar);
                    throw e10;
                }
            } else {
                if (this.f735n == 3 && pVar.getContentType() != 3) {
                    this.f719c.g(a10, uVar);
                    this.f719c.g(objArr, uVar);
                    throw new a("derivation-ok-restriction.5.4.1.2", new Object[]{this.f730i, pVar.getName()}, f11);
                }
                try {
                    D(pVar.n(), this.f737p, this.f730i, false, f11);
                    this.f737p.o();
                    if (pVar != wb.e.L && (s10 = this.f737p.s(this.f730i, pVar.n())) != null) {
                        this.f719c.g(a10, uVar);
                        this.f719c.g(objArr, uVar);
                        throw new a((String) s10[s10.length - 1], s10, f11);
                    }
                } catch (a e11) {
                    this.f719c.g(a10, uVar);
                    this.f719c.g(objArr, uVar);
                    throw e11;
                }
            }
            this.f719c.g(a10, uVar);
            this.f719c.g(objArr, uVar);
        } catch (a e12) {
            this.f719c.g(a10, uVar);
            this.f719c.g(objArr, uVar);
            throw e12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private wb.p G(he.j jVar, String str, Object[] objArr, u uVar, wb.e eVar) {
        he.j jVar2;
        boolean booleanValue;
        this.f740s = new wb.p();
        this.f737p = new wb.n();
        Boolean bool = (Boolean) objArr[f.f678i];
        bc.d dVar = (bc.d) objArr[f.f684l];
        Boolean bool2 = (Boolean) objArr[f.f704y];
        bc.d dVar2 = (bc.d) objArr[f.f692p];
        this.f730i = str;
        this.f740s.v(str);
        this.f731j = uVar.f813h;
        this.f734m = dVar == null ? uVar.f811f : dVar.b();
        short b10 = dVar2 == null ? uVar.f812g : dVar2.b();
        this.f734m = (short) (this.f734m & 3);
        this.f733l = (short) (b10 & 3);
        this.f739r = bool != null && bool.booleanValue();
        this.f741t = null;
        try {
            he.j f10 = hc.c.f(jVar);
            if (f10 != null) {
                String h10 = hc.c.h(f10);
                String str2 = wb.g.f35564h;
                if (h10.equals(str2)) {
                    v(m(f10, objArr, false, uVar));
                    f10 = hc.c.k(f10);
                } else {
                    String p10 = hc.c.p(jVar);
                    if (p10 != null) {
                        v(p(jVar, p10, objArr, false, uVar));
                    }
                }
                if (f10 != null && hc.c.h(f10).equals(str2)) {
                    throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, str2}, f10);
                }
            } else {
                String p11 = hc.c.p(jVar);
                if (p11 != null) {
                    v(p(jVar, p11, objArr, false, uVar));
                }
            }
            jVar2 = f10;
        } catch (a e10) {
            B(e10.getMessage(), e10.f744a, e10.f745b);
        }
        if (jVar2 != null) {
            if (hc.c.h(jVar2).equals(wb.g.Q)) {
                J(jVar2, uVar, eVar);
                he.j k10 = hc.c.k(jVar2);
                if (k10 != null) {
                    throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, hc.c.h(k10)}, k10);
                }
            } else if (hc.c.h(jVar2).equals(wb.g.f35578o)) {
                F(jVar2, bool2.booleanValue(), uVar, eVar);
                he.j k11 = hc.c.k(jVar2);
                if (k11 != null) {
                    throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, hc.c.h(k11)}, k11);
                }
            } else {
                this.f736o = wb.e.L;
                this.f732k = (short) 2;
                booleanValue = bool2.booleanValue();
            }
            wb.p pVar = this.f740s;
            String str3 = this.f730i;
            String str4 = this.f731j;
            lc.u uVar2 = this.f736o;
            short s10 = this.f732k;
            short s11 = this.f733l;
            short s12 = this.f734m;
            short s13 = this.f735n;
            boolean z10 = this.f739r;
            wb.n nVar = this.f737p;
            b0 b0Var = this.f738q;
            wb.l[] lVarArr = this.f741t;
            pVar.x(str3, str4, uVar2, s10, s11, s12, s13, z10, nVar, null, b0Var, new bc.f(lVarArr, lVarArr != null ? lVarArr.length : 0));
            return this.f740s;
        }
        this.f736o = wb.e.L;
        this.f732k = (short) 2;
        booleanValue = bool2.booleanValue();
        E(jVar2, booleanValue, false, uVar, eVar);
        wb.p pVar2 = this.f740s;
        String str32 = this.f730i;
        String str42 = this.f731j;
        lc.u uVar22 = this.f736o;
        short s102 = this.f732k;
        short s112 = this.f733l;
        short s122 = this.f734m;
        short s132 = this.f735n;
        boolean z102 = this.f739r;
        wb.n nVar2 = this.f737p;
        b0 b0Var2 = this.f738q;
        wb.l[] lVarArr2 = this.f741t;
        pVar2.x(str32, str42, uVar22, s102, s112, s122, s132, z102, nVar2, null, b0Var2, new bc.f(lVarArr2, lVarArr2 != null ? lVarArr2.length : 0));
        return this.f740s;
    }

    private void J(he.j jVar, u uVar, wb.e eVar) {
        he.j jVar2;
        he.j jVar3;
        String str;
        he.j jVar4;
        he.j jVar5;
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        this.f735n = (short) 1;
        this.f738q = null;
        he.j f10 = hc.c.f(jVar);
        if (f10 == null || !hc.c.h(f10).equals(wb.g.f35564h)) {
            String p10 = hc.c.p(jVar);
            if (p10 != null) {
                v(p(jVar, p10, a10, false, uVar));
            }
            jVar2 = f10;
        } else {
            v(m(f10, a10, false, uVar));
            jVar2 = hc.c.k(f10);
        }
        if (jVar2 == null) {
            this.f719c.g(a10, uVar);
            throw new a("s4s-elt-invalid-content.2", new Object[]{this.f730i, wb.g.Q}, jVar);
        }
        String h10 = hc.c.h(jVar2);
        if (h10.equals(wb.g.M)) {
            this.f732k = (short) 2;
        } else {
            if (!h10.equals(wb.g.f35588t)) {
                this.f719c.g(a10, uVar);
                throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, h10}, jVar2);
            }
            this.f732k = (short) 1;
        }
        he.j k10 = hc.c.k(jVar2);
        if (k10 != null) {
            this.f719c.g(a10, uVar);
            throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, hc.c.h(k10)}, k10);
        }
        Object[] a11 = this.f719c.a(jVar2, false, uVar);
        ic.c cVar = (ic.c) a11[f.f682k];
        if (cVar == null) {
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
            throw new a("s4s-att-must-appear", new Object[]{h10, "base"}, jVar2);
        }
        lc.u uVar2 = (lc.u) this.f717a.y(uVar, 7, cVar, jVar2);
        if (uVar2 == null) {
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
            throw new a();
        }
        this.f736o = uVar2;
        if (uVar2.g() != 15) {
            android.support.v4.media.session.b.a(uVar2);
            if (this.f732k != 2) {
                throw null;
            }
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
            throw null;
        }
        wb.p pVar = (wb.p) uVar2;
        short c10 = pVar.c();
        if (pVar.getContentType() == 1) {
            pVar.s();
        } else if (this.f732k != 2 || pVar.getContentType() != 3 || !((b0) pVar.r()).k()) {
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
            throw new a("src-ct.2.1", new Object[]{this.f730i, pVar.getName()}, jVar2);
        }
        if ((c10 & this.f732k) != 0) {
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
            throw new a(this.f732k == 1 ? "cos-ct-extends.1.1" : "derivation-ok-restriction.1", new Object[]{this.f730i, this.f736o.getName()}, jVar2);
        }
        he.j f11 = hc.c.f(jVar2);
        if (f11 != null) {
            String h11 = hc.c.h(f11);
            String str2 = wb.g.f35564h;
            if (h11.equals(str2)) {
                v(m(f11, a11, false, uVar));
                jVar5 = hc.c.k(f11);
                str = str2;
            } else {
                String p11 = hc.c.p(jVar2);
                if (p11 != null) {
                    str = str2;
                    jVar4 = f11;
                    v(p(jVar2, p11, a11, false, uVar));
                } else {
                    str = str2;
                    jVar4 = f11;
                }
                jVar5 = jVar4;
            }
            if (jVar5 != null && hc.c.h(jVar5).equals(str)) {
                this.f719c.g(a10, uVar);
                this.f719c.g(a11, uVar);
                throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, str}, jVar5);
            }
            jVar3 = jVar5;
        } else {
            String p12 = hc.c.p(jVar2);
            if (p12 != null) {
                v(p(jVar2, p12, a11, false, uVar));
            }
            jVar3 = f11;
        }
        if (this.f732k == 2) {
            if (jVar3 == null || !hc.c.h(jVar3).equals(wb.g.R)) {
                this.f719c.g(a10, uVar);
                this.f719c.g(a11, uVar);
                throw new a("src-ct.2.2", new Object[]{this.f730i}, jVar3);
            }
            this.f717a.X.w(jVar3, uVar, eVar);
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
            throw new a();
        }
        if (jVar3 != null) {
            if (!C(jVar3)) {
                this.f719c.g(a10, uVar);
                this.f719c.g(a11, uVar);
                throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, hc.c.h(jVar3)}, jVar3);
            }
            he.j n10 = n(jVar3, this.f737p, uVar, eVar, this.f740s);
            if (n10 != null) {
                this.f719c.g(a10, uVar);
                this.f719c.g(a11, uVar);
                throw new a("s4s-elt-invalid-content.1", new Object[]{this.f730i, hc.c.h(n10)}, n10);
            }
            this.f737p.o();
        }
        try {
            D(pVar.n(), this.f737p, this.f730i, true, jVar);
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
        } catch (a e10) {
            this.f719c.g(a10, uVar);
            this.f719c.g(a11, uVar);
            throw e10;
        }
    }

    private void v(wb.l lVar) {
        if (lVar == null) {
            return;
        }
        wb.l[] lVarArr = this.f741t;
        if (lVarArr == null) {
            this.f741t = new wb.l[1];
        } else {
            wb.l[] lVarArr2 = new wb.l[lVarArr.length + 1];
            System.arraycopy(lVarArr, 0, lVarArr2, 0, lVarArr.length);
            this.f741t = lVarArr2;
        }
        wb.l[] lVarArr3 = this.f741t;
        lVarArr3[lVarArr3.length - 1] = lVar;
    }

    private void w() {
        if (this.f742u == null) {
            this.f742u = new Object[11];
            this.f743v = 0;
        }
        int i10 = this.f743v;
        Object[] objArr = this.f742u;
        if (i10 == objArr.length) {
            Object[] objArr2 = new Object[i10 + 11];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            this.f742u = objArr2;
        }
        Object[] objArr3 = this.f742u;
        int i11 = this.f743v;
        int i12 = i11 + 1;
        objArr3[i11] = this.f740s;
        int i13 = i11 + 2;
        this.f743v = i13;
        objArr3[i12] = this.f739r ? Boolean.TRUE : Boolean.FALSE;
        objArr3[i13] = this.f730i;
        objArr3[i11 + 3] = this.f731j;
        this.f743v = i11 + 5;
        objArr3[i11 + 4] = new Integer((this.f732k << 16) + this.f733l);
        Object[] objArr4 = this.f742u;
        int i14 = this.f743v;
        this.f743v = i14 + 1;
        objArr4[i14] = new Integer((this.f734m << 16) + this.f735n);
        Object[] objArr5 = this.f742u;
        int i15 = this.f743v;
        objArr5[i15] = this.f736o;
        objArr5[i15 + 1] = this.f737p;
        objArr5[i15 + 2] = this.f738q;
        objArr5[i15 + 3] = null;
        this.f743v = i15 + 5;
        objArr5[i15 + 4] = this.f741t;
    }

    private void x() {
        Object[] objArr = this.f742u;
        int i10 = this.f743v;
        int i11 = i10 - 1;
        this.f743v = i11;
        this.f741t = (wb.l[]) objArr[i11];
        int i12 = i10 - 2;
        this.f743v = i12;
        android.support.v4.media.session.b.a(objArr[i12]);
        Object[] objArr2 = this.f742u;
        int i13 = this.f743v;
        int i14 = i13 - 1;
        this.f743v = i14;
        this.f738q = (b0) objArr2[i14];
        int i15 = i13 - 2;
        this.f743v = i15;
        this.f737p = (wb.n) objArr2[i15];
        int i16 = i13 - 3;
        this.f743v = i16;
        this.f736o = (lc.u) objArr2[i16];
        int i17 = i13 - 4;
        this.f743v = i17;
        int intValue = ((Integer) objArr2[i17]).intValue();
        this.f734m = (short) (intValue >> 16);
        this.f735n = (short) intValue;
        Object[] objArr3 = this.f742u;
        int i18 = this.f743v - 1;
        this.f743v = i18;
        int intValue2 = ((Integer) objArr3[i18]).intValue();
        this.f732k = (short) (intValue2 >> 16);
        this.f733l = (short) intValue2;
        Object[] objArr4 = this.f742u;
        int i19 = this.f743v;
        int i20 = i19 - 1;
        this.f743v = i20;
        this.f731j = (String) objArr4[i20];
        int i21 = i19 - 2;
        this.f743v = i21;
        this.f730i = (String) objArr4[i21];
        int i22 = i19 - 3;
        this.f743v = i22;
        this.f739r = ((Boolean) objArr4[i22]).booleanValue();
        Object[] objArr5 = this.f742u;
        int i23 = this.f743v - 1;
        this.f743v = i23;
        this.f740s = (wb.p) objArr5[i23];
    }

    private String y(he.j jVar) {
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

    private static b0 z() {
        if (f728w == null) {
            b0 b0Var = new b0();
            b0Var.f35498a = (short) 2;
            b0Var.f35499b = A();
            b0Var.f35500c = 0;
            b0Var.f35501d = -1;
            y yVar = new y();
            yVar.f35799a = (short) 102;
            yVar.f35801c = 1;
            yVar.f35800b = new b0[]{b0Var};
            b0 b0Var2 = new b0();
            b0Var2.f35498a = (short) 3;
            b0Var2.f35499b = yVar;
            f728w = b0Var2;
        }
        return f728w;
    }

    wb.p H(he.j jVar, u uVar, wb.e eVar) {
        Object[] a10 = this.f719c.a(jVar, true, uVar);
        String str = (String) a10[f.f705z];
        w();
        wb.p G = G(jVar, str, a10, uVar, eVar);
        x();
        eVar.b(G, this.f717a.p(jVar));
        if (str == null) {
            j("s4s-att-must-appear", new Object[]{wb.g.f35580p, wb.g.f35577n0}, jVar);
            G = null;
        } else {
            if (eVar.G(G.getName()) == null) {
                eVar.h(G);
            }
            String f02 = this.f717a.f0(uVar);
            lc.u H = eVar.H(G.getName(), f02);
            if (H == null) {
                eVar.i(G, f02);
            }
            o oVar = this.f717a;
            if (oVar.I) {
                if (H != null && (H instanceof wb.p)) {
                    G = (wb.p) H;
                }
                oVar.f(G);
            }
        }
        this.f719c.g(a10, uVar);
        return G;
    }

    wb.p I(he.j jVar, u uVar, wb.e eVar) {
        Object[] a10 = this.f719c.a(jVar, false, uVar);
        String y10 = y(jVar);
        w();
        wb.p G = G(jVar, y10, a10, uVar, eVar);
        x();
        eVar.b(G, this.f717a.p(jVar));
        G.u();
        this.f719c.g(a10, uVar);
        return G;
    }
}
