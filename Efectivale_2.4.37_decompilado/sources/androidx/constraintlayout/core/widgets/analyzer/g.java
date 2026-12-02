package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import java.util.ArrayList;
import java.util.Iterator;
import n.d;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class g {
    public static m a(n.e eVar, int i6, ArrayList arrayList, m mVar) {
        int i7;
        int s12;
        if (i6 == 0) {
            i7 = eVar.I0;
        } else {
            i7 = eVar.J0;
        }
        int i8 = 0;
        if (i7 != -1 && (mVar == null || i7 != mVar.f2055b)) {
            int i9 = 0;
            while (true) {
                if (i9 >= arrayList.size()) {
                    break;
                }
                m mVar2 = (m) arrayList.get(i9);
                if (mVar2.c() == i7) {
                    if (mVar != null) {
                        mVar.g(i6, mVar2);
                        arrayList.remove(mVar);
                    }
                    mVar = mVar2;
                } else {
                    i9++;
                }
            }
        } else if (i7 != -1) {
            return mVar;
        }
        if (mVar == null) {
            if ((eVar instanceof n.i) && (s12 = ((n.i) eVar).s1(i6)) != -1) {
                int i10 = 0;
                while (true) {
                    if (i10 >= arrayList.size()) {
                        break;
                    }
                    m mVar3 = (m) arrayList.get(i10);
                    if (mVar3.c() == s12) {
                        mVar = mVar3;
                        break;
                    }
                    i10++;
                }
            }
            if (mVar == null) {
                mVar = new m(i6);
            }
            arrayList.add(mVar);
        }
        if (mVar.a(eVar)) {
            if (eVar instanceof n.h) {
                n.h hVar = (n.h) eVar;
                n.d r12 = hVar.r1();
                if (hVar.s1() == 0) {
                    i8 = 1;
                }
                r12.c(i8, arrayList, mVar);
            }
            if (i6 == 0) {
                eVar.I0 = mVar.c();
                eVar.O.c(i6, arrayList, mVar);
                eVar.Q.c(i6, arrayList, mVar);
            } else {
                eVar.J0 = mVar.c();
                eVar.P.c(i6, arrayList, mVar);
                eVar.S.c(i6, arrayList, mVar);
                eVar.R.c(i6, arrayList, mVar);
            }
            eVar.V.c(i6, arrayList, mVar);
        }
        return mVar;
    }

    private static m b(ArrayList arrayList, int i6) {
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            m mVar = (m) arrayList.get(i7);
            if (i6 == mVar.f2055b) {
                return mVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0387 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0383  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(n.f fVar, BasicMeasure.Measurer measurer) {
        m mVar;
        boolean z6;
        m mVar2;
        ArrayList r12 = fVar.r1();
        int size = r12.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            n.e eVar = (n.e) r12.get(i7);
            if (!d(fVar.A(), fVar.T(), eVar.A(), eVar.T()) || (eVar instanceof n.g)) {
                return false;
            }
        }
        int i8 = 0;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i8 < size) {
            n.e eVar2 = (n.e) r12.get(i8);
            if (!d(fVar.A(), fVar.T(), eVar2.A(), eVar2.T())) {
                n.f.S1(i6, eVar2, measurer, fVar.f13845p1, BasicMeasure.a.f1991k);
            }
            boolean z7 = eVar2 instanceof n.h;
            if (z7) {
                n.h hVar = (n.h) eVar2;
                if (hVar.s1() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(hVar);
                }
                if (hVar.s1() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(hVar);
                }
            }
            if (eVar2 instanceof n.i) {
                if (eVar2 instanceof n.a) {
                    n.a aVar = (n.a) eVar2;
                    if (aVar.x1() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(aVar);
                    }
                    if (aVar.x1() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(aVar);
                    }
                } else {
                    n.i iVar = (n.i) eVar2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(iVar);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(iVar);
                }
            }
            if (eVar2.O.f13756f == null && eVar2.Q.f13756f == null && !z7 && !(eVar2 instanceof n.a)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(eVar2);
            }
            if (eVar2.P.f13756f == null && eVar2.R.f13756f == null && eVar2.S.f13756f == null && !z7 && !(eVar2 instanceof n.a)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(eVar2);
            }
            i8++;
            i6 = 0;
        }
        ArrayList arrayList7 = new ArrayList();
        if (arrayList != null) {
            int size2 = arrayList.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj = arrayList.get(i9);
                i9++;
                a((n.h) obj, 0, arrayList7, null);
            }
        }
        if (arrayList2 != null) {
            int size3 = arrayList2.size();
            int i10 = 0;
            while (i10 < size3) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                n.i iVar2 = (n.i) obj2;
                m a7 = a(iVar2, 0, arrayList7, null);
                iVar2.r1(arrayList7, 0, a7);
                a7.b(arrayList7);
            }
        }
        n.d o6 = fVar.o(d.b.LEFT);
        if (o6.d() != null) {
            Iterator it = o6.d().iterator();
            while (it.hasNext()) {
                a(((n.d) it.next()).f13754d, 0, arrayList7, null);
            }
        }
        n.d o7 = fVar.o(d.b.RIGHT);
        if (o7.d() != null) {
            Iterator it2 = o7.d().iterator();
            while (it2.hasNext()) {
                a(((n.d) it2.next()).f13754d, 0, arrayList7, null);
            }
        }
        n.d o8 = fVar.o(d.b.CENTER);
        if (o8.d() != null) {
            Iterator it3 = o8.d().iterator();
            while (it3.hasNext()) {
                a(((n.d) it3.next()).f13754d, 0, arrayList7, null);
            }
        }
        if (arrayList5 != null) {
            int size4 = arrayList5.size();
            int i11 = 0;
            while (i11 < size4) {
                Object obj3 = arrayList5.get(i11);
                i11++;
                a((n.e) obj3, 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            int size5 = arrayList3.size();
            int i12 = 0;
            while (i12 < size5) {
                Object obj4 = arrayList3.get(i12);
                i12++;
                a((n.h) obj4, 1, arrayList7, null);
            }
        }
        if (arrayList4 != null) {
            int size6 = arrayList4.size();
            int i13 = 0;
            while (i13 < size6) {
                Object obj5 = arrayList4.get(i13);
                i13++;
                n.i iVar3 = (n.i) obj5;
                m a8 = a(iVar3, 1, arrayList7, null);
                iVar3.r1(arrayList7, 1, a8);
                a8.b(arrayList7);
            }
        }
        n.d o9 = fVar.o(d.b.TOP);
        if (o9.d() != null) {
            Iterator it4 = o9.d().iterator();
            while (it4.hasNext()) {
                a(((n.d) it4.next()).f13754d, 1, arrayList7, null);
            }
        }
        n.d o10 = fVar.o(d.b.BASELINE);
        if (o10.d() != null) {
            Iterator it5 = o10.d().iterator();
            while (it5.hasNext()) {
                a(((n.d) it5.next()).f13754d, 1, arrayList7, null);
            }
        }
        n.d o11 = fVar.o(d.b.BOTTOM);
        if (o11.d() != null) {
            Iterator it6 = o11.d().iterator();
            while (it6.hasNext()) {
                a(((n.d) it6.next()).f13754d, 1, arrayList7, null);
            }
        }
        n.d o12 = fVar.o(d.b.CENTER);
        if (o12.d() != null) {
            Iterator it7 = o12.d().iterator();
            while (it7.hasNext()) {
                a(((n.d) it7.next()).f13754d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            int size7 = arrayList6.size();
            int i14 = 0;
            while (i14 < size7) {
                Object obj6 = arrayList6.get(i14);
                i14++;
                a((n.e) obj6, 1, arrayList7, null);
            }
        }
        for (int i15 = 0; i15 < size; i15++) {
            n.e eVar3 = (n.e) r12.get(i15);
            if (eVar3.s0()) {
                m b7 = b(arrayList7, eVar3.I0);
                m b8 = b(arrayList7, eVar3.J0);
                if (b7 != null && b8 != null) {
                    b7.g(0, b8);
                    b8.i(2);
                    arrayList7.remove(b7);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (fVar.A() == e.b.WRAP_CONTENT) {
            int size8 = arrayList7.size();
            mVar = null;
            int i16 = 0;
            int i17 = 0;
            while (i17 < size8) {
                Object obj7 = arrayList7.get(i17);
                i17++;
                m mVar3 = (m) obj7;
                if (mVar3.d() != 1) {
                    mVar3.h(false);
                    int f6 = mVar3.f(fVar.K1(), 0);
                    if (f6 > i16) {
                        mVar = mVar3;
                        i16 = f6;
                    }
                }
            }
            if (mVar != null) {
                fVar.P0(e.b.FIXED);
                fVar.k1(i16);
                mVar.h(true);
                if (fVar.T() != e.b.WRAP_CONTENT) {
                    int size9 = arrayList7.size();
                    mVar2 = null;
                    int i18 = 0;
                    int i19 = 0;
                    while (i18 < size9) {
                        Object obj8 = arrayList7.get(i18);
                        i18++;
                        m mVar4 = (m) obj8;
                        if (mVar4.d() != 0) {
                            mVar4.h(false);
                            int f7 = mVar4.f(fVar.K1(), 1);
                            if (f7 > i19) {
                                mVar2 = mVar4;
                                i19 = f7;
                            }
                        }
                    }
                    z6 = true;
                    if (mVar2 != null) {
                        fVar.g1(e.b.FIXED);
                        fVar.L0(i19);
                        mVar2.h(true);
                        if (mVar != null && mVar2 == null) {
                            return false;
                        }
                        return z6;
                    }
                } else {
                    z6 = true;
                }
                mVar2 = null;
                if (mVar != null) {
                }
                return z6;
            }
        }
        mVar = null;
        if (fVar.T() != e.b.WRAP_CONTENT) {
        }
        mVar2 = null;
        if (mVar != null) {
        }
        return z6;
    }

    public static boolean d(e.b bVar, e.b bVar2, e.b bVar3, e.b bVar4) {
        boolean z6;
        boolean z7;
        e.b bVar5;
        e.b bVar6;
        e.b bVar7 = e.b.FIXED;
        if (bVar3 != bVar7 && bVar3 != (bVar6 = e.b.WRAP_CONTENT) && (bVar3 != e.b.MATCH_PARENT || bVar == bVar6)) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (bVar4 != bVar7 && bVar4 != (bVar5 = e.b.WRAP_CONTENT) && (bVar4 != e.b.MATCH_PARENT || bVar2 == bVar5)) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (z6 || z7) {
            return true;
        }
        return false;
    }
}
