package yb;

import lc.t;
import wb.b0;
import wb.p;
import wb.s;
import wb.y;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: d, reason: collision with root package name */
    private static final j f36639d = new j();

    /* renamed from: a, reason: collision with root package name */
    private int f36640a;

    /* renamed from: b, reason: collision with root package name */
    private int f36641b;

    /* renamed from: c, reason: collision with root package name */
    private final b f36642c;

    public a(b bVar) {
        this.f36642c = bVar;
    }

    private qb.d a(b0 b0Var) {
        int i10;
        int i11 = b0Var.f35501d;
        int i12 = b0Var.f35500c;
        short s10 = b0Var.f35498a;
        if (s10 == 2 || s10 == 1) {
            return b(b0Var, i12, i11);
        }
        qb.d dVar = null;
        if (s10 != 3) {
            return null;
        }
        y yVar = (y) b0Var.f35499b;
        int i13 = 0;
        if (yVar.f35801c == 1 && (i12 != 1 || i11 != 1)) {
            return b(yVar.f35800b[0], i12, i11);
        }
        int i14 = 0;
        while (true) {
            i10 = yVar.f35801c;
            if (i13 >= i10) {
                break;
            }
            qb.d a10 = a(yVar.f35800b[i13]);
            if (a10 != null) {
                i14++;
                if (dVar != null) {
                    a10 = this.f36642c.a(yVar.f35799a, dVar, a10);
                }
                dVar = a10;
            }
            i13++;
        }
        return (dVar == null || yVar.f35799a != 101 || i14 >= i10) ? dVar : this.f36642c.d(5, dVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x009c, code lost:
    
        if (r13 == 0) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private qb.d b(b0 b0Var, int i10, int i11) {
        qb.d c10;
        if (i10 == 1 && i11 == 1) {
            b bVar = this.f36642c;
            short s10 = b0Var.f35498a;
            t tVar = b0Var.f35499b;
            int i12 = this.f36641b;
            this.f36641b = i12 + 1;
            int i13 = this.f36640a;
            this.f36640a = i13 + 1;
            return bVar.b(s10, tVar, i12, i13);
        }
        if (i10 == 0 && i11 == 1) {
            b bVar2 = this.f36642c;
            short s11 = b0Var.f35498a;
            t tVar2 = b0Var.f35499b;
            int i14 = this.f36641b;
            this.f36641b = i14 + 1;
            int i15 = this.f36640a;
            this.f36640a = i15 + 1;
            return this.f36642c.d(5, bVar2.b(s11, tVar2, i14, i15));
        }
        if (i10 != 0 || i11 != -1) {
            if (i10 == 1 && i11 == -1) {
                b bVar3 = this.f36642c;
                short s12 = b0Var.f35498a;
                t tVar3 = b0Var.f35499b;
                int i16 = this.f36641b;
                this.f36641b = i16 + 1;
                int i17 = this.f36640a;
                this.f36640a = i17 + 1;
                c10 = bVar3.b(s12, tVar3, i16, i17);
            } else {
                b bVar4 = this.f36642c;
                short s13 = b0Var.f35498a;
                t tVar4 = b0Var.f35499b;
                int i18 = this.f36641b;
                this.f36641b = i18 + 1;
                int i19 = this.f36640a;
                this.f36640a = i19 + 1;
                c10 = bVar4.c(s13, tVar4, i10, i11, i18, i19);
            }
            return this.f36642c.d(6, c10);
        }
        b bVar5 = this.f36642c;
        short s14 = b0Var.f35498a;
        t tVar5 = b0Var.f35499b;
        int i20 = this.f36641b;
        this.f36641b = i20 + 1;
        int i21 = this.f36640a;
        this.f36640a = i21 + 1;
        c10 = bVar5.b(s14, tVar5, i20, i21);
        return this.f36642c.d(4, c10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0085, code lost:
    
        if (r3 != null) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private qb.d c(b0 b0Var, boolean z10) {
        boolean z11;
        qb.d g10;
        int i10;
        int i11 = b0Var.f35501d;
        int i12 = b0Var.f35500c;
        int i13 = 0;
        if (z10) {
            if (i12 > 1) {
                i12 = (i11 > i12 || b0Var.l()) ? 1 : 2;
                z11 = true;
            } else {
                z11 = false;
            }
            if (i11 > 1) {
                i11 = 2;
                z11 = true;
            }
        } else {
            z11 = false;
        }
        short s10 = b0Var.f35498a;
        if (s10 == 2 || s10 == 1) {
            b bVar = this.f36642c;
            t tVar = b0Var.f35499b;
            int i14 = this.f36641b;
            this.f36641b = i14 + 1;
            int i15 = this.f36640a;
            this.f36640a = i15 + 1;
            g10 = g(bVar.b(s10, tVar, i14, i15), i12, i11);
        } else {
            g10 = null;
            if (s10 == 3) {
                y yVar = (y) b0Var.f35499b;
                int i16 = 0;
                while (true) {
                    i10 = yVar.f35801c;
                    if (i13 >= i10) {
                        break;
                    }
                    qb.d c10 = c(yVar.f35800b[i13], z10);
                    if (c10 != null) {
                        z11 |= c10.d();
                        i16++;
                        g10 = g10 == null ? c10 : this.f36642c.a(yVar.f35799a, g10, c10);
                    }
                    i13++;
                }
                if (g10 != null) {
                    if (yVar.f35799a == 101 && i16 < i10) {
                        g10 = this.f36642c.d(5, g10);
                    }
                    g10 = g(g10, i12, i11);
                    g10.g(z11);
                }
            }
        }
        return g10;
    }

    private qb.d d(qb.d dVar) {
        int i10 = dVar.i();
        if (i10 == 101 || i10 == 102) {
            d dVar2 = (d) dVar;
            return this.f36642c.a(i10, d(dVar2.j()), d(dVar2.k()));
        }
        if (i10 == 4 || i10 == 6 || i10 == 5) {
            return this.f36642c.d(i10, d(((g) dVar).j()));
        }
        if (i10 != 1 && i10 != 2) {
            return dVar;
        }
        e eVar = (e) dVar;
        b bVar = this.f36642c;
        int i11 = eVar.i();
        Object j10 = eVar.j();
        int k10 = eVar.k();
        int i12 = this.f36640a;
        this.f36640a = i12 + 1;
        return bVar.b(i11, j10, k10, i12);
    }

    private qb.d g(qb.d dVar, int i10, int i11) {
        if (i10 == 1 && i11 == 1) {
            return dVar;
        }
        if (i10 == 0 && i11 == 1) {
            return this.f36642c.d(5, dVar);
        }
        if (i10 == 0 && i11 == -1) {
            return this.f36642c.d(4, dVar);
        }
        if (i10 == 1 && i11 == -1) {
            return this.f36642c.d(6, dVar);
        }
        if (i11 == -1) {
            return this.f36642c.a(102, i(dVar, i10 - 1, true), this.f36642c.d(6, dVar));
        }
        qb.d i12 = i10 > 0 ? i(dVar, i10, false) : null;
        if (i11 <= i10) {
            return i12;
        }
        qb.d d10 = this.f36642c.d(5, dVar);
        return i12 == null ? i(d10, i11 - i10, false) : this.f36642c.a(102, i12, i(d10, i11 - i10, true));
    }

    private qb.d i(qb.d dVar, int i10, boolean z10) {
        if (i10 == 0) {
            return null;
        }
        if (i10 == 1) {
            return z10 ? d(dVar) : dVar;
        }
        int i11 = i10 / 2;
        return this.f36642c.a(102, i(dVar, i11, z10), i(dVar, i10 - i11, true));
    }

    private boolean k(b0 b0Var) {
        int i10 = b0Var.f35501d;
        int i11 = b0Var.f35500c;
        if (b0Var.f35498a != 3) {
            return true;
        }
        y yVar = (y) b0Var.f35499b;
        if (i11 == 1 && i10 == 1) {
            for (int i12 = 0; i12 < yVar.f35801c; i12++) {
                if (!k(yVar.f35800b[i12])) {
                    return false;
                }
            }
            return true;
        }
        int i13 = yVar.f35801c;
        if (i13 != 1) {
            return i13 == 0;
        }
        b0 b0Var2 = yVar.f35800b[0];
        short s10 = b0Var2.f35498a;
        return (s10 == 1 || s10 == 2) && b0Var2.f35500c == 1 && b0Var2.f35501d == 1;
    }

    h e(b0 b0Var) {
        if (b0Var.f35501d == 0) {
            return null;
        }
        y yVar = (y) b0Var.f35499b;
        c cVar = new c(b0Var.f35500c == 0, yVar.f35801c);
        for (int i10 = 0; i10 < yVar.f35801c; i10++) {
            b0 b0Var2 = yVar.f35800b[i10];
            cVar.i((wb.t) b0Var2.f35499b, b0Var2.f35500c == 0);
        }
        return cVar;
    }

    h f(b0 b0Var, boolean z10) {
        this.f36640a = 0;
        this.f36641b = 0;
        qb.d a10 = k(b0Var) ? a(b0Var) : c(b0Var, z10);
        if (a10 == null) {
            return null;
        }
        return new i(a10, this.f36640a);
    }

    public h h(p pVar, boolean z10) {
        short contentType = pVar.getContentType();
        if (contentType == 1 || contentType == 0) {
            return null;
        }
        b0 b0Var = (b0) pVar.r();
        if (b0Var == null) {
            return f36639d;
        }
        h e10 = (b0Var.f35498a == 3 && ((y) b0Var.f35499b).f35799a == 103) ? e(b0Var) : f(b0Var, z10);
        this.f36642c.h();
        return e10 == null ? f36639d : e10;
    }

    public void j(s sVar) {
    }
}
