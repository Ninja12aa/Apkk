package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import java.util.ArrayList;
import java.util.Iterator;
import n.d;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static BasicMeasure.a f2037a = new BasicMeasure.a();

    /* renamed from: b, reason: collision with root package name */
    private static int f2038b = 0;

    /* renamed from: c, reason: collision with root package name */
    private static int f2039c = 0;

    private static boolean a(int i6, n.e eVar) {
        n.f fVar;
        boolean z6;
        boolean z7;
        e.b bVar;
        e.b bVar2;
        e.b A = eVar.A();
        e.b T = eVar.T();
        if (eVar.K() != null) {
            fVar = (n.f) eVar.K();
        } else {
            fVar = null;
        }
        if (fVar != null) {
            fVar.A();
            e.b bVar3 = e.b.FIXED;
        }
        if (fVar != null) {
            fVar.T();
            e.b bVar4 = e.b.FIXED;
        }
        e.b bVar5 = e.b.FIXED;
        if (A != bVar5 && !eVar.n0() && A != e.b.WRAP_CONTENT && ((A != (bVar2 = e.b.MATCH_CONSTRAINT) || eVar.f13815w != 0 || eVar.f13778d0 != 0.0f || !eVar.a0(0)) && (A != bVar2 || eVar.f13815w != 1 || !eVar.d0(0, eVar.W())))) {
            z6 = false;
        } else {
            z6 = true;
        }
        if (T != bVar5 && !eVar.o0() && T != e.b.WRAP_CONTENT && ((T != (bVar = e.b.MATCH_CONSTRAINT) || eVar.f13817x != 0 || eVar.f13778d0 != 0.0f || !eVar.a0(1)) && (T != bVar || eVar.f13817x != 1 || !eVar.d0(1, eVar.x())))) {
            z7 = false;
        } else {
            z7 = true;
        }
        if (eVar.f13778d0 > 0.0f && (z6 || z7)) {
            return true;
        }
        if (!z6 || !z7) {
            return false;
        }
        return true;
    }

    private static void b(int i6, n.e eVar, BasicMeasure.Measurer measurer, boolean z6) {
        boolean z7;
        n.d dVar;
        n.d dVar2;
        boolean z8;
        boolean z9;
        n.d dVar3;
        n.d dVar4;
        if (eVar.g0()) {
            return;
        }
        boolean z10 = true;
        f2038b++;
        if (!(eVar instanceof n.f) && eVar.m0()) {
            int i7 = i6 + 1;
            if (a(i7, eVar)) {
                n.f.S1(i7, eVar, measurer, new BasicMeasure.a(), BasicMeasure.a.f1991k);
            }
        }
        n.d o6 = eVar.o(d.b.LEFT);
        n.d o7 = eVar.o(d.b.RIGHT);
        int e6 = o6.e();
        int e7 = o7.e();
        if (o6.d() != null && o6.n()) {
            Iterator it = o6.d().iterator();
            while (it.hasNext()) {
                n.d dVar5 = (n.d) it.next();
                n.e eVar2 = dVar5.f13754d;
                int i8 = i6 + 1;
                boolean a7 = a(i8, eVar2);
                if (eVar2.m0() && a7) {
                    z8 = z10;
                    n.f.S1(i8, eVar2, measurer, new BasicMeasure.a(), BasicMeasure.a.f1991k);
                } else {
                    z8 = z10;
                }
                if ((dVar5 == eVar2.O && (dVar4 = eVar2.Q.f13756f) != null && dVar4.n()) || (dVar5 == eVar2.Q && (dVar3 = eVar2.O.f13756f) != null && dVar3.n())) {
                    z9 = z8;
                } else {
                    z9 = false;
                }
                e.b A = eVar2.A();
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (A == bVar && !a7) {
                    if (eVar2.A() == bVar && eVar2.A >= 0 && eVar2.f13821z >= 0 && ((eVar2.V() == 8 || (eVar2.f13815w == 0 && eVar2.v() == 0.0f)) && !eVar2.i0() && !eVar2.l0() && z9 && !eVar2.i0())) {
                        e(i8, eVar, measurer, eVar2, z6);
                    }
                } else if (!eVar2.m0()) {
                    n.d dVar6 = eVar2.O;
                    if (dVar5 == dVar6 && eVar2.Q.f13756f == null) {
                        int f6 = dVar6.f() + e6;
                        eVar2.F0(f6, eVar2.W() + f6);
                        b(i8, eVar2, measurer, z6);
                    } else {
                        n.d dVar7 = eVar2.Q;
                        if (dVar5 == dVar7 && dVar6.f13756f == null) {
                            int f7 = e6 - dVar7.f();
                            eVar2.F0(f7 - eVar2.W(), f7);
                            b(i8, eVar2, measurer, z6);
                        } else if (z9 && !eVar2.i0()) {
                            d(i8, measurer, eVar2, z6);
                        }
                    }
                }
                z10 = z8;
            }
        }
        boolean z11 = z10;
        if (eVar instanceof n.h) {
            return;
        }
        if (o7.d() != null && o7.n()) {
            Iterator it2 = o7.d().iterator();
            while (it2.hasNext()) {
                n.d dVar8 = (n.d) it2.next();
                n.e eVar3 = dVar8.f13754d;
                int i9 = i6 + 1;
                boolean a8 = a(i9, eVar3);
                if (eVar3.m0() && a8) {
                    n.f.S1(i9, eVar3, measurer, new BasicMeasure.a(), BasicMeasure.a.f1991k);
                }
                if ((dVar8 == eVar3.O && (dVar2 = eVar3.Q.f13756f) != null && dVar2.n()) || (dVar8 == eVar3.Q && (dVar = eVar3.O.f13756f) != null && dVar.n())) {
                    z7 = z11;
                } else {
                    z7 = false;
                }
                e.b A2 = eVar3.A();
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (A2 == bVar2 && !a8) {
                    if (eVar3.A() == bVar2 && eVar3.A >= 0 && eVar3.f13821z >= 0 && (eVar3.V() == 8 || (eVar3.f13815w == 0 && eVar3.v() == 0.0f))) {
                        if (!eVar3.i0() && !eVar3.l0() && z7 && !eVar3.i0()) {
                            e(i9, eVar, measurer, eVar3, z6);
                        }
                    }
                } else if (!eVar3.m0()) {
                    n.d dVar9 = eVar3.O;
                    if (dVar8 == dVar9 && eVar3.Q.f13756f == null) {
                        int f8 = dVar9.f() + e7;
                        eVar3.F0(f8, eVar3.W() + f8);
                        b(i9, eVar3, measurer, z6);
                    } else {
                        n.d dVar10 = eVar3.Q;
                        if (dVar8 == dVar10 && dVar9.f13756f == null) {
                            int f9 = e7 - dVar10.f();
                            eVar3.F0(f9 - eVar3.W(), f9);
                            b(i9, eVar3, measurer, z6);
                        } else if (z7 && !eVar3.i0()) {
                            d(i9, measurer, eVar3, z6);
                        }
                    }
                }
            }
        }
        eVar.q0();
    }

    private static void c(int i6, n.a aVar, BasicMeasure.Measurer measurer, int i7, boolean z6) {
        if (aVar.t1()) {
            if (i7 == 0) {
                b(i6 + 1, aVar, measurer, z6);
            } else {
                i(i6 + 1, aVar, measurer);
            }
        }
    }

    private static void d(int i6, BasicMeasure.Measurer measurer, n.e eVar, boolean z6) {
        float f6;
        float y6 = eVar.y();
        int e6 = eVar.O.f13756f.e();
        int e7 = eVar.Q.f13756f.e();
        int f7 = eVar.O.f() + e6;
        int f8 = e7 - eVar.Q.f();
        if (e6 == e7) {
            y6 = 0.5f;
        } else {
            e6 = f7;
            e7 = f8;
        }
        int W = eVar.W();
        int i7 = (e7 - e6) - W;
        if (e6 > e7) {
            i7 = (e6 - e7) - W;
        }
        if (i7 > 0) {
            f6 = (y6 * i7) + 0.5f;
        } else {
            f6 = y6 * i7;
        }
        int i8 = ((int) f6) + e6;
        int i9 = i8 + W;
        if (e6 > e7) {
            i9 = i8 - W;
        }
        eVar.F0(i8, i9);
        b(i6 + 1, eVar, measurer, z6);
    }

    private static void e(int i6, n.e eVar, BasicMeasure.Measurer measurer, n.e eVar2, boolean z6) {
        int W;
        float y6 = eVar2.y();
        int e6 = eVar2.O.f13756f.e() + eVar2.O.f();
        int e7 = eVar2.Q.f13756f.e() - eVar2.Q.f();
        if (e7 >= e6) {
            int W2 = eVar2.W();
            if (eVar2.V() != 8) {
                int i7 = eVar2.f13815w;
                if (i7 == 2) {
                    if (eVar instanceof n.f) {
                        W = eVar.W();
                    } else {
                        W = eVar.K().W();
                    }
                    W2 = (int) (eVar2.y() * 0.5f * W);
                } else if (i7 == 0) {
                    W2 = e7 - e6;
                }
                W2 = Math.max(eVar2.f13821z, W2);
                int i8 = eVar2.A;
                if (i8 > 0) {
                    W2 = Math.min(i8, W2);
                }
            }
            int i9 = e6 + ((int) ((y6 * ((e7 - e6) - W2)) + 0.5f));
            eVar2.F0(i9, W2 + i9);
            b(i6 + 1, eVar2, measurer, z6);
        }
    }

    private static void f(int i6, BasicMeasure.Measurer measurer, n.e eVar) {
        float f6;
        float R = eVar.R();
        int e6 = eVar.P.f13756f.e();
        int e7 = eVar.R.f13756f.e();
        int f7 = eVar.P.f() + e6;
        int f8 = e7 - eVar.R.f();
        if (e6 == e7) {
            R = 0.5f;
        } else {
            e6 = f7;
            e7 = f8;
        }
        int x6 = eVar.x();
        int i7 = (e7 - e6) - x6;
        if (e6 > e7) {
            i7 = (e6 - e7) - x6;
        }
        if (i7 > 0) {
            f6 = (R * i7) + 0.5f;
        } else {
            f6 = R * i7;
        }
        int i8 = (int) f6;
        int i9 = e6 + i8;
        int i10 = i9 + x6;
        if (e6 > e7) {
            i9 = e6 - i8;
            i10 = i9 - x6;
        }
        eVar.I0(i9, i10);
        i(i6 + 1, eVar, measurer);
    }

    private static void g(int i6, n.e eVar, BasicMeasure.Measurer measurer, n.e eVar2) {
        int x6;
        float R = eVar2.R();
        int e6 = eVar2.P.f13756f.e() + eVar2.P.f();
        int e7 = eVar2.R.f13756f.e() - eVar2.R.f();
        if (e7 >= e6) {
            int x7 = eVar2.x();
            if (eVar2.V() != 8) {
                int i7 = eVar2.f13817x;
                if (i7 == 2) {
                    if (eVar instanceof n.f) {
                        x6 = eVar.x();
                    } else {
                        x6 = eVar.K().x();
                    }
                    x7 = (int) (R * 0.5f * x6);
                } else if (i7 == 0) {
                    x7 = e7 - e6;
                }
                x7 = Math.max(eVar2.C, x7);
                int i8 = eVar2.D;
                if (i8 > 0) {
                    x7 = Math.min(i8, x7);
                }
            }
            int i9 = e6 + ((int) ((R * ((e7 - e6) - x7)) + 0.5f));
            eVar2.I0(i9, x7 + i9);
            i(i6 + 1, eVar2, measurer);
        }
    }

    public static void h(n.f fVar, BasicMeasure.Measurer measurer) {
        e.b A = fVar.A();
        e.b T = fVar.T();
        f2038b = 0;
        f2039c = 0;
        fVar.v0();
        ArrayList r12 = fVar.r1();
        int size = r12.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((n.e) r12.get(i6)).v0();
        }
        boolean P1 = fVar.P1();
        if (A == e.b.FIXED) {
            fVar.F0(0, fVar.W());
        } else {
            fVar.G0(0);
        }
        boolean z6 = false;
        boolean z7 = false;
        for (int i7 = 0; i7 < size; i7++) {
            n.e eVar = (n.e) r12.get(i7);
            if (eVar instanceof n.h) {
                n.h hVar = (n.h) eVar;
                if (hVar.s1() == 1) {
                    if (hVar.t1() != -1) {
                        hVar.w1(hVar.t1());
                    } else if (hVar.u1() != -1 && fVar.n0()) {
                        hVar.w1(fVar.W() - hVar.u1());
                    } else if (fVar.n0()) {
                        hVar.w1((int) ((hVar.v1() * fVar.W()) + 0.5f));
                    }
                    z6 = true;
                }
            } else if ((eVar instanceof n.a) && ((n.a) eVar).x1() == 0) {
                z7 = true;
            }
        }
        if (z6) {
            for (int i8 = 0; i8 < size; i8++) {
                n.e eVar2 = (n.e) r12.get(i8);
                if (eVar2 instanceof n.h) {
                    n.h hVar2 = (n.h) eVar2;
                    if (hVar2.s1() == 1) {
                        b(0, hVar2, measurer, P1);
                    }
                }
            }
        }
        b(0, fVar, measurer, P1);
        if (z7) {
            for (int i9 = 0; i9 < size; i9++) {
                n.e eVar3 = (n.e) r12.get(i9);
                if (eVar3 instanceof n.a) {
                    n.a aVar = (n.a) eVar3;
                    if (aVar.x1() == 0) {
                        c(0, aVar, measurer, 0, P1);
                    }
                }
            }
        }
        if (T == e.b.FIXED) {
            fVar.I0(0, fVar.x());
        } else {
            fVar.H0(0);
        }
        boolean z8 = false;
        boolean z9 = false;
        for (int i10 = 0; i10 < size; i10++) {
            n.e eVar4 = (n.e) r12.get(i10);
            if (eVar4 instanceof n.h) {
                n.h hVar3 = (n.h) eVar4;
                if (hVar3.s1() == 0) {
                    if (hVar3.t1() != -1) {
                        hVar3.w1(hVar3.t1());
                    } else if (hVar3.u1() != -1 && fVar.o0()) {
                        hVar3.w1(fVar.x() - hVar3.u1());
                    } else if (fVar.o0()) {
                        hVar3.w1((int) ((hVar3.v1() * fVar.x()) + 0.5f));
                    }
                    z8 = true;
                }
            } else if ((eVar4 instanceof n.a) && ((n.a) eVar4).x1() == 1) {
                z9 = true;
            }
        }
        if (z8) {
            for (int i11 = 0; i11 < size; i11++) {
                n.e eVar5 = (n.e) r12.get(i11);
                if (eVar5 instanceof n.h) {
                    n.h hVar4 = (n.h) eVar5;
                    if (hVar4.s1() == 0) {
                        i(1, hVar4, measurer);
                    }
                }
            }
        }
        i(0, fVar, measurer);
        if (z9) {
            for (int i12 = 0; i12 < size; i12++) {
                n.e eVar6 = (n.e) r12.get(i12);
                if (eVar6 instanceof n.a) {
                    n.a aVar2 = (n.a) eVar6;
                    if (aVar2.x1() == 1) {
                        c(0, aVar2, measurer, 1, P1);
                    }
                }
            }
        }
        for (int i13 = 0; i13 < size; i13++) {
            n.e eVar7 = (n.e) r12.get(i13);
            if (eVar7.m0() && a(0, eVar7)) {
                n.f.S1(0, eVar7, measurer, f2037a, BasicMeasure.a.f1991k);
                if (eVar7 instanceof n.h) {
                    if (((n.h) eVar7).s1() == 0) {
                        i(0, eVar7, measurer);
                    } else {
                        b(0, eVar7, measurer, P1);
                    }
                } else {
                    b(0, eVar7, measurer, P1);
                    i(0, eVar7, measurer);
                }
            }
        }
    }

    private static void i(int i6, n.e eVar, BasicMeasure.Measurer measurer) {
        boolean z6;
        n.d dVar;
        n.d dVar2;
        boolean z7;
        n.d dVar3;
        n.d dVar4;
        if (eVar.p0()) {
            return;
        }
        boolean z8 = true;
        f2039c++;
        if (!(eVar instanceof n.f) && eVar.m0()) {
            int i7 = i6 + 1;
            if (a(i7, eVar)) {
                n.f.S1(i7, eVar, measurer, new BasicMeasure.a(), BasicMeasure.a.f1991k);
            }
        }
        n.d o6 = eVar.o(d.b.TOP);
        n.d o7 = eVar.o(d.b.BOTTOM);
        int e6 = o6.e();
        int e7 = o7.e();
        if (o6.d() != null && o6.n()) {
            Iterator it = o6.d().iterator();
            while (it.hasNext()) {
                n.d dVar5 = (n.d) it.next();
                n.e eVar2 = dVar5.f13754d;
                int i8 = i6 + 1;
                boolean a7 = a(i8, eVar2);
                if (eVar2.m0() && a7) {
                    n.f.S1(i8, eVar2, measurer, new BasicMeasure.a(), BasicMeasure.a.f1991k);
                }
                if ((dVar5 == eVar2.P && (dVar4 = eVar2.R.f13756f) != null && dVar4.n()) || (dVar5 == eVar2.R && (dVar3 = eVar2.P.f13756f) != null && dVar3.n())) {
                    z7 = z8;
                } else {
                    z7 = false;
                }
                e.b T = eVar2.T();
                boolean z9 = z8;
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (T == bVar && !a7) {
                    if (eVar2.T() == bVar && eVar2.D >= 0 && eVar2.C >= 0 && ((eVar2.V() == 8 || (eVar2.f13817x == 0 && eVar2.v() == 0.0f)) && !eVar2.k0() && !eVar2.l0() && z7 && !eVar2.k0())) {
                        g(i8, eVar, measurer, eVar2);
                    }
                } else if (!eVar2.m0()) {
                    n.d dVar6 = eVar2.P;
                    if (dVar5 == dVar6 && eVar2.R.f13756f == null) {
                        int f6 = dVar6.f() + e6;
                        eVar2.I0(f6, eVar2.x() + f6);
                        i(i8, eVar2, measurer);
                    } else {
                        n.d dVar7 = eVar2.R;
                        if (dVar5 == dVar7 && dVar6.f13756f == null) {
                            int f7 = e6 - dVar7.f();
                            eVar2.I0(f7 - eVar2.x(), f7);
                            i(i8, eVar2, measurer);
                        } else if (z7 && !eVar2.k0()) {
                            f(i8, measurer, eVar2);
                        }
                    }
                }
                z8 = z9;
            }
        }
        boolean z10 = z8;
        if (eVar instanceof n.h) {
            return;
        }
        if (o7.d() != null && o7.n()) {
            Iterator it2 = o7.d().iterator();
            while (it2.hasNext()) {
                n.d dVar8 = (n.d) it2.next();
                n.e eVar3 = dVar8.f13754d;
                int i9 = i6 + 1;
                boolean a8 = a(i9, eVar3);
                if (eVar3.m0() && a8) {
                    n.f.S1(i9, eVar3, measurer, new BasicMeasure.a(), BasicMeasure.a.f1991k);
                }
                if ((dVar8 == eVar3.P && (dVar2 = eVar3.R.f13756f) != null && dVar2.n()) || (dVar8 == eVar3.R && (dVar = eVar3.P.f13756f) != null && dVar.n())) {
                    z6 = z10;
                } else {
                    z6 = false;
                }
                e.b T2 = eVar3.T();
                e.b bVar2 = e.b.MATCH_CONSTRAINT;
                if (T2 == bVar2 && !a8) {
                    if (eVar3.T() == bVar2 && eVar3.D >= 0 && eVar3.C >= 0 && (eVar3.V() == 8 || (eVar3.f13817x == 0 && eVar3.v() == 0.0f))) {
                        if (!eVar3.k0() && !eVar3.l0() && z6 && !eVar3.k0()) {
                            g(i9, eVar, measurer, eVar3);
                        }
                    }
                } else if (!eVar3.m0()) {
                    n.d dVar9 = eVar3.P;
                    if (dVar8 == dVar9 && eVar3.R.f13756f == null) {
                        int f8 = dVar9.f() + e7;
                        eVar3.I0(f8, eVar3.x() + f8);
                        i(i9, eVar3, measurer);
                    } else {
                        n.d dVar10 = eVar3.R;
                        if (dVar8 == dVar10 && dVar9.f13756f == null) {
                            int f9 = e7 - dVar10.f();
                            eVar3.I0(f9 - eVar3.x(), f9);
                            i(i9, eVar3, measurer);
                        } else if (z6 && !eVar3.k0()) {
                            f(i9, measurer, eVar3);
                        }
                    }
                }
            }
        }
        n.d o8 = eVar.o(d.b.BASELINE);
        if (o8.d() != null && o8.n()) {
            int e8 = o8.e();
            Iterator it3 = o8.d().iterator();
            while (it3.hasNext()) {
                n.d dVar11 = (n.d) it3.next();
                n.e eVar4 = dVar11.f13754d;
                int i10 = i6 + 1;
                boolean a9 = a(i10, eVar4);
                if (eVar4.m0() && a9) {
                    n.f.S1(i10, eVar4, measurer, new BasicMeasure.a(), BasicMeasure.a.f1991k);
                }
                if (eVar4.T() != e.b.MATCH_CONSTRAINT || a9) {
                    if (!eVar4.m0() && dVar11 == eVar4.S) {
                        eVar4.E0(dVar11.f() + e8);
                        i(i10, eVar4, measurer);
                    }
                }
            }
        }
        eVar.r0();
    }
}
