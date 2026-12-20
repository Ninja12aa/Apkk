package u;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import t.e;
import u.b;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private t.f f34294a;

    /* renamed from: d, reason: collision with root package name */
    private t.f f34297d;

    /* renamed from: b, reason: collision with root package name */
    private boolean f34295b = true;

    /* renamed from: c, reason: collision with root package name */
    private boolean f34296c = true;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f34298e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f34299f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private b.InterfaceC0291b f34300g = null;

    /* renamed from: h, reason: collision with root package name */
    private b.a f34301h = new b.a();

    /* renamed from: i, reason: collision with root package name */
    ArrayList f34302i = new ArrayList();

    public e(t.f fVar) {
        this.f34294a = fVar;
        this.f34297d = fVar;
    }

    private void a(f fVar, int i10, int i11, f fVar2, ArrayList arrayList, k kVar) {
        m mVar = fVar.f34306d;
        if (mVar.f34340c == null) {
            t.f fVar3 = this.f34294a;
            if (mVar == fVar3.f34149e || mVar == fVar3.f34151f) {
                return;
            }
            if (kVar == null) {
                kVar = new k(mVar, i11);
                arrayList.add(kVar);
            }
            mVar.f34340c = kVar;
            kVar.a(mVar);
            for (d dVar : mVar.f34345h.f34313k) {
                if (dVar instanceof f) {
                    a((f) dVar, i10, 0, fVar2, arrayList, kVar);
                }
            }
            for (d dVar2 : mVar.f34346i.f34313k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i10, 1, fVar2, arrayList, kVar);
                }
            }
            if (i10 == 1 && (mVar instanceof l)) {
                for (d dVar3 : ((l) mVar).f34335k.f34313k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i10, 2, fVar2, arrayList, kVar);
                    }
                }
            }
            for (f fVar4 : mVar.f34345h.f34314l) {
                if (fVar4 == fVar2) {
                    kVar.f34329b = true;
                }
                a(fVar4, i10, 0, fVar2, arrayList, kVar);
            }
            for (f fVar5 : mVar.f34346i.f34314l) {
                if (fVar5 == fVar2) {
                    kVar.f34329b = true;
                }
                a(fVar5, i10, 1, fVar2, arrayList, kVar);
            }
            if (i10 == 1 && (mVar instanceof l)) {
                Iterator it = ((l) mVar).f34335k.f34314l.iterator();
                while (it.hasNext()) {
                    a((f) it.next(), i10, 2, fVar2, arrayList, kVar);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
    
        if (r2.f34165m == 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean b(t.f fVar) {
        int i10;
        e.b bVar;
        int i11;
        e.b bVar2;
        e eVar;
        t.e eVar2;
        e.b[] bVarArr;
        e.b bVar3;
        g gVar;
        int t10;
        e.b bVar4;
        e.b bVar5;
        Iterator it = fVar.f34206w0.iterator();
        while (it.hasNext()) {
            t.e eVar3 = (t.e) it.next();
            e.b[] bVarArr2 = eVar3.M;
            e.b bVar6 = bVarArr2[0];
            e.b bVar7 = bVarArr2[1];
            if (eVar3.M() != 8) {
                if (eVar3.f34173q < 1.0f && bVar6 == e.b.MATCH_CONSTRAINT) {
                    eVar3.f34163l = 2;
                }
                if (eVar3.f34179t < 1.0f && bVar7 == e.b.MATCH_CONSTRAINT) {
                    eVar3.f34165m = 2;
                }
                if (eVar3.r() > 0.0f) {
                    e.b bVar8 = e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == e.b.WRAP_CONTENT || bVar7 == e.b.FIXED)) {
                        eVar3.f34163l = 3;
                    } else {
                        if (bVar7 != bVar8 || (bVar6 != e.b.WRAP_CONTENT && bVar6 != e.b.FIXED)) {
                            if (bVar6 == bVar8 && bVar7 == bVar8) {
                                if (eVar3.f34163l == 0) {
                                    eVar3.f34163l = 3;
                                }
                            }
                        }
                        eVar3.f34165m = 3;
                    }
                }
                e.b bVar9 = e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && eVar3.f34163l == 1 && (eVar3.B.f34125d == null || eVar3.D.f34125d == null)) {
                    bVar6 = e.b.WRAP_CONTENT;
                }
                e.b bVar10 = bVar6;
                if (bVar7 == bVar9 && eVar3.f34165m == 1 && (eVar3.C.f34125d == null || eVar3.E.f34125d == null)) {
                    bVar7 = e.b.WRAP_CONTENT;
                }
                e.b bVar11 = bVar7;
                j jVar = eVar3.f34149e;
                jVar.f34341d = bVar10;
                int i12 = eVar3.f34163l;
                jVar.f34338a = i12;
                l lVar = eVar3.f34151f;
                lVar.f34341d = bVar11;
                int i13 = eVar3.f34165m;
                lVar.f34338a = i13;
                e.b bVar12 = e.b.MATCH_PARENT;
                if ((bVar10 == bVar12 || bVar10 == e.b.FIXED || bVar10 == e.b.WRAP_CONTENT) && (bVar11 == bVar12 || bVar11 == e.b.FIXED || bVar11 == e.b.WRAP_CONTENT)) {
                    int N = eVar3.N();
                    if (bVar10 == bVar12) {
                        i10 = (fVar.N() - eVar3.B.f34126e) - eVar3.D.f34126e;
                        bVar = e.b.FIXED;
                    } else {
                        i10 = N;
                        bVar = bVar10;
                    }
                    int t11 = eVar3.t();
                    if (bVar11 == bVar12) {
                        i11 = (fVar.t() - eVar3.C.f34126e) - eVar3.E.f34126e;
                        bVar2 = e.b.FIXED;
                    } else {
                        i11 = t11;
                        bVar2 = bVar11;
                    }
                    eVar = this;
                    eVar2 = eVar3;
                } else {
                    if (bVar10 == bVar9 && (bVar11 == (bVar5 = e.b.WRAP_CONTENT) || bVar11 == e.b.FIXED)) {
                        if (i12 == 3) {
                            if (bVar11 == bVar5) {
                                l(eVar3, bVar5, 0, bVar5, 0);
                            }
                            i11 = eVar3.t();
                            i10 = (int) ((i11 * eVar3.Q) + 0.5f);
                            bVar2 = e.b.FIXED;
                            eVar = this;
                            eVar2 = eVar3;
                            bVar = bVar2;
                        } else if (i12 == 1) {
                            l(eVar3, bVar5, 0, bVar11, 0);
                            gVar = eVar3.f34149e.f34342e;
                            t10 = eVar3.N();
                            gVar.f34324m = t10;
                        } else if (i12 == 2) {
                            e.b bVar13 = fVar.M[0];
                            bVar5 = e.b.FIXED;
                            if (bVar13 == bVar5 || bVar13 == bVar12) {
                                i10 = (int) ((eVar3.f34173q * fVar.N()) + 0.5f);
                                i11 = eVar3.t();
                                eVar = this;
                                eVar2 = eVar3;
                                bVar = bVar5;
                                bVar2 = bVar11;
                            }
                        } else {
                            t.d[] dVarArr = eVar3.J;
                            if (dVarArr[0].f34125d == null || dVarArr[1].f34125d == null) {
                                i10 = 0;
                                i11 = 0;
                                eVar = this;
                                eVar2 = eVar3;
                                bVar = bVar5;
                                bVar2 = bVar11;
                            }
                        }
                    }
                    if (bVar11 == bVar9 && (bVar10 == (bVar4 = e.b.WRAP_CONTENT) || bVar10 == e.b.FIXED)) {
                        if (i13 == 3) {
                            if (bVar10 == bVar4) {
                                l(eVar3, bVar4, 0, bVar4, 0);
                            }
                            i10 = eVar3.N();
                            float f10 = eVar3.Q;
                            if (eVar3.s() == -1) {
                                f10 = 1.0f / f10;
                            }
                            i11 = (int) ((i10 * f10) + 0.5f);
                            bVar2 = e.b.FIXED;
                            eVar = this;
                            eVar2 = eVar3;
                            bVar = bVar2;
                        } else if (i13 == 1) {
                            l(eVar3, bVar10, 0, bVar4, 0);
                            gVar = eVar3.f34151f.f34342e;
                            t10 = eVar3.t();
                            gVar.f34324m = t10;
                        } else if (i13 == 2) {
                            e.b bVar14 = fVar.M[1];
                            e.b bVar15 = e.b.FIXED;
                            if (bVar14 == bVar15 || bVar14 == bVar12) {
                                float f11 = eVar3.f34179t;
                                i10 = eVar3.N();
                                eVar = this;
                                eVar2 = eVar3;
                                bVar = bVar10;
                                bVar2 = bVar15;
                                i11 = (int) ((f11 * fVar.t()) + 0.5f);
                            }
                        } else {
                            t.d[] dVarArr2 = eVar3.J;
                            if (dVarArr2[2].f34125d == null || dVarArr2[3].f34125d == null) {
                                i10 = 0;
                                i11 = 0;
                                eVar = this;
                                eVar2 = eVar3;
                                bVar = bVar4;
                                bVar2 = bVar11;
                            }
                        }
                    }
                    if (bVar10 == bVar9 && bVar11 == bVar9) {
                        if (i12 == 1 || i13 == 1) {
                            e.b bVar16 = e.b.WRAP_CONTENT;
                            l(eVar3, bVar16, 0, bVar16, 0);
                            eVar3.f34149e.f34342e.f34324m = eVar3.N();
                            gVar = eVar3.f34151f.f34342e;
                            t10 = eVar3.t();
                            gVar.f34324m = t10;
                        } else if (i13 == 2 && i12 == 2 && ((bVar3 = (bVarArr = fVar.M)[0]) == (bVar2 = e.b.FIXED) || bVar3 == bVar2)) {
                            e.b bVar17 = bVarArr[1];
                            if (bVar17 == bVar2 || bVar17 == bVar2) {
                                float f12 = eVar3.f34173q;
                                i10 = (int) ((f12 * fVar.N()) + 0.5f);
                                i11 = (int) ((eVar3.f34179t * fVar.t()) + 0.5f);
                                eVar = this;
                                eVar2 = eVar3;
                                bVar = bVar2;
                            }
                        }
                    }
                }
                eVar.l(eVar2, bVar, i10, bVar2, i11);
                eVar3.f34149e.f34342e.d(eVar3.N());
                eVar3.f34151f.f34342e.d(eVar3.t());
            }
            eVar3.f34141a = true;
        }
        return false;
    }

    private int e(t.f fVar, int i10) {
        int size = this.f34302i.size();
        long j10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            j10 = Math.max(j10, ((k) this.f34302i.get(i11)).b(fVar, i10));
        }
        return (int) j10;
    }

    private void i(m mVar, int i10, ArrayList arrayList) {
        for (d dVar : mVar.f34345h.f34313k) {
            if (dVar instanceof f) {
                a((f) dVar, i10, 0, mVar.f34346i, arrayList, null);
            } else if (dVar instanceof m) {
                a(((m) dVar).f34345h, i10, 0, mVar.f34346i, arrayList, null);
            }
        }
        for (d dVar2 : mVar.f34346i.f34313k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i10, 1, mVar.f34345h, arrayList, null);
            } else if (dVar2 instanceof m) {
                a(((m) dVar2).f34346i, i10, 1, mVar.f34345h, arrayList, null);
            }
        }
        if (i10 == 1) {
            for (d dVar3 : ((l) mVar).f34335k.f34313k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i10, 2, null, arrayList, null);
                }
            }
        }
    }

    private void l(t.e eVar, e.b bVar, int i10, e.b bVar2, int i11) {
        b.a aVar = this.f34301h;
        aVar.f34282a = bVar;
        aVar.f34283b = bVar2;
        aVar.f34284c = i10;
        aVar.f34285d = i11;
        this.f34300g.a(eVar, aVar);
        eVar.A0(this.f34301h.f34286e);
        eVar.e0(this.f34301h.f34287f);
        eVar.d0(this.f34301h.f34289h);
        eVar.Y(this.f34301h.f34288g);
    }

    public void c() {
        d(this.f34298e);
        this.f34302i.clear();
        k.f34327h = 0;
        i(this.f34294a.f34149e, 0, this.f34302i);
        i(this.f34294a.f34151f, 1, this.f34302i);
        this.f34295b = false;
    }

    public void d(ArrayList arrayList) {
        m hVar;
        arrayList.clear();
        this.f34297d.f34149e.f();
        this.f34297d.f34151f.f();
        arrayList.add(this.f34297d.f34149e);
        arrayList.add(this.f34297d.f34151f);
        Iterator it = this.f34297d.f34206w0.iterator();
        HashSet hashSet = null;
        while (it.hasNext()) {
            t.e eVar = (t.e) it.next();
            if (eVar instanceof t.g) {
                hVar = new h(eVar);
            } else {
                if (eVar.T()) {
                    if (eVar.f34145c == null) {
                        eVar.f34145c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f34145c);
                } else {
                    arrayList.add(eVar.f34149e);
                }
                if (eVar.V()) {
                    if (eVar.f34147d == null) {
                        eVar.f34147d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f34147d);
                } else {
                    arrayList.add(eVar.f34151f);
                }
                if (eVar instanceof t.i) {
                    hVar = new i(eVar);
                }
            }
            arrayList.add(hVar);
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((m) it2.next()).f();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            m mVar = (m) it3.next();
            if (mVar.f34339b != this.f34297d) {
                mVar.d();
            }
        }
    }

    public boolean f(boolean z10) {
        boolean z11;
        boolean z12 = true;
        boolean z13 = z10 & true;
        if (this.f34295b || this.f34296c) {
            Iterator it = this.f34294a.f34206w0.iterator();
            while (it.hasNext()) {
                t.e eVar = (t.e) it.next();
                eVar.f34141a = false;
                eVar.f34149e.r();
                eVar.f34151f.q();
            }
            t.f fVar = this.f34294a;
            fVar.f34141a = false;
            fVar.f34149e.r();
            this.f34294a.f34151f.q();
            this.f34296c = false;
        }
        if (b(this.f34297d)) {
            return false;
        }
        this.f34294a.B0(0);
        this.f34294a.C0(0);
        e.b q10 = this.f34294a.q(0);
        e.b q11 = this.f34294a.q(1);
        if (this.f34295b) {
            c();
        }
        int O = this.f34294a.O();
        int P = this.f34294a.P();
        this.f34294a.f34149e.f34345h.d(O);
        this.f34294a.f34151f.f34345h.d(P);
        m();
        e.b bVar = e.b.WRAP_CONTENT;
        if (q10 == bVar || q11 == bVar) {
            if (z13) {
                Iterator it2 = this.f34298e.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (!((m) it2.next()).m()) {
                        z13 = false;
                        break;
                    }
                }
            }
            if (z13 && q10 == e.b.WRAP_CONTENT) {
                this.f34294a.i0(e.b.FIXED);
                t.f fVar2 = this.f34294a;
                fVar2.A0(e(fVar2, 0));
                t.f fVar3 = this.f34294a;
                fVar3.f34149e.f34342e.d(fVar3.N());
            }
            if (z13 && q11 == e.b.WRAP_CONTENT) {
                this.f34294a.w0(e.b.FIXED);
                t.f fVar4 = this.f34294a;
                fVar4.e0(e(fVar4, 1));
                t.f fVar5 = this.f34294a;
                fVar5.f34151f.f34342e.d(fVar5.t());
            }
        }
        t.f fVar6 = this.f34294a;
        e.b bVar2 = fVar6.M[0];
        e.b bVar3 = e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == e.b.MATCH_PARENT) {
            int N = fVar6.N() + O;
            this.f34294a.f34149e.f34346i.d(N);
            this.f34294a.f34149e.f34342e.d(N - O);
            m();
            t.f fVar7 = this.f34294a;
            e.b bVar4 = fVar7.M[1];
            if (bVar4 == bVar3 || bVar4 == e.b.MATCH_PARENT) {
                int t10 = fVar7.t() + P;
                this.f34294a.f34151f.f34346i.d(t10);
                this.f34294a.f34151f.f34342e.d(t10 - P);
            }
            m();
            z11 = true;
        } else {
            z11 = false;
        }
        Iterator it3 = this.f34298e.iterator();
        while (it3.hasNext()) {
            m mVar = (m) it3.next();
            if (mVar.f34339b != this.f34294a || mVar.f34344g) {
                mVar.e();
            }
        }
        Iterator it4 = this.f34298e.iterator();
        while (it4.hasNext()) {
            m mVar2 = (m) it4.next();
            if (z11 || mVar2.f34339b != this.f34294a) {
                if (!mVar2.f34345h.f34312j || ((!mVar2.f34346i.f34312j && !(mVar2 instanceof h)) || (!mVar2.f34342e.f34312j && !(mVar2 instanceof c) && !(mVar2 instanceof h)))) {
                    z12 = false;
                    break;
                }
            }
        }
        this.f34294a.i0(q10);
        this.f34294a.w0(q11);
        return z12;
    }

    public boolean g(boolean z10) {
        if (this.f34295b) {
            Iterator it = this.f34294a.f34206w0.iterator();
            while (it.hasNext()) {
                t.e eVar = (t.e) it.next();
                eVar.f34141a = false;
                j jVar = eVar.f34149e;
                jVar.f34342e.f34312j = false;
                jVar.f34344g = false;
                jVar.r();
                l lVar = eVar.f34151f;
                lVar.f34342e.f34312j = false;
                lVar.f34344g = false;
                lVar.q();
            }
            t.f fVar = this.f34294a;
            fVar.f34141a = false;
            j jVar2 = fVar.f34149e;
            jVar2.f34342e.f34312j = false;
            jVar2.f34344g = false;
            jVar2.r();
            l lVar2 = this.f34294a.f34151f;
            lVar2.f34342e.f34312j = false;
            lVar2.f34344g = false;
            lVar2.q();
            c();
        }
        if (b(this.f34297d)) {
            return false;
        }
        this.f34294a.B0(0);
        this.f34294a.C0(0);
        this.f34294a.f34149e.f34345h.d(0);
        this.f34294a.f34151f.f34345h.d(0);
        return true;
    }

    public boolean h(boolean z10, int i10) {
        boolean z11;
        e.b bVar;
        g gVar;
        int t10;
        boolean z12 = true;
        boolean z13 = z10 & true;
        e.b q10 = this.f34294a.q(0);
        e.b q11 = this.f34294a.q(1);
        int O = this.f34294a.O();
        int P = this.f34294a.P();
        if (z13 && (q10 == (bVar = e.b.WRAP_CONTENT) || q11 == bVar)) {
            Iterator it = this.f34298e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                m mVar = (m) it.next();
                if (mVar.f34343f == i10 && !mVar.m()) {
                    z13 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z13 && q10 == e.b.WRAP_CONTENT) {
                    this.f34294a.i0(e.b.FIXED);
                    t.f fVar = this.f34294a;
                    fVar.A0(e(fVar, 0));
                    t.f fVar2 = this.f34294a;
                    gVar = fVar2.f34149e.f34342e;
                    t10 = fVar2.N();
                    gVar.d(t10);
                }
            } else if (z13 && q11 == e.b.WRAP_CONTENT) {
                this.f34294a.w0(e.b.FIXED);
                t.f fVar3 = this.f34294a;
                fVar3.e0(e(fVar3, 1));
                t.f fVar4 = this.f34294a;
                gVar = fVar4.f34151f.f34342e;
                t10 = fVar4.t();
                gVar.d(t10);
            }
        }
        t.f fVar5 = this.f34294a;
        if (i10 == 0) {
            e.b bVar2 = fVar5.M[0];
            if (bVar2 == e.b.FIXED || bVar2 == e.b.MATCH_PARENT) {
                int N = fVar5.N() + O;
                this.f34294a.f34149e.f34346i.d(N);
                this.f34294a.f34149e.f34342e.d(N - O);
                z11 = true;
            }
            z11 = false;
        } else {
            e.b bVar3 = fVar5.M[1];
            if (bVar3 == e.b.FIXED || bVar3 == e.b.MATCH_PARENT) {
                int t11 = fVar5.t() + P;
                this.f34294a.f34151f.f34346i.d(t11);
                this.f34294a.f34151f.f34342e.d(t11 - P);
                z11 = true;
            }
            z11 = false;
        }
        m();
        Iterator it2 = this.f34298e.iterator();
        while (it2.hasNext()) {
            m mVar2 = (m) it2.next();
            if (mVar2.f34343f == i10 && (mVar2.f34339b != this.f34294a || mVar2.f34344g)) {
                mVar2.e();
            }
        }
        Iterator it3 = this.f34298e.iterator();
        while (it3.hasNext()) {
            m mVar3 = (m) it3.next();
            if (mVar3.f34343f == i10 && (z11 || mVar3.f34339b != this.f34294a)) {
                if (!mVar3.f34345h.f34312j || !mVar3.f34346i.f34312j || (!(mVar3 instanceof c) && !mVar3.f34342e.f34312j)) {
                    z12 = false;
                    break;
                }
            }
        }
        this.f34294a.i0(q10);
        this.f34294a.w0(q11);
        return z12;
    }

    public void j() {
        this.f34295b = true;
    }

    public void k() {
        this.f34296c = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0008 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m() {
        g gVar;
        int N;
        g gVar2;
        int N2;
        g gVar3;
        Iterator it = this.f34294a.f34206w0.iterator();
        while (it.hasNext()) {
            t.e eVar = (t.e) it.next();
            if (!eVar.f34141a) {
                e.b[] bVarArr = eVar.M;
                boolean z10 = false;
                e.b bVar = bVarArr[0];
                e.b bVar2 = bVarArr[1];
                int i10 = eVar.f34163l;
                int i11 = eVar.f34165m;
                e.b bVar3 = e.b.WRAP_CONTENT;
                boolean z11 = bVar == bVar3 || (bVar == e.b.MATCH_CONSTRAINT && i10 == 1);
                if (bVar2 == bVar3 || (bVar2 == e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                g gVar4 = eVar.f34149e.f34342e;
                boolean z12 = gVar4.f34312j;
                g gVar5 = eVar.f34151f.f34342e;
                boolean z13 = gVar5.f34312j;
                if (z12 && z13) {
                    e.b bVar4 = e.b.FIXED;
                    l(eVar, bVar4, gVar4.f34309g, bVar4, gVar5.f34309g);
                } else if (z12 && z10) {
                    l(eVar, e.b.FIXED, gVar4.f34309g, bVar3, gVar5.f34309g);
                    if (bVar2 == e.b.MATCH_CONSTRAINT) {
                        gVar2 = eVar.f34151f.f34342e;
                        N2 = eVar.t();
                        gVar2.f34324m = N2;
                        if (!eVar.f34141a) {
                            gVar3.d(eVar.l());
                        }
                    } else {
                        gVar = eVar.f34151f.f34342e;
                        N = eVar.t();
                        gVar.d(N);
                    }
                } else {
                    if (z13 && z11) {
                        l(eVar, bVar3, gVar4.f34309g, e.b.FIXED, gVar5.f34309g);
                        if (bVar == e.b.MATCH_CONSTRAINT) {
                            gVar2 = eVar.f34149e.f34342e;
                            N2 = eVar.N();
                            gVar2.f34324m = N2;
                        } else {
                            gVar = eVar.f34149e.f34342e;
                            N = eVar.N();
                            gVar.d(N);
                        }
                    }
                    if (!eVar.f34141a && (gVar3 = eVar.f34151f.f34336l) != null) {
                        gVar3.d(eVar.l());
                    }
                }
                eVar.f34141a = true;
                if (!eVar.f34141a) {
                }
            }
        }
    }

    public void n(b.InterfaceC0291b interfaceC0291b) {
        this.f34300g = interfaceC0291b;
    }
}
