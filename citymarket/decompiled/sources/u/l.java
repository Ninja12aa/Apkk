package u;

import t.d;
import t.e;
import u.f;
import u.m;

/* loaded from: classes.dex */
public class l extends m {

    /* renamed from: k, reason: collision with root package name */
    public f f34335k;

    /* renamed from: l, reason: collision with root package name */
    g f34336l;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f34337a;

        static {
            int[] iArr = new int[m.b.values().length];
            f34337a = iArr;
            try {
                iArr[m.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34337a[m.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f34337a[m.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(t.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f34335k = fVar;
        this.f34336l = null;
        this.f34345h.f34307e = f.a.TOP;
        this.f34346i.f34307e = f.a.BOTTOM;
        fVar.f34307e = f.a.BASELINE;
        this.f34343f = 1;
    }

    @Override // u.m, u.d
    public void a(d dVar) {
        int i10;
        float r10;
        int i11 = a.f34337a[this.f34347j.ordinal()];
        if (i11 == 1) {
            p(dVar);
        } else if (i11 == 2) {
            o(dVar);
        } else if (i11 == 3) {
            t.e eVar = this.f34339b;
            n(dVar, eVar.C, eVar.E, 1);
            return;
        }
        g gVar = this.f34342e;
        if (gVar.f34305c && !gVar.f34312j && this.f34341d == e.b.MATCH_CONSTRAINT) {
            t.e eVar2 = this.f34339b;
            int i12 = eVar2.f34165m;
            if (i12 == 2) {
                t.e E = eVar2.E();
                if (E != null) {
                    if (E.f34151f.f34342e.f34312j) {
                        i10 = (int) ((r7.f34309g * this.f34339b.f34179t) + 0.5f);
                        this.f34342e.d(i10);
                    }
                }
            } else if (i12 == 3 && eVar2.f34149e.f34342e.f34312j) {
                int s10 = eVar2.s();
                if (s10 != -1) {
                    if (s10 == 0) {
                        r10 = r7.f34149e.f34342e.f34309g * this.f34339b.r();
                        i10 = (int) (r10 + 0.5f);
                        this.f34342e.d(i10);
                    } else if (s10 != 1) {
                        i10 = 0;
                        this.f34342e.d(i10);
                    }
                }
                r10 = r7.f34149e.f34342e.f34309g / this.f34339b.r();
                i10 = (int) (r10 + 0.5f);
                this.f34342e.d(i10);
            }
        }
        f fVar = this.f34345h;
        if (fVar.f34305c) {
            f fVar2 = this.f34346i;
            if (fVar2.f34305c) {
                if (fVar.f34312j && fVar2.f34312j && this.f34342e.f34312j) {
                    return;
                }
                if (!this.f34342e.f34312j && this.f34341d == e.b.MATCH_CONSTRAINT) {
                    t.e eVar3 = this.f34339b;
                    if (eVar3.f34163l == 0 && !eVar3.V()) {
                        f fVar3 = (f) this.f34345h.f34314l.get(0);
                        f fVar4 = (f) this.f34346i.f34314l.get(0);
                        int i13 = fVar3.f34309g;
                        f fVar5 = this.f34345h;
                        int i14 = i13 + fVar5.f34308f;
                        int i15 = fVar4.f34309g + this.f34346i.f34308f;
                        fVar5.d(i14);
                        this.f34346i.d(i15);
                        this.f34342e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.f34342e.f34312j && this.f34341d == e.b.MATCH_CONSTRAINT && this.f34338a == 1 && this.f34345h.f34314l.size() > 0 && this.f34346i.f34314l.size() > 0) {
                    f fVar6 = (f) this.f34345h.f34314l.get(0);
                    int i16 = (((f) this.f34346i.f34314l.get(0)).f34309g + this.f34346i.f34308f) - (fVar6.f34309g + this.f34345h.f34308f);
                    g gVar2 = this.f34342e;
                    int i17 = gVar2.f34324m;
                    if (i16 < i17) {
                        gVar2.d(i16);
                    } else {
                        gVar2.d(i17);
                    }
                }
                if (this.f34342e.f34312j && this.f34345h.f34314l.size() > 0 && this.f34346i.f34314l.size() > 0) {
                    f fVar7 = (f) this.f34345h.f34314l.get(0);
                    f fVar8 = (f) this.f34346i.f34314l.get(0);
                    int i18 = fVar7.f34309g + this.f34345h.f34308f;
                    int i19 = fVar8.f34309g + this.f34346i.f34308f;
                    float I = this.f34339b.I();
                    if (fVar7 == fVar8) {
                        i18 = fVar7.f34309g;
                        i19 = fVar8.f34309g;
                        I = 0.5f;
                    }
                    this.f34345h.d((int) (i18 + 0.5f + (((i19 - i18) - this.f34342e.f34309g) * I)));
                    this.f34346i.d(this.f34345h.f34309g + this.f34342e.f34309g);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x02d9, code lost:
    
        if (r10.f34339b.Q() != false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02db, code lost:
    
        r0 = r10.f34335k;
        r1 = r10.f34345h;
        r2 = r10.f34336l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x032e, code lost:
    
        if (r0.f34341d == r1) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x03d5, code lost:
    
        r0.f34342e.f34313k.add(r10.f34342e);
        r10.f34342e.f34314l.add(r10.f34339b.f34149e.f34342e);
        r10.f34342e.f34303a = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x035e, code lost:
    
        if (r10.f34339b.Q() != false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03d3, code lost:
    
        if (r0.f34341d == r1) goto L151;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    @Override // u.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void d() {
        t.e E;
        j jVar;
        f fVar;
        f fVar2;
        g gVar;
        m mVar;
        f fVar3;
        f fVar4;
        int i10;
        t.e E2;
        t.e eVar = this.f34339b;
        if (eVar.f34141a) {
            this.f34342e.d(eVar.t());
        }
        if (!this.f34342e.f34312j) {
            this.f34341d = this.f34339b.K();
            if (this.f34339b.Q()) {
                this.f34336l = new u.a(this);
            }
            e.b bVar = this.f34341d;
            if (bVar != e.b.MATCH_CONSTRAINT) {
                if (bVar == e.b.MATCH_PARENT && (E2 = this.f34339b.E()) != null && E2.K() == e.b.FIXED) {
                    int t10 = (E2.t() - this.f34339b.C.b()) - this.f34339b.E.b();
                    b(this.f34345h, E2.f34151f.f34345h, this.f34339b.C.b());
                    b(this.f34346i, E2.f34151f.f34346i, -this.f34339b.E.b());
                    this.f34342e.d(t10);
                    return;
                }
                if (this.f34341d == e.b.FIXED) {
                    this.f34342e.d(this.f34339b.t());
                }
            }
        } else if (this.f34341d == e.b.MATCH_PARENT && (E = this.f34339b.E()) != null && E.K() == e.b.FIXED) {
            b(this.f34345h, E.f34151f.f34345h, this.f34339b.C.b());
            b(this.f34346i, E.f34151f.f34346i, -this.f34339b.E.b());
            return;
        }
        g gVar2 = this.f34342e;
        boolean z10 = gVar2.f34312j;
        if (z10) {
            t.e eVar2 = this.f34339b;
            if (eVar2.f34141a) {
                t.d[] dVarArr = eVar2.J;
                t.d dVar = dVarArr[2];
                t.d dVar2 = dVar.f34125d;
                if (dVar2 != null && dVarArr[3].f34125d != null) {
                    if (eVar2.V()) {
                        this.f34345h.f34308f = this.f34339b.J[2].b();
                        this.f34346i.f34308f = -this.f34339b.J[3].b();
                    } else {
                        f h10 = h(this.f34339b.J[2]);
                        if (h10 != null) {
                            b(this.f34345h, h10, this.f34339b.J[2].b());
                        }
                        f h11 = h(this.f34339b.J[3]);
                        if (h11 != null) {
                            b(this.f34346i, h11, -this.f34339b.J[3].b());
                        }
                        this.f34345h.f34304b = true;
                        this.f34346i.f34304b = true;
                    }
                    if (!this.f34339b.Q()) {
                        return;
                    }
                } else if (dVar2 != null) {
                    f h12 = h(dVar);
                    if (h12 == null) {
                        return;
                    }
                    b(this.f34345h, h12, this.f34339b.J[2].b());
                    b(this.f34346i, this.f34345h, this.f34342e.f34309g);
                    if (!this.f34339b.Q()) {
                        return;
                    }
                } else {
                    t.d dVar3 = dVarArr[3];
                    if (dVar3.f34125d != null) {
                        f h13 = h(dVar3);
                        if (h13 != null) {
                            b(this.f34346i, h13, -this.f34339b.J[3].b());
                            b(this.f34345h, this.f34346i, -this.f34342e.f34309g);
                        }
                        if (!this.f34339b.Q()) {
                            return;
                        }
                    } else {
                        t.d dVar4 = dVarArr[4];
                        if (dVar4.f34125d != null) {
                            f h14 = h(dVar4);
                            if (h14 != null) {
                                b(this.f34335k, h14, 0);
                                b(this.f34345h, this.f34335k, -this.f34339b.l());
                                fVar3 = this.f34346i;
                                fVar4 = this.f34345h;
                                i10 = this.f34342e.f34309g;
                                b(fVar3, fVar4, i10);
                                return;
                            }
                            return;
                        }
                        if ((eVar2 instanceof t.h) || eVar2.E() == null || this.f34339b.k(d.b.CENTER).f34125d != null) {
                            return;
                        }
                        b(this.f34345h, this.f34339b.E().f34151f.f34345h, this.f34339b.P());
                        b(this.f34346i, this.f34345h, this.f34342e.f34309g);
                        if (!this.f34339b.Q()) {
                            return;
                        }
                    }
                }
                fVar3 = this.f34335k;
                fVar4 = this.f34345h;
                i10 = this.f34339b.l();
                b(fVar3, fVar4, i10);
                return;
            }
        }
        if (z10 || this.f34341d != e.b.MATCH_CONSTRAINT) {
            gVar2.b(this);
        } else {
            t.e eVar3 = this.f34339b;
            int i11 = eVar3.f34165m;
            if (i11 == 2) {
                t.e E3 = eVar3.E();
                if (E3 != null) {
                    mVar = E3.f34151f;
                    g gVar3 = mVar.f34342e;
                    this.f34342e.f34314l.add(gVar3);
                    gVar3.f34313k.add(this.f34342e);
                    g gVar4 = this.f34342e;
                    gVar4.f34304b = true;
                    gVar4.f34313k.add(this.f34345h);
                    this.f34342e.f34313k.add(this.f34346i);
                }
            } else if (i11 == 3 && !eVar3.V()) {
                t.e eVar4 = this.f34339b;
                if (eVar4.f34163l != 3) {
                    mVar = eVar4.f34149e;
                    g gVar32 = mVar.f34342e;
                    this.f34342e.f34314l.add(gVar32);
                    gVar32.f34313k.add(this.f34342e);
                    g gVar42 = this.f34342e;
                    gVar42.f34304b = true;
                    gVar42.f34313k.add(this.f34345h);
                    this.f34342e.f34313k.add(this.f34346i);
                }
            }
        }
        t.e eVar5 = this.f34339b;
        t.d[] dVarArr2 = eVar5.J;
        t.d dVar5 = dVarArr2[2];
        t.d dVar6 = dVar5.f34125d;
        if (dVar6 == null || dVarArr2[3].f34125d == null) {
            if (dVar6 != null) {
                f h15 = h(dVar5);
                if (h15 != null) {
                    b(this.f34345h, h15, this.f34339b.J[2].b());
                    c(this.f34346i, this.f34345h, 1, this.f34342e);
                    if (this.f34339b.Q()) {
                        c(this.f34335k, this.f34345h, 1, this.f34336l);
                    }
                    e.b bVar2 = this.f34341d;
                    e.b bVar3 = e.b.MATCH_CONSTRAINT;
                    if (bVar2 == bVar3 && this.f34339b.r() > 0.0f) {
                        jVar = this.f34339b.f34149e;
                    }
                }
            } else {
                t.d dVar7 = dVarArr2[3];
                if (dVar7.f34125d != null) {
                    f h16 = h(dVar7);
                    if (h16 != null) {
                        b(this.f34346i, h16, -this.f34339b.J[3].b());
                        c(this.f34345h, this.f34346i, -1, this.f34342e);
                    }
                } else {
                    t.d dVar8 = dVarArr2[4];
                    if (dVar8.f34125d != null) {
                        f h17 = h(dVar8);
                        if (h17 != null) {
                            b(this.f34335k, h17, 0);
                            c(this.f34345h, this.f34335k, -1, this.f34336l);
                            fVar = this.f34346i;
                            fVar2 = this.f34345h;
                            gVar = this.f34342e;
                        }
                    } else if (!(eVar5 instanceof t.h) && eVar5.E() != null) {
                        b(this.f34345h, this.f34339b.E().f34151f.f34345h, this.f34339b.P());
                        c(this.f34346i, this.f34345h, 1, this.f34342e);
                        if (this.f34339b.Q()) {
                            c(this.f34335k, this.f34345h, 1, this.f34336l);
                        }
                        e.b bVar4 = this.f34341d;
                        e.b bVar5 = e.b.MATCH_CONSTRAINT;
                        if (bVar4 == bVar5 && this.f34339b.r() > 0.0f) {
                            jVar = this.f34339b.f34149e;
                        }
                    }
                }
            }
            if (this.f34342e.f34314l.size() != 0) {
                this.f34342e.f34305c = true;
                return;
            }
            return;
        }
        if (eVar5.V()) {
            this.f34345h.f34308f = this.f34339b.J[2].b();
            this.f34346i.f34308f = -this.f34339b.J[3].b();
        } else {
            f h18 = h(this.f34339b.J[2]);
            f h19 = h(this.f34339b.J[3]);
            h18.b(this);
            h19.b(this);
            this.f34347j = m.b.CENTER;
        }
        c(fVar, fVar2, 1, gVar);
        if (this.f34342e.f34314l.size() != 0) {
        }
    }

    @Override // u.m
    public void e() {
        f fVar = this.f34345h;
        if (fVar.f34312j) {
            this.f34339b.C0(fVar.f34309g);
        }
    }

    @Override // u.m
    void f() {
        this.f34340c = null;
        this.f34345h.c();
        this.f34346i.c();
        this.f34335k.c();
        this.f34342e.c();
        this.f34344g = false;
    }

    @Override // u.m
    boolean m() {
        return this.f34341d != e.b.MATCH_CONSTRAINT || this.f34339b.f34165m == 0;
    }

    void q() {
        this.f34344g = false;
        this.f34345h.c();
        this.f34345h.f34312j = false;
        this.f34346i.c();
        this.f34346i.f34312j = false;
        this.f34335k.c();
        this.f34335k.f34312j = false;
        this.f34342e.f34312j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f34339b.p();
    }
}
