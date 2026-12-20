package u;

import java.util.List;
import t.d;
import t.e;
import u.f;
import u.m;

/* loaded from: classes.dex */
public class j extends m {

    /* renamed from: k, reason: collision with root package name */
    private static int[] f34325k = new int[2];

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34326a;

        static {
            int[] iArr = new int[m.b.values().length];
            f34326a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34326a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34326a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(t.e eVar) {
        super(eVar);
        this.f34345h.f34307e = f.a.LEFT;
        this.f34346i.f34307e = f.a.RIGHT;
        this.f34343f = 0;
    }

    private void q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x029d, code lost:
    
        if (r14 != 1) goto L134;
     */
    @Override // u.m, u.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(d dVar) {
        int i10;
        int g10;
        int g11;
        float f10;
        g gVar;
        int g12;
        int g13;
        float f11;
        float r10;
        int i11 = a.f34326a[this.f34347j.ordinal()];
        if (i11 == 1) {
            p(dVar);
        } else if (i11 == 2) {
            o(dVar);
        } else if (i11 == 3) {
            t.e eVar = this.f34339b;
            n(dVar, eVar.B, eVar.D, 0);
            return;
        }
        if (!this.f34342e.f34312j && this.f34341d == e.b.MATCH_CONSTRAINT) {
            t.e eVar2 = this.f34339b;
            int i12 = eVar2.f34163l;
            if (i12 == 2) {
                t.e E = eVar2.E();
                if (E != null) {
                    if (E.f34149e.f34342e.f34312j) {
                        i10 = (int) ((r0.f34309g * this.f34339b.f34173q) + 0.5f);
                        this.f34342e.d(i10);
                    }
                }
            } else if (i12 == 3) {
                int i13 = eVar2.f34165m;
                if (i13 == 0 || i13 == 3) {
                    l lVar = eVar2.f34151f;
                    f fVar = lVar.f34345h;
                    f fVar2 = lVar.f34346i;
                    boolean z10 = eVar2.B.f34125d != null;
                    boolean z11 = eVar2.C.f34125d != null;
                    boolean z12 = eVar2.D.f34125d != null;
                    boolean z13 = eVar2.E.f34125d != null;
                    int s10 = eVar2.s();
                    if (z10 && z11 && z12 && z13) {
                        float r11 = this.f34339b.r();
                        if (fVar.f34312j && fVar2.f34312j) {
                            f fVar3 = this.f34345h;
                            if (fVar3.f34305c && this.f34346i.f34305c) {
                                q(f34325k, ((f) fVar3.f34314l.get(0)).f34309g + this.f34345h.f34308f, ((f) this.f34346i.f34314l.get(0)).f34309g - this.f34346i.f34308f, fVar.f34309g + fVar.f34308f, fVar2.f34309g - fVar2.f34308f, r11, s10);
                                this.f34342e.d(f34325k[0]);
                                this.f34339b.f34151f.f34342e.d(f34325k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f34345h;
                        if (fVar4.f34312j) {
                            f fVar5 = this.f34346i;
                            if (fVar5.f34312j) {
                                if (!fVar.f34305c || !fVar2.f34305c) {
                                    return;
                                }
                                q(f34325k, fVar4.f34309g + fVar4.f34308f, fVar5.f34309g - fVar5.f34308f, ((f) fVar.f34314l.get(0)).f34309g + fVar.f34308f, ((f) fVar2.f34314l.get(0)).f34309g - fVar2.f34308f, r11, s10);
                                this.f34342e.d(f34325k[0]);
                                this.f34339b.f34151f.f34342e.d(f34325k[1]);
                            }
                        }
                        f fVar6 = this.f34345h;
                        if (!fVar6.f34305c || !this.f34346i.f34305c || !fVar.f34305c || !fVar2.f34305c) {
                            return;
                        }
                        q(f34325k, ((f) fVar6.f34314l.get(0)).f34309g + this.f34345h.f34308f, ((f) this.f34346i.f34314l.get(0)).f34309g - this.f34346i.f34308f, ((f) fVar.f34314l.get(0)).f34309g + fVar.f34308f, ((f) fVar2.f34314l.get(0)).f34309g - fVar2.f34308f, r11, s10);
                        this.f34342e.d(f34325k[0]);
                        gVar = this.f34339b.f34151f.f34342e;
                        g10 = f34325k[1];
                    } else if (z10 && z12) {
                        if (!this.f34345h.f34305c || !this.f34346i.f34305c) {
                            return;
                        }
                        float r12 = this.f34339b.r();
                        int i14 = ((f) this.f34345h.f34314l.get(0)).f34309g + this.f34345h.f34308f;
                        int i15 = ((f) this.f34346i.f34314l.get(0)).f34309g - this.f34346i.f34308f;
                        if (s10 == -1 || s10 == 0) {
                            g12 = g(i15 - i14, 0);
                            int i16 = (int) ((g12 * r12) + 0.5f);
                            g13 = g(i16, 1);
                            if (i16 != g13) {
                                f11 = g13 / r12;
                                g12 = (int) (f11 + 0.5f);
                            }
                            this.f34342e.d(g12);
                            this.f34339b.f34151f.f34342e.d(g13);
                        } else if (s10 == 1) {
                            g12 = g(i15 - i14, 0);
                            int i17 = (int) ((g12 / r12) + 0.5f);
                            g13 = g(i17, 1);
                            if (i17 != g13) {
                                f11 = g13 * r12;
                                g12 = (int) (f11 + 0.5f);
                            }
                            this.f34342e.d(g12);
                            this.f34339b.f34151f.f34342e.d(g13);
                        }
                    } else if (z11 && z13) {
                        if (!fVar.f34305c || !fVar2.f34305c) {
                            return;
                        }
                        float r13 = this.f34339b.r();
                        int i18 = ((f) fVar.f34314l.get(0)).f34309g + fVar.f34308f;
                        int i19 = ((f) fVar2.f34314l.get(0)).f34309g - fVar2.f34308f;
                        if (s10 != -1) {
                            if (s10 == 0) {
                                g10 = g(i19 - i18, 1);
                                int i20 = (int) ((g10 * r13) + 0.5f);
                                g11 = g(i20, 0);
                                if (i20 != g11) {
                                    f10 = g11 / r13;
                                    g10 = (int) (f10 + 0.5f);
                                }
                                this.f34342e.d(g11);
                                gVar = this.f34339b.f34151f.f34342e;
                            }
                        }
                        g10 = g(i19 - i18, 1);
                        int i21 = (int) ((g10 / r13) + 0.5f);
                        g11 = g(i21, 0);
                        if (i21 != g11) {
                            f10 = g11 * r13;
                            g10 = (int) (f10 + 0.5f);
                        }
                        this.f34342e.d(g11);
                        gVar = this.f34339b.f34151f.f34342e;
                    }
                    gVar.d(g10);
                } else {
                    int s11 = eVar2.s();
                    if (s11 != -1) {
                        if (s11 == 0) {
                            r10 = r0.f34151f.f34342e.f34309g / this.f34339b.r();
                            i10 = (int) (r10 + 0.5f);
                            this.f34342e.d(i10);
                        } else if (s11 != 1) {
                            i10 = 0;
                            this.f34342e.d(i10);
                        }
                    }
                    r10 = r0.f34151f.f34342e.f34309g * this.f34339b.r();
                    i10 = (int) (r10 + 0.5f);
                    this.f34342e.d(i10);
                }
            }
        }
        f fVar7 = this.f34345h;
        if (fVar7.f34305c) {
            f fVar8 = this.f34346i;
            if (fVar8.f34305c) {
                if (fVar7.f34312j && fVar8.f34312j && this.f34342e.f34312j) {
                    return;
                }
                if (!this.f34342e.f34312j && this.f34341d == e.b.MATCH_CONSTRAINT) {
                    t.e eVar3 = this.f34339b;
                    if (eVar3.f34163l == 0 && !eVar3.T()) {
                        f fVar9 = (f) this.f34345h.f34314l.get(0);
                        f fVar10 = (f) this.f34346i.f34314l.get(0);
                        int i22 = fVar9.f34309g;
                        f fVar11 = this.f34345h;
                        int i23 = i22 + fVar11.f34308f;
                        int i24 = fVar10.f34309g + this.f34346i.f34308f;
                        fVar11.d(i23);
                        this.f34346i.d(i24);
                        this.f34342e.d(i24 - i23);
                        return;
                    }
                }
                if (!this.f34342e.f34312j && this.f34341d == e.b.MATCH_CONSTRAINT && this.f34338a == 1 && this.f34345h.f34314l.size() > 0 && this.f34346i.f34314l.size() > 0) {
                    int min = Math.min((((f) this.f34346i.f34314l.get(0)).f34309g + this.f34346i.f34308f) - (((f) this.f34345h.f34314l.get(0)).f34309g + this.f34345h.f34308f), this.f34342e.f34324m);
                    t.e eVar4 = this.f34339b;
                    int i25 = eVar4.f34171p;
                    int max = Math.max(eVar4.f34169o, min);
                    if (i25 > 0) {
                        max = Math.min(i25, max);
                    }
                    this.f34342e.d(max);
                }
                if (this.f34342e.f34312j) {
                    f fVar12 = (f) this.f34345h.f34314l.get(0);
                    f fVar13 = (f) this.f34346i.f34314l.get(0);
                    int i26 = fVar12.f34309g + this.f34345h.f34308f;
                    int i27 = fVar13.f34309g + this.f34346i.f34308f;
                    float u10 = this.f34339b.u();
                    if (fVar12 == fVar13) {
                        i26 = fVar12.f34309g;
                        i27 = fVar13.f34309g;
                        u10 = 0.5f;
                    }
                    this.f34345h.d((int) (i26 + 0.5f + (((i27 - i26) - this.f34342e.f34309g) * u10)));
                    this.f34346i.d(this.f34345h.f34309g + this.f34342e.f34309g);
                }
            }
        }
    }

    @Override // u.m
    void d() {
        t.e E;
        f fVar;
        f fVar2;
        int O;
        f fVar3;
        t.d dVar;
        List list;
        d dVar2;
        f fVar4;
        f fVar5;
        f fVar6;
        int O2;
        f fVar7;
        f fVar8;
        int i10;
        t.e E2;
        t.e eVar = this.f34339b;
        if (eVar.f34141a) {
            this.f34342e.d(eVar.N());
        }
        if (this.f34342e.f34312j) {
            e.b bVar = this.f34341d;
            e.b bVar2 = e.b.MATCH_PARENT;
            if (bVar == bVar2 && (((E = this.f34339b.E()) != null && E.w() == e.b.FIXED) || E.w() == bVar2)) {
                b(this.f34345h, E.f34149e.f34345h, this.f34339b.B.b());
                b(this.f34346i, E.f34149e.f34346i, -this.f34339b.D.b());
                return;
            }
        } else {
            e.b w10 = this.f34339b.w();
            this.f34341d = w10;
            if (w10 != e.b.MATCH_CONSTRAINT) {
                e.b bVar3 = e.b.MATCH_PARENT;
                if (w10 == bVar3 && (((E2 = this.f34339b.E()) != null && E2.w() == e.b.FIXED) || E2.w() == bVar3)) {
                    int N = (E2.N() - this.f34339b.B.b()) - this.f34339b.D.b();
                    b(this.f34345h, E2.f34149e.f34345h, this.f34339b.B.b());
                    b(this.f34346i, E2.f34149e.f34346i, -this.f34339b.D.b());
                    this.f34342e.d(N);
                    return;
                }
                if (this.f34341d == e.b.FIXED) {
                    this.f34342e.d(this.f34339b.N());
                }
            }
        }
        g gVar = this.f34342e;
        if (gVar.f34312j) {
            t.e eVar2 = this.f34339b;
            if (eVar2.f34141a) {
                t.d[] dVarArr = eVar2.J;
                t.d dVar3 = dVarArr[0];
                t.d dVar4 = dVar3.f34125d;
                if (dVar4 != null && dVarArr[1].f34125d != null) {
                    if (eVar2.T()) {
                        this.f34345h.f34308f = this.f34339b.J[0].b();
                        fVar3 = this.f34346i;
                        dVar = this.f34339b.J[1];
                        fVar3.f34308f = -dVar.b();
                        return;
                    }
                    f h10 = h(this.f34339b.J[0]);
                    if (h10 != null) {
                        b(this.f34345h, h10, this.f34339b.J[0].b());
                    }
                    f h11 = h(this.f34339b.J[1]);
                    if (h11 != null) {
                        b(this.f34346i, h11, -this.f34339b.J[1].b());
                    }
                    this.f34345h.f34304b = true;
                    this.f34346i.f34304b = true;
                    return;
                }
                if (dVar4 != null) {
                    fVar5 = h(dVar3);
                    if (fVar5 == null) {
                        return;
                    }
                    fVar6 = this.f34345h;
                    O2 = this.f34339b.J[0].b();
                } else {
                    t.d dVar5 = dVarArr[1];
                    if (dVar5.f34125d != null) {
                        f h12 = h(dVar5);
                        if (h12 != null) {
                            b(this.f34346i, h12, -this.f34339b.J[1].b());
                            fVar7 = this.f34345h;
                            fVar8 = this.f34346i;
                            i10 = -this.f34342e.f34309g;
                            b(fVar7, fVar8, i10);
                            return;
                        }
                        return;
                    }
                    if ((eVar2 instanceof t.h) || eVar2.E() == null || this.f34339b.k(d.b.CENTER).f34125d != null) {
                        return;
                    }
                    fVar5 = this.f34339b.E().f34149e.f34345h;
                    fVar6 = this.f34345h;
                    O2 = this.f34339b.O();
                }
                b(fVar6, fVar5, O2);
                fVar7 = this.f34346i;
                fVar8 = this.f34345h;
                i10 = this.f34342e.f34309g;
                b(fVar7, fVar8, i10);
                return;
            }
        }
        if (this.f34341d == e.b.MATCH_CONSTRAINT) {
            t.e eVar3 = this.f34339b;
            int i11 = eVar3.f34163l;
            if (i11 == 2) {
                t.e E3 = eVar3.E();
                if (E3 != null) {
                    g gVar2 = E3.f34151f.f34342e;
                    this.f34342e.f34314l.add(gVar2);
                    gVar2.f34313k.add(this.f34342e);
                    g gVar3 = this.f34342e;
                    gVar3.f34304b = true;
                    gVar3.f34313k.add(this.f34345h);
                    list = this.f34342e.f34313k;
                    dVar2 = this.f34346i;
                    list.add(dVar2);
                }
            } else if (i11 == 3) {
                if (eVar3.f34165m == 3) {
                    this.f34345h.f34303a = this;
                    this.f34346i.f34303a = this;
                    l lVar = eVar3.f34151f;
                    lVar.f34345h.f34303a = this;
                    lVar.f34346i.f34303a = this;
                    gVar.f34303a = this;
                    if (eVar3.V()) {
                        this.f34342e.f34314l.add(this.f34339b.f34151f.f34342e);
                        this.f34339b.f34151f.f34342e.f34313k.add(this.f34342e);
                        l lVar2 = this.f34339b.f34151f;
                        lVar2.f34342e.f34303a = this;
                        this.f34342e.f34314l.add(lVar2.f34345h);
                        this.f34342e.f34314l.add(this.f34339b.f34151f.f34346i);
                        this.f34339b.f34151f.f34345h.f34313k.add(this.f34342e);
                        list = this.f34339b.f34151f.f34346i.f34313k;
                        dVar2 = this.f34342e;
                        list.add(dVar2);
                    } else if (this.f34339b.T()) {
                        this.f34339b.f34151f.f34342e.f34314l.add(this.f34342e);
                        list = this.f34342e.f34313k;
                        dVar2 = this.f34339b.f34151f.f34342e;
                        list.add(dVar2);
                    } else {
                        fVar4 = this.f34339b.f34151f.f34342e;
                    }
                } else {
                    g gVar4 = eVar3.f34151f.f34342e;
                    gVar.f34314l.add(gVar4);
                    gVar4.f34313k.add(this.f34342e);
                    this.f34339b.f34151f.f34345h.f34313k.add(this.f34342e);
                    this.f34339b.f34151f.f34346i.f34313k.add(this.f34342e);
                    g gVar5 = this.f34342e;
                    gVar5.f34304b = true;
                    gVar5.f34313k.add(this.f34345h);
                    this.f34342e.f34313k.add(this.f34346i);
                    this.f34345h.f34314l.add(this.f34342e);
                    fVar4 = this.f34346i;
                }
                list = fVar4.f34314l;
                dVar2 = this.f34342e;
                list.add(dVar2);
            }
            fVar3.f34308f = -dVar.b();
            return;
        }
        t.e eVar4 = this.f34339b;
        t.d[] dVarArr2 = eVar4.J;
        t.d dVar6 = dVarArr2[0];
        t.d dVar7 = dVar6.f34125d;
        if (dVar7 != null && dVarArr2[1].f34125d != null) {
            if (eVar4.T()) {
                this.f34345h.f34308f = this.f34339b.J[0].b();
                fVar3 = this.f34346i;
                dVar = this.f34339b.J[1];
                fVar3.f34308f = -dVar.b();
                return;
            }
            f h13 = h(this.f34339b.J[0]);
            f h14 = h(this.f34339b.J[1]);
            h13.b(this);
            h14.b(this);
            this.f34347j = m.b.CENTER;
            return;
        }
        if (dVar7 != null) {
            fVar = h(dVar6);
            if (fVar == null) {
                return;
            }
            fVar2 = this.f34345h;
            O = this.f34339b.J[0].b();
        } else {
            t.d dVar8 = dVarArr2[1];
            if (dVar8.f34125d != null) {
                f h15 = h(dVar8);
                if (h15 != null) {
                    b(this.f34346i, h15, -this.f34339b.J[1].b());
                    c(this.f34345h, this.f34346i, -1, this.f34342e);
                    return;
                }
                return;
            }
            if ((eVar4 instanceof t.h) || eVar4.E() == null) {
                return;
            }
            fVar = this.f34339b.E().f34149e.f34345h;
            fVar2 = this.f34345h;
            O = this.f34339b.O();
        }
        b(fVar2, fVar, O);
        c(this.f34346i, this.f34345h, 1, this.f34342e);
    }

    @Override // u.m
    public void e() {
        f fVar = this.f34345h;
        if (fVar.f34312j) {
            this.f34339b.B0(fVar.f34309g);
        }
    }

    @Override // u.m
    void f() {
        this.f34340c = null;
        this.f34345h.c();
        this.f34346i.c();
        this.f34342e.c();
        this.f34344g = false;
    }

    @Override // u.m
    boolean m() {
        return this.f34341d != e.b.MATCH_CONSTRAINT || this.f34339b.f34163l == 0;
    }

    void r() {
        this.f34344g = false;
        this.f34345h.c();
        this.f34345h.f34312j = false;
        this.f34346i.c();
        this.f34346i.f34312j = false;
        this.f34342e.f34312j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f34339b.p();
    }
}
