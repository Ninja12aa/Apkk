package s;

import java.util.Arrays;
import java.util.HashMap;
import s.i;
import t.d;

/* loaded from: classes.dex */
public class d {

    /* renamed from: q, reason: collision with root package name */
    private static int f33534q = 1000;

    /* renamed from: r, reason: collision with root package name */
    public static boolean f33535r = true;

    /* renamed from: s, reason: collision with root package name */
    public static long f33536s;

    /* renamed from: t, reason: collision with root package name */
    public static long f33537t;

    /* renamed from: c, reason: collision with root package name */
    private a f33540c;

    /* renamed from: f, reason: collision with root package name */
    s.b[] f33543f;

    /* renamed from: m, reason: collision with root package name */
    final c f33550m;

    /* renamed from: p, reason: collision with root package name */
    private a f33553p;

    /* renamed from: a, reason: collision with root package name */
    int f33538a = 0;

    /* renamed from: b, reason: collision with root package name */
    private HashMap f33539b = null;

    /* renamed from: d, reason: collision with root package name */
    private int f33541d = 32;

    /* renamed from: e, reason: collision with root package name */
    private int f33542e = 32;

    /* renamed from: g, reason: collision with root package name */
    public boolean f33544g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f33545h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean[] f33546i = new boolean[32];

    /* renamed from: j, reason: collision with root package name */
    int f33547j = 1;

    /* renamed from: k, reason: collision with root package name */
    int f33548k = 0;

    /* renamed from: l, reason: collision with root package name */
    private int f33549l = 32;

    /* renamed from: n, reason: collision with root package name */
    private i[] f33551n = new i[f33534q];

    /* renamed from: o, reason: collision with root package name */
    private int f33552o = 0;

    interface a {
        void a(i iVar);

        i b(d dVar, boolean[] zArr);

        void c(a aVar);

        void clear();

        i getKey();
    }

    class b extends s.b {
        public b(c cVar) {
            this.f33528e = new j(this, cVar);
        }
    }

    public d() {
        this.f33543f = null;
        this.f33543f = new s.b[32];
        D();
        c cVar = new c();
        this.f33550m = cVar;
        this.f33540c = new h(cVar);
        this.f33553p = f33535r ? new b(cVar) : new s.b(cVar);
    }

    private final int C(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f33547j; i10++) {
            this.f33546i[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 >= this.f33547j * 2) {
                return i11;
            }
            if (aVar.getKey() != null) {
                this.f33546i[aVar.getKey().f33570c] = true;
            }
            i b10 = aVar.b(this, this.f33546i);
            if (b10 != null) {
                boolean[] zArr = this.f33546i;
                int i12 = b10.f33570c;
                if (zArr[i12]) {
                    return i11;
                }
                zArr[i12] = true;
            }
            if (b10 != null) {
                float f10 = Float.MAX_VALUE;
                int i13 = -1;
                for (int i14 = 0; i14 < this.f33548k; i14++) {
                    s.b bVar = this.f33543f[i14];
                    if (bVar.f33524a.f33577j != i.a.UNRESTRICTED && !bVar.f33529f && bVar.t(b10)) {
                        float f11 = bVar.f33528e.f(b10);
                        if (f11 < 0.0f) {
                            float f12 = (-bVar.f33525b) / f11;
                            if (f12 < f10) {
                                i13 = i14;
                                f10 = f12;
                            }
                        }
                    }
                }
                if (i13 > -1) {
                    s.b bVar2 = this.f33543f[i13];
                    bVar2.f33524a.f33571d = -1;
                    bVar2.y(b10);
                    i iVar = bVar2.f33524a;
                    iVar.f33571d = i13;
                    iVar.g(bVar2);
                }
            } else {
                z11 = true;
            }
        }
        return i11;
    }

    private void D() {
        int i10 = 0;
        if (f33535r) {
            while (true) {
                s.b[] bVarArr = this.f33543f;
                if (i10 >= bVarArr.length) {
                    return;
                }
                s.b bVar = bVarArr[i10];
                if (bVar != null) {
                    this.f33550m.f33530a.a(bVar);
                }
                this.f33543f[i10] = null;
                i10++;
            }
        } else {
            while (true) {
                s.b[] bVarArr2 = this.f33543f;
                if (i10 >= bVarArr2.length) {
                    return;
                }
                s.b bVar2 = bVarArr2[i10];
                if (bVar2 != null) {
                    this.f33550m.f33531b.a(bVar2);
                }
                this.f33543f[i10] = null;
                i10++;
            }
        }
    }

    private i a(i.a aVar, String str) {
        i iVar = (i) this.f33550m.f33532c.b();
        if (iVar == null) {
            iVar = new i(aVar, str);
        } else {
            iVar.d();
        }
        iVar.f(aVar, str);
        int i10 = this.f33552o;
        int i11 = f33534q;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f33534q = i12;
            this.f33551n = (i[]) Arrays.copyOf(this.f33551n, i12);
        }
        i[] iVarArr = this.f33551n;
        int i13 = this.f33552o;
        this.f33552o = i13 + 1;
        iVarArr[i13] = iVar;
        return iVar;
    }

    private final void l(s.b bVar) {
        s.b bVar2;
        f fVar;
        if (f33535r) {
            bVar2 = this.f33543f[this.f33548k];
            if (bVar2 != null) {
                fVar = this.f33550m.f33530a;
                fVar.a(bVar2);
            }
        } else {
            bVar2 = this.f33543f[this.f33548k];
            if (bVar2 != null) {
                fVar = this.f33550m.f33531b;
                fVar.a(bVar2);
            }
        }
        s.b[] bVarArr = this.f33543f;
        int i10 = this.f33548k;
        bVarArr[i10] = bVar;
        i iVar = bVar.f33524a;
        iVar.f33571d = i10;
        this.f33548k = i10 + 1;
        iVar.g(bVar);
    }

    private void n() {
        for (int i10 = 0; i10 < this.f33548k; i10++) {
            s.b bVar = this.f33543f[i10];
            bVar.f33524a.f33573f = bVar.f33525b;
        }
    }

    public static s.b s(d dVar, i iVar, i iVar2, float f10) {
        return dVar.r().j(iVar, iVar2, f10);
    }

    private int u(a aVar) {
        for (int i10 = 0; i10 < this.f33548k; i10++) {
            s.b bVar = this.f33543f[i10];
            if (bVar.f33524a.f33577j != i.a.UNRESTRICTED && bVar.f33525b < 0.0f) {
                boolean z10 = false;
                int i11 = 0;
                while (!z10) {
                    i11++;
                    float f10 = Float.MAX_VALUE;
                    int i12 = 0;
                    int i13 = -1;
                    int i14 = -1;
                    int i15 = 0;
                    while (true) {
                        if (i12 >= this.f33548k) {
                            break;
                        }
                        s.b bVar2 = this.f33543f[i12];
                        if (bVar2.f33524a.f33577j != i.a.UNRESTRICTED && !bVar2.f33529f && bVar2.f33525b < 0.0f) {
                            for (int i16 = 1; i16 < this.f33547j; i16++) {
                                i iVar = this.f33550m.f33533d[i16];
                                float f11 = bVar2.f33528e.f(iVar);
                                if (f11 > 0.0f) {
                                    for (int i17 = 0; i17 < 9; i17++) {
                                        float f12 = iVar.f33575h[i17] / f11;
                                        if ((f12 < f10 && i17 == i15) || i17 > i15) {
                                            f10 = f12;
                                            i13 = i12;
                                            i14 = i16;
                                            i15 = i17;
                                        }
                                    }
                                }
                            }
                        }
                        i12++;
                    }
                    if (i13 != -1) {
                        s.b bVar3 = this.f33543f[i13];
                        bVar3.f33524a.f33571d = -1;
                        bVar3.y(this.f33550m.f33533d[i14]);
                        i iVar2 = bVar3.f33524a;
                        iVar2.f33571d = i13;
                        iVar2.g(bVar3);
                    } else {
                        z10 = true;
                    }
                    if (i11 > this.f33547j / 2) {
                        z10 = true;
                    }
                }
                return i11;
            }
        }
        return 0;
    }

    public static e x() {
        return null;
    }

    private void z() {
        int i10 = this.f33541d * 2;
        this.f33541d = i10;
        this.f33543f = (s.b[]) Arrays.copyOf(this.f33543f, i10);
        c cVar = this.f33550m;
        cVar.f33533d = (i[]) Arrays.copyOf(cVar.f33533d, this.f33541d);
        int i11 = this.f33541d;
        this.f33546i = new boolean[i11];
        this.f33542e = i11;
        this.f33549l = i11;
    }

    public void A() {
        if (this.f33544g || this.f33545h) {
            for (int i10 = 0; i10 < this.f33548k; i10++) {
                if (this.f33543f[i10].f33529f) {
                }
            }
            n();
            return;
        }
        B(this.f33540c);
    }

    void B(a aVar) {
        u(aVar);
        C(aVar, false);
        n();
    }

    public void E() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f33550m;
            i[] iVarArr = cVar.f33533d;
            if (i10 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i10];
            if (iVar != null) {
                iVar.d();
            }
            i10++;
        }
        cVar.f33532c.c(this.f33551n, this.f33552o);
        this.f33552o = 0;
        Arrays.fill(this.f33550m.f33533d, (Object) null);
        HashMap hashMap = this.f33539b;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f33538a = 0;
        this.f33540c.clear();
        this.f33547j = 1;
        for (int i11 = 0; i11 < this.f33548k; i11++) {
            this.f33543f[i11].f33526c = false;
        }
        D();
        this.f33548k = 0;
        this.f33553p = f33535r ? new b(this.f33550m) : new s.b(this.f33550m);
    }

    public void b(t.e eVar, t.e eVar2, float f10, int i10) {
        d.b bVar = d.b.LEFT;
        i q10 = q(eVar.k(bVar));
        d.b bVar2 = d.b.TOP;
        i q11 = q(eVar.k(bVar2));
        d.b bVar3 = d.b.RIGHT;
        i q12 = q(eVar.k(bVar3));
        d.b bVar4 = d.b.BOTTOM;
        i q13 = q(eVar.k(bVar4));
        i q14 = q(eVar2.k(bVar));
        i q15 = q(eVar2.k(bVar2));
        i q16 = q(eVar2.k(bVar3));
        i q17 = q(eVar2.k(bVar4));
        s.b r10 = r();
        double d10 = f10;
        double d11 = i10;
        r10.q(q11, q13, q15, q17, (float) (Math.sin(d10) * d11));
        d(r10);
        s.b r11 = r();
        r11.q(q10, q12, q14, q16, (float) (Math.cos(d10) * d11));
        d(r11);
    }

    public void c(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11, int i12) {
        s.b r10 = r();
        r10.h(iVar, iVar2, i10, f10, iVar3, iVar4, i11);
        if (i12 != 8) {
            r10.d(this, i12);
        }
        d(r10);
    }

    public void d(s.b bVar) {
        i w10;
        if (bVar == null) {
            return;
        }
        boolean z10 = true;
        if (this.f33548k + 1 >= this.f33549l || this.f33547j + 1 >= this.f33542e) {
            z();
        }
        if (!bVar.f33529f) {
            bVar.D(this);
            if (bVar.u()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i p10 = p();
                bVar.f33524a = p10;
                l(bVar);
                this.f33553p.c(bVar);
                C(this.f33553p, true);
                if (p10.f33571d == -1) {
                    if (bVar.f33524a == p10 && (w10 = bVar.w(p10)) != null) {
                        bVar.y(w10);
                    }
                    if (!bVar.f33529f) {
                        bVar.f33524a.g(bVar);
                    }
                    this.f33548k--;
                }
            } else {
                z10 = false;
            }
            if (!bVar.s() || z10) {
                return;
            }
        }
        l(bVar);
    }

    public s.b e(i iVar, i iVar2, int i10, int i11) {
        if (i11 == 8 && iVar2.f33574g && iVar.f33571d == -1) {
            iVar.e(this, iVar2.f33573f + i10);
            return null;
        }
        s.b r10 = r();
        r10.n(iVar, iVar2, i10);
        if (i11 != 8) {
            r10.d(this, i11);
        }
        d(r10);
        return r10;
    }

    public void f(i iVar, int i10) {
        s.b r10;
        int i11 = iVar.f33571d;
        if (i11 == -1) {
            iVar.e(this, i10);
            return;
        }
        if (i11 != -1) {
            s.b bVar = this.f33543f[i11];
            if (!bVar.f33529f) {
                if (bVar.f33528e.b() == 0) {
                    bVar.f33529f = true;
                } else {
                    r10 = r();
                    r10.m(iVar, i10);
                }
            }
            bVar.f33525b = i10;
            return;
        }
        r10 = r();
        r10.i(iVar, i10);
        d(r10);
    }

    public void g(i iVar, i iVar2, int i10, boolean z10) {
        s.b r10 = r();
        i t10 = t();
        t10.f33572e = 0;
        r10.o(iVar, iVar2, t10, i10);
        d(r10);
    }

    public void h(i iVar, i iVar2, int i10, int i11) {
        s.b r10 = r();
        i t10 = t();
        t10.f33572e = 0;
        r10.o(iVar, iVar2, t10, i10);
        if (i11 != 8) {
            m(r10, (int) (r10.f33528e.f(t10) * (-1.0f)), i11);
        }
        d(r10);
    }

    public void i(i iVar, i iVar2, int i10, boolean z10) {
        s.b r10 = r();
        i t10 = t();
        t10.f33572e = 0;
        r10.p(iVar, iVar2, t10, i10);
        d(r10);
    }

    public void j(i iVar, i iVar2, int i10, int i11) {
        s.b r10 = r();
        i t10 = t();
        t10.f33572e = 0;
        r10.p(iVar, iVar2, t10, i10);
        if (i11 != 8) {
            m(r10, (int) (r10.f33528e.f(t10) * (-1.0f)), i11);
        }
        d(r10);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f10, int i10) {
        s.b r10 = r();
        r10.k(iVar, iVar2, iVar3, iVar4, f10);
        if (i10 != 8) {
            r10.d(this, i10);
        }
        d(r10);
    }

    void m(s.b bVar, int i10, int i11) {
        bVar.e(o(i11, null), i10);
    }

    public i o(int i10, String str) {
        if (this.f33547j + 1 >= this.f33542e) {
            z();
        }
        i a10 = a(i.a.ERROR, str);
        int i11 = this.f33538a + 1;
        this.f33538a = i11;
        this.f33547j++;
        a10.f33570c = i11;
        a10.f33572e = i10;
        this.f33550m.f33533d[i11] = a10;
        this.f33540c.a(a10);
        return a10;
    }

    public i p() {
        if (this.f33547j + 1 >= this.f33542e) {
            z();
        }
        i a10 = a(i.a.SLACK, null);
        int i10 = this.f33538a + 1;
        this.f33538a = i10;
        this.f33547j++;
        a10.f33570c = i10;
        this.f33550m.f33533d[i10] = a10;
        return a10;
    }

    public i q(Object obj) {
        i iVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f33547j + 1 >= this.f33542e) {
            z();
        }
        if (obj instanceof t.d) {
            t.d dVar = (t.d) obj;
            iVar = dVar.e();
            if (iVar == null) {
                dVar.l(this.f33550m);
                iVar = dVar.e();
            }
            int i10 = iVar.f33570c;
            if (i10 == -1 || i10 > this.f33538a || this.f33550m.f33533d[i10] == null) {
                if (i10 != -1) {
                    iVar.d();
                }
                int i11 = this.f33538a + 1;
                this.f33538a = i11;
                this.f33547j++;
                iVar.f33570c = i11;
                iVar.f33577j = i.a.UNRESTRICTED;
                this.f33550m.f33533d[i11] = iVar;
            }
        }
        return iVar;
    }

    public s.b r() {
        s.b bVar;
        if (f33535r) {
            bVar = (s.b) this.f33550m.f33530a.b();
            if (bVar == null) {
                bVar = new b(this.f33550m);
                f33537t++;
            }
            bVar.z();
        } else {
            bVar = (s.b) this.f33550m.f33531b.b();
            if (bVar == null) {
                bVar = new s.b(this.f33550m);
                f33536s++;
            }
            bVar.z();
        }
        i.b();
        return bVar;
    }

    public i t() {
        if (this.f33547j + 1 >= this.f33542e) {
            z();
        }
        i a10 = a(i.a.SLACK, null);
        int i10 = this.f33538a + 1;
        this.f33538a = i10;
        this.f33547j++;
        a10.f33570c = i10;
        this.f33550m.f33533d[i10] = a10;
        return a10;
    }

    public void v(e eVar) {
    }

    public c w() {
        return this.f33550m;
    }

    public int y(Object obj) {
        i e10 = ((t.d) obj).e();
        if (e10 != null) {
            return (int) (e10.f33573f + 0.5f);
        }
        return 0;
    }
}
