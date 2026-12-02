package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.widgets.Helper;
import java.util.ArrayList;
import n.d;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class BasicMeasure {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f1988a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private a f1989b = new a();

    /* renamed from: c, reason: collision with root package name */
    private n.f f1990c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Measurer {
        void a();

        void b(n.e eVar, a aVar);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: k, reason: collision with root package name */
        public static int f1991k = 0;

        /* renamed from: l, reason: collision with root package name */
        public static int f1992l = 1;

        /* renamed from: m, reason: collision with root package name */
        public static int f1993m = 2;

        /* renamed from: a, reason: collision with root package name */
        public e.b f1994a;

        /* renamed from: b, reason: collision with root package name */
        public e.b f1995b;

        /* renamed from: c, reason: collision with root package name */
        public int f1996c;

        /* renamed from: d, reason: collision with root package name */
        public int f1997d;

        /* renamed from: e, reason: collision with root package name */
        public int f1998e;

        /* renamed from: f, reason: collision with root package name */
        public int f1999f;

        /* renamed from: g, reason: collision with root package name */
        public int f2000g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f2001h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f2002i;

        /* renamed from: j, reason: collision with root package name */
        public int f2003j;
    }

    public BasicMeasure(n.f fVar) {
        this.f1990c = fVar;
    }

    private boolean a(Measurer measurer, n.e eVar, int i6) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        this.f1989b.f1994a = eVar.A();
        this.f1989b.f1995b = eVar.T();
        this.f1989b.f1996c = eVar.W();
        this.f1989b.f1997d = eVar.x();
        a aVar = this.f1989b;
        aVar.f2002i = false;
        aVar.f2003j = i6;
        e.b bVar = aVar.f1994a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (aVar.f1995b == bVar2) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z6 && eVar.f13778d0 > 0.0f) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (z7 && eVar.f13778d0 > 0.0f) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z8 && eVar.f13819y[0] == 4) {
            aVar.f1994a = e.b.FIXED;
        }
        if (z9 && eVar.f13819y[1] == 4) {
            aVar.f1995b = e.b.FIXED;
        }
        measurer.b(eVar, aVar);
        eVar.k1(this.f1989b.f1998e);
        eVar.L0(this.f1989b.f1999f);
        eVar.K0(this.f1989b.f2001h);
        eVar.A0(this.f1989b.f2000g);
        a aVar2 = this.f1989b;
        aVar2.f2003j = a.f1991k;
        return aVar2.f2002i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x008d, code lost:
    
        if (r8 != r9) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0094, code lost:
    
        if (r5.f13778d0 <= 0.0f) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b(n.f fVar) {
        boolean z6;
        j jVar;
        l lVar;
        int size = fVar.L0.size();
        boolean T1 = fVar.T1(64);
        Measurer I1 = fVar.I1();
        for (int i6 = 0; i6 < size; i6++) {
            n.e eVar = (n.e) fVar.L0.get(i6);
            if (!(eVar instanceof n.h) && !(eVar instanceof n.a) && !eVar.l0() && (!T1 || (jVar = eVar.f13779e) == null || (lVar = eVar.f13781f) == null || !jVar.f2072e.f2024j || !lVar.f2072e.f2024j)) {
                e.b u6 = eVar.u(0);
                boolean z7 = true;
                e.b u7 = eVar.u(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (u6 == bVar && eVar.f13815w != 1 && u7 == bVar && eVar.f13817x != 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (!z6 && fVar.T1(1) && !(eVar instanceof n.k)) {
                    if (u6 == bVar && eVar.f13815w == 0 && u7 != bVar && !eVar.i0()) {
                        z6 = true;
                    }
                    if (u7 == bVar && eVar.f13817x == 0 && u6 != bVar && !eVar.i0()) {
                        z6 = true;
                    }
                    if (u6 != bVar) {
                    }
                }
                z7 = z6;
                if (!z7) {
                    a(I1, eVar, a.f1991k);
                }
            }
        }
        I1.a();
    }

    private void c(n.f fVar, String str, int i6, int i7, int i8) {
        int I = fVar.I();
        int H = fVar.H();
        fVar.a1(0);
        fVar.Z0(0);
        fVar.k1(i7);
        fVar.L0(i8);
        fVar.a1(I);
        fVar.Z0(H);
        this.f1990c.X1(i6);
        this.f1990c.s1();
    }

    public long d(n.f fVar, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        boolean z6;
        int i15;
        int i16;
        int i17;
        n.f fVar2;
        long j6;
        int i18;
        int i19;
        boolean z7;
        BasicMeasure basicMeasure = this;
        Measurer I1 = fVar.I1();
        int size = fVar.L0.size();
        int W = fVar.W();
        int x6 = fVar.x();
        boolean b7 = n.j.b(i6, 128);
        boolean z8 = b7 || n.j.b(i6, 64);
        if (z8) {
            for (int i20 = 0; i20 < size; i20++) {
                n.e eVar = (n.e) fVar.L0.get(i20);
                e.b A = eVar.A();
                e.b bVar = e.b.MATCH_CONSTRAINT;
                boolean z9 = (A == bVar) && (eVar.T() == bVar) && eVar.v() > 0.0f;
                if ((eVar.i0() && z9) || ((eVar.k0() && z9) || (eVar instanceof n.k) || eVar.i0() || eVar.k0())) {
                    z8 = false;
                    break;
                }
            }
        }
        if (z8) {
            boolean z10 = LinearSystem.f1896r;
        }
        boolean z11 = z8 & ((i9 == 1073741824 && i11 == 1073741824) || b7);
        int i21 = 2;
        if (z11) {
            int min = Math.min(fVar.G(), i10);
            int min2 = Math.min(fVar.F(), i12);
            if (i9 == 1073741824 && fVar.W() != min) {
                fVar.k1(min);
                fVar.M1();
            }
            if (i11 == 1073741824 && fVar.x() != min2) {
                fVar.L0(min2);
                fVar.M1();
            }
            if (i9 == 1073741824 && i11 == 1073741824) {
                z6 = fVar.F1(b7);
                i15 = 2;
            } else {
                boolean G1 = fVar.G1(b7);
                if (i9 == 1073741824) {
                    G1 &= fVar.H1(b7, 0);
                    i15 = 1;
                } else {
                    i15 = 0;
                }
                if (i11 == 1073741824) {
                    z6 = fVar.H1(b7, 1) & G1;
                    i15++;
                } else {
                    z6 = G1;
                }
            }
            if (z6) {
                fVar.p1(i9 == 1073741824, i11 == 1073741824);
            }
        } else {
            z6 = false;
            i15 = 0;
        }
        long j7 = 0;
        if (z6 && i15 == 2) {
            return 0L;
        }
        int J1 = fVar.J1();
        if (size > 0) {
            b(fVar);
        }
        e(fVar);
        int size2 = basicMeasure.f1988a.size();
        if (size > 0) {
            basicMeasure.c(fVar, "First pass", 0, W, x6);
            i16 = W;
            i17 = x6;
        } else {
            i16 = W;
            i17 = x6;
        }
        if (size2 > 0) {
            e.b A2 = fVar.A();
            e.b bVar2 = e.b.WRAP_CONTENT;
            boolean z12 = A2 == bVar2;
            boolean z13 = fVar.T() == bVar2;
            int max = Math.max(fVar.W(), basicMeasure.f1990c.I());
            int max2 = Math.max(fVar.x(), basicMeasure.f1990c.H());
            int i22 = 0;
            boolean z14 = false;
            while (i22 < size2) {
                long j8 = j7;
                n.e eVar2 = (n.e) basicMeasure.f1988a.get(i22);
                if (eVar2 instanceof n.k) {
                    int W2 = eVar2.W();
                    int x7 = eVar2.x();
                    boolean a7 = z14 | basicMeasure.a(I1, eVar2, a.f1992l);
                    i19 = i16;
                    int W3 = eVar2.W();
                    z7 = z11;
                    int x8 = eVar2.x();
                    if (W3 != W2) {
                        eVar2.k1(W3);
                        if (z12 && eVar2.M() > max) {
                            max = Math.max(max, eVar2.M() + eVar2.o(d.b.RIGHT).f());
                        }
                        a7 = true;
                    }
                    if (x8 != x7) {
                        eVar2.L0(x8);
                        if (z13 && eVar2.r() > max2) {
                            max2 = Math.max(max2, eVar2.r() + eVar2.o(d.b.BOTTOM).f());
                        }
                        a7 = true;
                    }
                    z14 = a7 | ((n.k) eVar2).F1();
                } else {
                    i19 = i16;
                    z7 = z11;
                }
                i22++;
                i16 = i19;
                j7 = j8;
                z11 = z7;
                i21 = 2;
            }
            int i23 = i16;
            boolean z15 = z11;
            j6 = j7;
            int i24 = i21;
            int i25 = 0;
            while (i25 < i24) {
                int i26 = 0;
                while (i26 < size2) {
                    n.e eVar3 = (n.e) basicMeasure.f1988a.get(i26);
                    if (((eVar3 instanceof Helper) && !(eVar3 instanceof n.k)) || (eVar3 instanceof n.h) || eVar3.V() == 8 || ((z15 && eVar3.f13779e.f2072e.f2024j && eVar3.f13781f.f2072e.f2024j) || (eVar3 instanceof n.k))) {
                        i18 = i25;
                    } else {
                        int W4 = eVar3.W();
                        int x9 = eVar3.x();
                        int p6 = eVar3.p();
                        int i27 = a.f1992l;
                        if (i25 == 1) {
                            i27 = a.f1993m;
                        }
                        boolean a8 = z14 | basicMeasure.a(I1, eVar3, i27);
                        int W5 = eVar3.W();
                        i18 = i25;
                        int x10 = eVar3.x();
                        if (W5 != W4) {
                            eVar3.k1(W5);
                            if (z12 && eVar3.M() > max) {
                                max = Math.max(max, eVar3.M() + eVar3.o(d.b.RIGHT).f());
                            }
                            a8 = true;
                        }
                        if (x10 != x9) {
                            eVar3.L0(x10);
                            if (z13 && eVar3.r() > max2) {
                                max2 = Math.max(max2, eVar3.r() + eVar3.o(d.b.BOTTOM).f());
                            }
                            a8 = true;
                        }
                        z14 = (!eVar3.Z() || p6 == eVar3.p()) ? a8 : true;
                    }
                    i26++;
                    basicMeasure = this;
                    i25 = i18;
                }
                int i28 = i25;
                if (!z14) {
                    break;
                }
                i25 = i28 + 1;
                c(fVar, "intermediate pass", i25, i23, i17);
                i24 = 2;
                z14 = false;
                basicMeasure = this;
            }
            fVar2 = fVar;
        } else {
            fVar2 = fVar;
            j6 = 0;
        }
        fVar2.W1(J1);
        return j6;
    }

    public void e(n.f fVar) {
        this.f1988a.clear();
        int size = fVar.L0.size();
        for (int i6 = 0; i6 < size; i6++) {
            n.e eVar = (n.e) fVar.L0.get(i6);
            e.b A = eVar.A();
            e.b bVar = e.b.MATCH_CONSTRAINT;
            if (A == bVar || eVar.T() == bVar) {
                this.f1988a.add(eVar);
            }
        }
        fVar.M1();
    }
}
