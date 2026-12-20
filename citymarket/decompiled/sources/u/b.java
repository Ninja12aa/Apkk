package u;

import java.util.ArrayList;
import t.d;
import t.e;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f34279a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private a f34280b = new a();

    /* renamed from: c, reason: collision with root package name */
    private t.f f34281c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public e.b f34282a;

        /* renamed from: b, reason: collision with root package name */
        public e.b f34283b;

        /* renamed from: c, reason: collision with root package name */
        public int f34284c;

        /* renamed from: d, reason: collision with root package name */
        public int f34285d;

        /* renamed from: e, reason: collision with root package name */
        public int f34286e;

        /* renamed from: f, reason: collision with root package name */
        public int f34287f;

        /* renamed from: g, reason: collision with root package name */
        public int f34288g;

        /* renamed from: h, reason: collision with root package name */
        public boolean f34289h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f34290i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f34291j;
    }

    /* renamed from: u.b$b, reason: collision with other inner class name */
    public interface InterfaceC0291b {
        void a(t.e eVar, a aVar);

        void b();
    }

    public b(t.f fVar) {
        this.f34281c = fVar;
    }

    private boolean a(InterfaceC0291b interfaceC0291b, t.e eVar, boolean z10) {
        this.f34280b.f34282a = eVar.w();
        this.f34280b.f34283b = eVar.K();
        this.f34280b.f34284c = eVar.N();
        this.f34280b.f34285d = eVar.t();
        a aVar = this.f34280b;
        aVar.f34290i = false;
        aVar.f34291j = z10;
        e.b bVar = aVar.f34282a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z11 = bVar == bVar2;
        boolean z12 = aVar.f34283b == bVar2;
        boolean z13 = z11 && eVar.Q > 0.0f;
        boolean z14 = z12 && eVar.Q > 0.0f;
        if (z13 && eVar.f34167n[0] == 4) {
            aVar.f34282a = e.b.FIXED;
        }
        if (z14 && eVar.f34167n[1] == 4) {
            aVar.f34283b = e.b.FIXED;
        }
        interfaceC0291b.a(eVar, aVar);
        eVar.A0(this.f34280b.f34286e);
        eVar.e0(this.f34280b.f34287f);
        eVar.d0(this.f34280b.f34289h);
        eVar.Y(this.f34280b.f34288g);
        a aVar2 = this.f34280b;
        aVar2.f34291j = false;
        return aVar2.f34290i;
    }

    private void b(t.f fVar) {
        int size = fVar.f34206w0.size();
        InterfaceC0291b R0 = fVar.R0();
        for (int i10 = 0; i10 < size; i10++) {
            t.e eVar = (t.e) fVar.f34206w0.get(i10);
            if (!(eVar instanceof t.g) && (!eVar.f34149e.f34342e.f34312j || !eVar.f34151f.f34342e.f34312j)) {
                e.b q10 = eVar.q(0);
                e.b q11 = eVar.q(1);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (q10 != bVar || eVar.f34163l == 1 || q11 != bVar || eVar.f34165m == 1) {
                    a(R0, eVar, false);
                }
            }
        }
        R0.b();
    }

    private void c(t.f fVar, String str, int i10, int i11) {
        int C = fVar.C();
        int B = fVar.B();
        fVar.q0(0);
        fVar.p0(0);
        fVar.A0(i10);
        fVar.e0(i11);
        fVar.q0(C);
        fVar.p0(B);
        this.f34281c.G0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x024c, code lost:
    
        if (r10 != false) goto L149;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long d(t.f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        boolean z10;
        int i19;
        boolean z11;
        int i20;
        int i21;
        int i22;
        InterfaceC0291b interfaceC0291b;
        InterfaceC0291b R0 = fVar.R0();
        int size = fVar.f34206w0.size();
        int N = fVar.N();
        int t10 = fVar.t();
        boolean b10 = t.j.b(i10, 128);
        boolean z12 = b10 || t.j.b(i10, 64);
        if (z12) {
            for (int i23 = 0; i23 < size; i23++) {
                t.e eVar = (t.e) fVar.f34206w0.get(i23);
                e.b w10 = eVar.w();
                e.b bVar = e.b.MATCH_CONSTRAINT;
                boolean z13 = (w10 == bVar) && (eVar.K() == bVar) && eVar.r() > 0.0f;
                if ((eVar.T() && z13) || ((eVar.V() && z13) || eVar.T() || eVar.V())) {
                    z12 = false;
                    break;
                }
            }
        }
        if (z12) {
            boolean z14 = s.d.f33535r;
        }
        if (z12 && ((i13 == 1073741824 && i15 == 1073741824) || b10)) {
            int min = Math.min(fVar.A(), i14);
            int min2 = Math.min(fVar.z(), i16);
            if (i13 == 1073741824 && fVar.N() != min) {
                fVar.A0(min);
                fVar.T0();
            }
            if (i15 == 1073741824 && fVar.t() != min2) {
                fVar.e0(min2);
                fVar.T0();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                z10 = fVar.N0(b10);
                i19 = 2;
            } else {
                z10 = fVar.O0(b10);
                if (i13 == 1073741824) {
                    z10 &= fVar.P0(b10, 0);
                    i19 = 1;
                } else {
                    i19 = 0;
                }
                if (i15 == 1073741824) {
                    z10 &= fVar.P0(b10, 1);
                    i19++;
                }
            }
            if (z10) {
                fVar.E0(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            z10 = false;
            i19 = 0;
        }
        if (z10 && i19 == 2) {
            return 0L;
        }
        if (size > 0) {
            b(fVar);
        }
        int S0 = fVar.S0();
        int size2 = this.f34279a.size();
        if (size > 0) {
            c(fVar, "First pass", N, t10);
        }
        if (size2 > 0) {
            e.b w11 = fVar.w();
            e.b bVar2 = e.b.WRAP_CONTENT;
            boolean z15 = w11 == bVar2;
            boolean z16 = fVar.K() == bVar2;
            int max = Math.max(fVar.N(), this.f34281c.C());
            int max2 = Math.max(fVar.t(), this.f34281c.B());
            for (int i24 = 0; i24 < size2; i24++) {
            }
            int i25 = 0;
            boolean z17 = false;
            for (int i26 = 2; i25 < i26; i26 = 2) {
                int i27 = 0;
                while (i27 < size2) {
                    t.e eVar2 = (t.e) this.f34279a.get(i27);
                    if ((eVar2 instanceof t.h) || (eVar2 instanceof t.g)) {
                        i20 = size2;
                    } else {
                        i20 = size2;
                        if (eVar2.M() != 8 && (!eVar2.f34149e.f34342e.f34312j || !eVar2.f34151f.f34342e.f34312j)) {
                            int N2 = eVar2.N();
                            int t11 = eVar2.t();
                            i21 = S0;
                            int l10 = eVar2.l();
                            i22 = i25;
                            z17 |= a(R0, eVar2, true);
                            int N3 = eVar2.N();
                            interfaceC0291b = R0;
                            int t12 = eVar2.t();
                            if (N3 != N2) {
                                eVar2.A0(N3);
                                if (z15 && eVar2.G() > max) {
                                    max = Math.max(max, eVar2.G() + eVar2.k(d.b.RIGHT).b());
                                }
                                z17 = true;
                            }
                            if (t12 != t11) {
                                eVar2.e0(t12);
                                if (z16 && eVar2.n() > max2) {
                                    max2 = Math.max(max2, eVar2.n() + eVar2.k(d.b.BOTTOM).b());
                                }
                                z17 = true;
                            }
                            if (eVar2.Q() && l10 != eVar2.l()) {
                                z17 = true;
                            }
                            i27++;
                            size2 = i20;
                            S0 = i21;
                            i25 = i22;
                            R0 = interfaceC0291b;
                        }
                    }
                    i21 = S0;
                    interfaceC0291b = R0;
                    i22 = i25;
                    i27++;
                    size2 = i20;
                    S0 = i21;
                    i25 = i22;
                    R0 = interfaceC0291b;
                }
                int i28 = S0;
                int i29 = size2;
                InterfaceC0291b interfaceC0291b2 = R0;
                int i30 = i25;
                if (z17) {
                    c(fVar, "intermediate pass", N, t10);
                    z17 = false;
                }
                i25 = i30 + 1;
                size2 = i29;
                S0 = i28;
                R0 = interfaceC0291b2;
            }
            int i31 = S0;
            if (z17) {
                c(fVar, "2nd pass", N, t10);
                if (fVar.N() < max) {
                    fVar.A0(max);
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (fVar.t() < max2) {
                    fVar.e0(max2);
                }
                c(fVar, "3rd pass", N, t10);
            }
            S0 = i31;
        }
        fVar.c1(S0);
        return 0L;
    }

    public void e(t.f fVar) {
        int i10;
        this.f34279a.clear();
        int size = fVar.f34206w0.size();
        while (i10 < size) {
            t.e eVar = (t.e) fVar.f34206w0.get(i10);
            e.b w10 = eVar.w();
            e.b bVar = e.b.MATCH_CONSTRAINT;
            if (w10 != bVar) {
                e.b w11 = eVar.w();
                e.b bVar2 = e.b.MATCH_PARENT;
                i10 = (w11 == bVar2 || eVar.K() == bVar || eVar.K() == bVar2) ? 0 : i10 + 1;
            }
            this.f34279a.add(eVar);
        }
        fVar.T0();
    }
}
