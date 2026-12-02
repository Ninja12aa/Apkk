package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private n.f f2006a;

    /* renamed from: d, reason: collision with root package name */
    private n.f f2009d;

    /* renamed from: b, reason: collision with root package name */
    private boolean f2007b = true;

    /* renamed from: c, reason: collision with root package name */
    private boolean f2008c = true;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f2010e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f2011f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private BasicMeasure.Measurer f2012g = null;

    /* renamed from: h, reason: collision with root package name */
    private BasicMeasure.a f2013h = new BasicMeasure.a();

    /* renamed from: i, reason: collision with root package name */
    ArrayList f2014i = new ArrayList();

    public c(n.f fVar) {
        this.f2006a = fVar;
        this.f2009d = fVar;
    }

    private void a(d dVar, int i6, int i7, d dVar2, ArrayList arrayList, k kVar) {
        int i8;
        d dVar3;
        ArrayList arrayList2;
        n nVar = dVar.f2018d;
        if (nVar.f2070c == null) {
            n.f fVar = this.f2006a;
            if (nVar != fVar.f13779e && nVar != fVar.f13781f) {
                if (kVar == null) {
                    kVar = new k(nVar, i7);
                    arrayList.add(kVar);
                }
                k kVar2 = kVar;
                nVar.f2070c = kVar2;
                kVar2.a(nVar);
                for (Dependency dependency : nVar.f2075h.f2025k) {
                    if (dependency instanceof d) {
                        i8 = i6;
                        dVar3 = dVar2;
                        arrayList2 = arrayList;
                        a((d) dependency, i8, 0, dVar3, arrayList2, kVar2);
                    } else {
                        i8 = i6;
                        dVar3 = dVar2;
                        arrayList2 = arrayList;
                    }
                    i6 = i8;
                    dVar2 = dVar3;
                    arrayList = arrayList2;
                }
                int i9 = i6;
                d dVar4 = dVar2;
                ArrayList arrayList3 = arrayList;
                for (Dependency dependency2 : nVar.f2076i.f2025k) {
                    if (dependency2 instanceof d) {
                        a((d) dependency2, i9, 1, dVar4, arrayList3, kVar2);
                    }
                }
                if (i9 == 1 && (nVar instanceof l)) {
                    for (Dependency dependency3 : ((l) nVar).f2050k.f2025k) {
                        if (dependency3 instanceof d) {
                            a((d) dependency3, i9, 2, dVar4, arrayList3, kVar2);
                        }
                    }
                }
                for (d dVar5 : nVar.f2075h.f2026l) {
                    if (dVar5 == dVar4) {
                        kVar2.f2044b = true;
                    }
                    a(dVar5, i9, 0, dVar4, arrayList3, kVar2);
                }
                for (d dVar6 : nVar.f2076i.f2026l) {
                    if (dVar6 == dVar4) {
                        kVar2.f2044b = true;
                    }
                    a(dVar6, i9, 1, dVar4, arrayList3, kVar2);
                }
                if (i9 == 1 && (nVar instanceof l)) {
                    Iterator it = ((l) nVar).f2050k.f2026l.iterator();
                    while (it.hasNext()) {
                        a((d) it.next(), i9, 2, dVar4, arrayList3, kVar2);
                    }
                }
            }
        }
    }

    private boolean b(n.f fVar) {
        e.b bVar;
        int i6;
        e.b bVar2;
        float f6;
        float f7;
        e.b bVar3;
        e.b bVar4;
        e.b bVar5;
        ArrayList arrayList = fVar.L0;
        int size = arrayList.size();
        char c7 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            n.e eVar = (n.e) obj;
            e.b[] bVarArr = eVar.Z;
            e.b bVar6 = bVarArr[c7 == true ? 1 : 0];
            e.b bVar7 = bVarArr[1];
            if (eVar.V() == 8) {
                eVar.f13771a = true;
            } else {
                if (eVar.B < 1.0f && bVar6 == e.b.MATCH_CONSTRAINT) {
                    eVar.f13815w = 2;
                }
                if (eVar.E < 1.0f && bVar7 == e.b.MATCH_CONSTRAINT) {
                    eVar.f13817x = 2;
                }
                if (eVar.v() > 0.0f) {
                    e.b bVar8 = e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == e.b.WRAP_CONTENT || bVar7 == e.b.FIXED)) {
                        eVar.f13815w = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == e.b.WRAP_CONTENT || bVar6 == e.b.FIXED)) {
                        eVar.f13817x = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (eVar.f13815w == 0) {
                            eVar.f13815w = 3;
                        }
                        if (eVar.f13817x == 0) {
                            eVar.f13817x = 3;
                        }
                    }
                }
                e.b bVar9 = e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && eVar.f13815w == 1 && (eVar.O.f13756f == null || eVar.Q.f13756f == null)) {
                    bVar6 = e.b.WRAP_CONTENT;
                }
                if (bVar7 == bVar9 && eVar.f13817x == 1 && (eVar.P.f13756f == null || eVar.R.f13756f == null)) {
                    bVar7 = e.b.WRAP_CONTENT;
                }
                j jVar = eVar.f13779e;
                jVar.f2071d = bVar6;
                int i8 = eVar.f13815w;
                jVar.f2068a = i8;
                l lVar = eVar.f13781f;
                lVar.f2071d = bVar7;
                int i9 = eVar.f13817x;
                lVar.f2068a = i9;
                e.b bVar10 = e.b.MATCH_PARENT;
                char c8 = c7 == true ? 1 : 0;
                if ((bVar6 == bVar10 || bVar6 == e.b.FIXED || bVar6 == e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == e.b.FIXED || bVar7 == e.b.WRAP_CONTENT)) {
                    e.b bVar11 = bVar7;
                    e.b bVar12 = bVar6;
                    int W = eVar.W();
                    if (bVar12 == bVar10) {
                        W = (fVar.W() - eVar.O.f13757g) - eVar.Q.f13757g;
                        bVar12 = e.b.FIXED;
                    }
                    int i10 = W;
                    int x6 = eVar.x();
                    if (bVar11 == bVar10) {
                        x6 = (fVar.x() - eVar.P.f13757g) - eVar.R.f13757g;
                        bVar11 = e.b.FIXED;
                    }
                    l(eVar, bVar12, i10, bVar11, x6);
                    eVar.f13779e.f2072e.d(eVar.W());
                    eVar.f13781f.f2072e.d(eVar.x());
                    eVar.f13771a = true;
                } else {
                    if (bVar6 == bVar9) {
                        bVar2 = bVar9;
                        f7 = 0.5f;
                        e.b bVar13 = e.b.WRAP_CONTENT;
                        f6 = 1.0f;
                        if (bVar7 != bVar13 && bVar7 != e.b.FIXED) {
                            bVar = bVar7;
                            i6 = 3;
                        } else if (i8 == 3) {
                            if (bVar7 == bVar13) {
                                l(eVar, bVar13, 0, bVar13, 0);
                            }
                            int x7 = eVar.x();
                            int i11 = (int) ((x7 * eVar.f13778d0) + 0.5f);
                            e.b bVar14 = e.b.FIXED;
                            l(eVar, bVar14, i11, bVar14, x7);
                            eVar.f13779e.f2072e.d(eVar.W());
                            eVar.f13781f.f2072e.d(eVar.x());
                            eVar.f13771a = true;
                        } else if (i8 == 1) {
                            l(eVar, bVar13, 0, bVar7, 0);
                            eVar.f13779e.f2072e.f2036m = eVar.W();
                        } else {
                            bVar = bVar7;
                            i6 = 3;
                            if (i8 == 2) {
                                e.b bVar15 = fVar.Z[c8];
                                e.b bVar16 = e.b.FIXED;
                                if (bVar15 == bVar16 || bVar15 == bVar10) {
                                    l(eVar, bVar16, (int) ((eVar.B * fVar.W()) + 0.5f), bVar, eVar.x());
                                    eVar.f13779e.f2072e.d(eVar.W());
                                    eVar.f13781f.f2072e.d(eVar.x());
                                    eVar.f13771a = true;
                                }
                            } else {
                                n.d[] dVarArr = eVar.W;
                                if (dVarArr[c8].f13756f == null || dVarArr[1].f13756f == null) {
                                    l(eVar, bVar13, 0, bVar, 0);
                                    eVar.f13779e.f2072e.d(eVar.W());
                                    eVar.f13781f.f2072e.d(eVar.x());
                                    eVar.f13771a = true;
                                }
                            }
                        }
                    } else {
                        bVar = bVar7;
                        i6 = 3;
                        bVar2 = bVar9;
                        f6 = 1.0f;
                        f7 = 0.5f;
                    }
                    if (bVar != bVar2 || (bVar6 != (bVar4 = e.b.WRAP_CONTENT) && bVar6 != e.b.FIXED)) {
                        bVar3 = bVar6;
                    } else if (i9 == i6) {
                        if (bVar6 == bVar4) {
                            l(eVar, bVar4, 0, bVar4, 0);
                        }
                        int W2 = eVar.W();
                        float f8 = eVar.f13778d0;
                        if (eVar.w() == -1) {
                            f8 = f6 / f8;
                        }
                        e.b bVar17 = e.b.FIXED;
                        l(eVar, bVar17, W2, bVar17, (int) ((W2 * f8) + f7));
                        eVar.f13779e.f2072e.d(eVar.W());
                        eVar.f13781f.f2072e.d(eVar.x());
                        eVar.f13771a = true;
                    } else if (i9 == 1) {
                        l(eVar, bVar6, 0, bVar4, 0);
                        eVar.f13781f.f2072e.f2036m = eVar.x();
                    } else {
                        bVar3 = bVar6;
                        if (i9 == 2) {
                            e.b bVar18 = fVar.Z[1];
                            bVar5 = bVar;
                            e.b bVar19 = e.b.FIXED;
                            if (bVar18 == bVar19 || bVar18 == bVar10) {
                                l(eVar, bVar3, eVar.W(), bVar19, (int) ((eVar.E * fVar.x()) + f7));
                                eVar.f13779e.f2072e.d(eVar.W());
                                eVar.f13781f.f2072e.d(eVar.x());
                                eVar.f13771a = true;
                            }
                            bVar = bVar5;
                        } else {
                            bVar5 = bVar;
                            n.d[] dVarArr2 = eVar.W;
                            if (dVarArr2[2].f13756f == null || dVarArr2[i6].f13756f == null) {
                                l(eVar, bVar4, 0, bVar5, 0);
                                eVar.f13779e.f2072e.d(eVar.W());
                                eVar.f13781f.f2072e.d(eVar.x());
                                eVar.f13771a = true;
                            }
                            bVar = bVar5;
                        }
                    }
                    if (bVar3 == bVar2 && bVar == bVar2) {
                        if (i8 != 1 && i9 != 1) {
                            if (i9 == 2 && i8 == 2) {
                                e.b[] bVarArr2 = fVar.Z;
                                e.b bVar20 = bVarArr2[c8];
                                e.b bVar21 = e.b.FIXED;
                                if (bVar20 == bVar21 && bVarArr2[1] == bVar21) {
                                    l(eVar, bVar21, (int) ((eVar.B * fVar.W()) + f7), bVar21, (int) ((eVar.E * fVar.x()) + f7));
                                    eVar.f13779e.f2072e.d(eVar.W());
                                    eVar.f13781f.f2072e.d(eVar.x());
                                    eVar.f13771a = true;
                                }
                            }
                        } else {
                            e.b bVar22 = e.b.WRAP_CONTENT;
                            l(eVar, bVar22, 0, bVar22, 0);
                            eVar.f13779e.f2072e.f2036m = eVar.W();
                            eVar.f13781f.f2072e.f2036m = eVar.x();
                        }
                    }
                }
                c7 = c8;
            }
        }
        return c7 == true ? 1 : 0;
    }

    private int e(n.f fVar, int i6) {
        int size = this.f2014i.size();
        long j6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            j6 = Math.max(j6, ((k) this.f2014i.get(i7)).b(fVar, i6));
        }
        return (int) j6;
    }

    private void i(n nVar, int i6, ArrayList arrayList) {
        for (Dependency dependency : nVar.f2075h.f2025k) {
            if (dependency instanceof d) {
                a((d) dependency, i6, 0, nVar.f2076i, arrayList, null);
            } else if (dependency instanceof n) {
                a(((n) dependency).f2075h, i6, 0, nVar.f2076i, arrayList, null);
            }
        }
        for (Dependency dependency2 : nVar.f2076i.f2025k) {
            if (dependency2 instanceof d) {
                a((d) dependency2, i6, 1, nVar.f2075h, arrayList, null);
            } else if (dependency2 instanceof n) {
                a(((n) dependency2).f2076i, i6, 1, nVar.f2075h, arrayList, null);
            }
        }
        int i7 = i6;
        if (i7 == 1) {
            for (Dependency dependency3 : ((l) nVar).f2050k.f2025k) {
                if (dependency3 instanceof d) {
                    a((d) dependency3, i7, 2, null, arrayList, null);
                }
                i7 = i6;
            }
        }
    }

    private void l(n.e eVar, e.b bVar, int i6, e.b bVar2, int i7) {
        BasicMeasure.a aVar = this.f2013h;
        aVar.f1994a = bVar;
        aVar.f1995b = bVar2;
        aVar.f1996c = i6;
        aVar.f1997d = i7;
        this.f2012g.b(eVar, aVar);
        eVar.k1(this.f2013h.f1998e);
        eVar.L0(this.f2013h.f1999f);
        eVar.K0(this.f2013h.f2001h);
        eVar.A0(this.f2013h.f2000g);
    }

    public void c() {
        d(this.f2010e);
        this.f2014i.clear();
        k.f2042h = 0;
        i(this.f2006a.f13779e, 0, this.f2014i);
        i(this.f2006a.f13781f, 1, this.f2014i);
        this.f2007b = false;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        this.f2009d.f13779e.f();
        this.f2009d.f13781f.f();
        arrayList.add(this.f2009d.f13779e);
        arrayList.add(this.f2009d.f13781f);
        ArrayList arrayList2 = this.f2009d.L0;
        int size = arrayList2.size();
        HashSet hashSet = null;
        int i6 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList2.get(i7);
            i7++;
            n.e eVar = (n.e) obj;
            if (eVar instanceof n.h) {
                arrayList.add(new h(eVar));
            } else {
                if (eVar.i0()) {
                    if (eVar.f13775c == null) {
                        eVar.f13775c = new b(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f13775c);
                } else {
                    arrayList.add(eVar.f13779e);
                }
                if (eVar.k0()) {
                    if (eVar.f13777d == null) {
                        eVar.f13777d = new b(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f13777d);
                } else {
                    arrayList.add(eVar.f13781f);
                }
                if (eVar instanceof n.i) {
                    arrayList.add(new i(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        int size2 = arrayList.size();
        int i8 = 0;
        while (i8 < size2) {
            Object obj2 = arrayList.get(i8);
            i8++;
            ((n) obj2).f();
        }
        int size3 = arrayList.size();
        while (i6 < size3) {
            Object obj3 = arrayList.get(i6);
            i6++;
            n nVar = (n) obj3;
            if (nVar.f2069b != this.f2009d) {
                nVar.d();
            }
        }
    }

    public boolean f(boolean z6) {
        boolean z7;
        boolean z8 = false;
        if (this.f2007b || this.f2008c) {
            ArrayList arrayList = this.f2006a.L0;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                n.e eVar = (n.e) obj;
                eVar.n();
                eVar.f13771a = false;
                eVar.f13779e.r();
                eVar.f13781f.q();
            }
            this.f2006a.n();
            n.f fVar = this.f2006a;
            fVar.f13771a = false;
            fVar.f13779e.r();
            this.f2006a.f13781f.q();
            this.f2008c = false;
        }
        if (b(this.f2009d)) {
            return false;
        }
        this.f2006a.m1(0);
        this.f2006a.n1(0);
        e.b u6 = this.f2006a.u(0);
        e.b u7 = this.f2006a.u(1);
        if (this.f2007b) {
            c();
        }
        int X = this.f2006a.X();
        int Y = this.f2006a.Y();
        this.f2006a.f13779e.f2075h.d(X);
        this.f2006a.f13781f.f2075h.d(Y);
        m();
        e.b bVar = e.b.WRAP_CONTENT;
        if (u6 == bVar || u7 == bVar) {
            if (z6) {
                ArrayList arrayList2 = this.f2010e;
                int size2 = arrayList2.size();
                int i7 = 0;
                while (true) {
                    if (i7 >= size2) {
                        break;
                    }
                    Object obj2 = arrayList2.get(i7);
                    i7++;
                    if (!((n) obj2).m()) {
                        z6 = false;
                        break;
                    }
                }
            }
            if (z6 && u6 == e.b.WRAP_CONTENT) {
                this.f2006a.P0(e.b.FIXED);
                n.f fVar2 = this.f2006a;
                fVar2.k1(e(fVar2, 0));
                n.f fVar3 = this.f2006a;
                fVar3.f13779e.f2072e.d(fVar3.W());
            }
            if (z6 && u7 == e.b.WRAP_CONTENT) {
                this.f2006a.g1(e.b.FIXED);
                n.f fVar4 = this.f2006a;
                fVar4.L0(e(fVar4, 1));
                n.f fVar5 = this.f2006a;
                fVar5.f13781f.f2072e.d(fVar5.x());
            }
        }
        n.f fVar6 = this.f2006a;
        e.b bVar2 = fVar6.Z[0];
        e.b bVar3 = e.b.FIXED;
        if (bVar2 != bVar3 && bVar2 != e.b.MATCH_PARENT) {
            z7 = false;
        } else {
            int W = fVar6.W() + X;
            this.f2006a.f13779e.f2076i.d(W);
            this.f2006a.f13779e.f2072e.d(W - X);
            m();
            n.f fVar7 = this.f2006a;
            e.b bVar4 = fVar7.Z[1];
            if (bVar4 == bVar3 || bVar4 == e.b.MATCH_PARENT) {
                int x6 = fVar7.x() + Y;
                this.f2006a.f13781f.f2076i.d(x6);
                this.f2006a.f13781f.f2072e.d(x6 - Y);
            }
            m();
            z7 = true;
        }
        ArrayList arrayList3 = this.f2010e;
        int size3 = arrayList3.size();
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList3.get(i8);
            i8++;
            n nVar = (n) obj3;
            if (nVar.f2069b != this.f2006a || nVar.f2074g) {
                nVar.e();
            }
        }
        ArrayList arrayList4 = this.f2010e;
        int size4 = arrayList4.size();
        int i9 = 0;
        while (true) {
            if (i9 < size4) {
                Object obj4 = arrayList4.get(i9);
                i9++;
                n nVar2 = (n) obj4;
                if (z7 || nVar2.f2069b != this.f2006a) {
                    if (!nVar2.f2075h.f2024j) {
                        break;
                    }
                    if (!nVar2.f2076i.f2024j) {
                        if (!(nVar2 instanceof h)) {
                            break;
                        }
                    }
                    if (!nVar2.f2072e.f2024j && !(nVar2 instanceof b) && !(nVar2 instanceof h)) {
                        break;
                    }
                }
            } else {
                z8 = true;
                break;
            }
        }
        this.f2006a.P0(u6);
        this.f2006a.g1(u7);
        return z8;
    }

    public boolean g(boolean z6) {
        if (this.f2007b) {
            ArrayList arrayList = this.f2006a.L0;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                n.e eVar = (n.e) obj;
                eVar.n();
                eVar.f13771a = false;
                j jVar = eVar.f13779e;
                jVar.f2072e.f2024j = false;
                jVar.f2074g = false;
                jVar.r();
                l lVar = eVar.f13781f;
                lVar.f2072e.f2024j = false;
                lVar.f2074g = false;
                lVar.q();
            }
            this.f2006a.n();
            n.f fVar = this.f2006a;
            fVar.f13771a = false;
            j jVar2 = fVar.f13779e;
            jVar2.f2072e.f2024j = false;
            jVar2.f2074g = false;
            jVar2.r();
            l lVar2 = this.f2006a.f13781f;
            lVar2.f2072e.f2024j = false;
            lVar2.f2074g = false;
            lVar2.q();
            c();
        }
        if (b(this.f2009d)) {
            return false;
        }
        this.f2006a.m1(0);
        this.f2006a.n1(0);
        this.f2006a.f13779e.f2075h.d(0);
        this.f2006a.f13781f.f2075h.d(0);
        return true;
    }

    public boolean h(boolean z6, int i6) {
        boolean z7;
        e.b bVar;
        boolean z8 = false;
        e.b u6 = this.f2006a.u(0);
        e.b u7 = this.f2006a.u(1);
        int X = this.f2006a.X();
        int Y = this.f2006a.Y();
        if (z6 && (u6 == (bVar = e.b.WRAP_CONTENT) || u7 == bVar)) {
            ArrayList arrayList = this.f2010e;
            int size = arrayList.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    break;
                }
                Object obj = arrayList.get(i7);
                i7++;
                n nVar = (n) obj;
                if (nVar.f2073f == i6 && !nVar.m()) {
                    z6 = false;
                    break;
                }
            }
            if (i6 == 0) {
                if (z6 && u6 == e.b.WRAP_CONTENT) {
                    this.f2006a.P0(e.b.FIXED);
                    n.f fVar = this.f2006a;
                    fVar.k1(e(fVar, 0));
                    n.f fVar2 = this.f2006a;
                    fVar2.f13779e.f2072e.d(fVar2.W());
                }
            } else if (z6 && u7 == e.b.WRAP_CONTENT) {
                this.f2006a.g1(e.b.FIXED);
                n.f fVar3 = this.f2006a;
                fVar3.L0(e(fVar3, 1));
                n.f fVar4 = this.f2006a;
                fVar4.f13781f.f2072e.d(fVar4.x());
            }
        }
        if (i6 == 0) {
            n.f fVar5 = this.f2006a;
            e.b bVar2 = fVar5.Z[0];
            if (bVar2 == e.b.FIXED || bVar2 == e.b.MATCH_PARENT) {
                int W = fVar5.W() + X;
                this.f2006a.f13779e.f2076i.d(W);
                this.f2006a.f13779e.f2072e.d(W - X);
                z7 = true;
            }
            z7 = false;
        } else {
            n.f fVar6 = this.f2006a;
            e.b bVar3 = fVar6.Z[1];
            if (bVar3 == e.b.FIXED || bVar3 == e.b.MATCH_PARENT) {
                int x6 = fVar6.x() + Y;
                this.f2006a.f13781f.f2076i.d(x6);
                this.f2006a.f13781f.f2072e.d(x6 - Y);
                z7 = true;
            }
            z7 = false;
        }
        m();
        ArrayList arrayList2 = this.f2010e;
        int size2 = arrayList2.size();
        int i8 = 0;
        while (i8 < size2) {
            Object obj2 = arrayList2.get(i8);
            i8++;
            n nVar2 = (n) obj2;
            if (nVar2.f2073f == i6 && (nVar2.f2069b != this.f2006a || nVar2.f2074g)) {
                nVar2.e();
            }
        }
        ArrayList arrayList3 = this.f2010e;
        int size3 = arrayList3.size();
        int i9 = 0;
        while (true) {
            if (i9 < size3) {
                Object obj3 = arrayList3.get(i9);
                i9++;
                n nVar3 = (n) obj3;
                if (nVar3.f2073f == i6 && (z7 || nVar3.f2069b != this.f2006a)) {
                    if (!nVar3.f2075h.f2024j) {
                        break;
                    }
                    if (!nVar3.f2076i.f2024j) {
                        break;
                    }
                    if (!(nVar3 instanceof b) && !nVar3.f2072e.f2024j) {
                        break;
                    }
                }
            } else {
                z8 = true;
                break;
            }
        }
        this.f2006a.P0(u6);
        this.f2006a.g1(u7);
        return z8;
    }

    public void j() {
        this.f2007b = true;
    }

    public void k() {
        this.f2008c = true;
    }

    public void m() {
        boolean z6;
        boolean z7;
        e eVar;
        ArrayList arrayList = this.f2006a.L0;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            n.e eVar2 = (n.e) obj;
            if (!eVar2.f13771a) {
                e.b[] bVarArr = eVar2.Z;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                int i7 = eVar2.f13815w;
                int i8 = eVar2.f13817x;
                e.b bVar3 = e.b.WRAP_CONTENT;
                if (bVar != bVar3 && (bVar != e.b.MATCH_CONSTRAINT || i7 != 1)) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (bVar2 != bVar3 && (bVar2 != e.b.MATCH_CONSTRAINT || i8 != 1)) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                e eVar3 = eVar2.f13779e.f2072e;
                boolean z8 = eVar3.f2024j;
                e eVar4 = eVar2.f13781f.f2072e;
                boolean z9 = eVar4.f2024j;
                if (z8 && z9) {
                    e.b bVar4 = e.b.FIXED;
                    l(eVar2, bVar4, eVar3.f2021g, bVar4, eVar4.f2021g);
                    eVar2.f13771a = true;
                } else if (z8 && z7) {
                    l(eVar2, e.b.FIXED, eVar3.f2021g, bVar3, eVar4.f2021g);
                    if (bVar2 == e.b.MATCH_CONSTRAINT) {
                        eVar2.f13781f.f2072e.f2036m = eVar2.x();
                    } else {
                        eVar2.f13781f.f2072e.d(eVar2.x());
                        eVar2.f13771a = true;
                    }
                } else if (z9 && z6) {
                    l(eVar2, bVar3, eVar3.f2021g, e.b.FIXED, eVar4.f2021g);
                    if (bVar == e.b.MATCH_CONSTRAINT) {
                        eVar2.f13779e.f2072e.f2036m = eVar2.W();
                    } else {
                        eVar2.f13779e.f2072e.d(eVar2.W());
                        eVar2.f13771a = true;
                    }
                }
                if (eVar2.f13771a && (eVar = eVar2.f13781f.f2051l) != null) {
                    eVar.d(eVar2.p());
                }
            }
        }
    }

    public void n(BasicMeasure.Measurer measurer) {
        this.f2012g = measurer;
    }
}
