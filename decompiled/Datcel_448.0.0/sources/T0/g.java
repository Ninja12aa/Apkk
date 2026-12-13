package T0;

import C0.Y;
import D2.p;
import F0.r;
import L0.w;
import R2.C;
import S0.B;
import S0.i0;
import S0.j0;
import S0.k0;
import S0.l0;
import W0.n;
import android.net.Uri;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v0.AbstractC1341D;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import z5.C1563d;

/* loaded from: classes.dex */
public final class g implements j0, l0, W0.i, W0.l {

    /* renamed from: A, reason: collision with root package name */
    public final i0[] f6390A;

    /* renamed from: B, reason: collision with root package name */
    public final C f6391B;

    /* renamed from: C, reason: collision with root package name */
    public e f6392C;

    /* renamed from: D, reason: collision with root package name */
    public C1372o f6393D;

    /* renamed from: E, reason: collision with root package name */
    public F0.d f6394E;

    /* renamed from: F, reason: collision with root package name */
    public long f6395F;

    /* renamed from: G, reason: collision with root package name */
    public long f6396G;

    /* renamed from: H, reason: collision with root package name */
    public int f6397H;

    /* renamed from: I, reason: collision with root package name */
    public a f6398I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6399J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f6400K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f6401L;

    /* renamed from: a, reason: collision with root package name */
    public final int f6402a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f6403b;

    /* renamed from: c, reason: collision with root package name */
    public final C1372o[] f6404c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean[] f6405d;

    /* renamed from: e, reason: collision with root package name */
    public final h f6406e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f6407f;

    /* renamed from: t, reason: collision with root package name */
    public final H0.f f6408t;

    /* renamed from: u, reason: collision with root package name */
    public final C1563d f6409u;

    /* renamed from: v, reason: collision with root package name */
    public final n f6410v;

    /* renamed from: w, reason: collision with root package name */
    public final p f6411w;

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f6412x;

    /* renamed from: y, reason: collision with root package name */
    public final List f6413y;

    /* renamed from: z, reason: collision with root package name */
    public final i0 f6414z;

    public g(int i9, int[] iArr, C1372o[] c1372oArr, h hVar, k0 k0Var, W0.e eVar, long j9, H0.j jVar, H0.f fVar, C1563d c1563d, H0.f fVar2, boolean z8) {
        this.f6402a = i9;
        int i10 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f6403b = iArr;
        this.f6404c = c1372oArr == null ? new C1372o[0] : c1372oArr;
        this.f6406e = hVar;
        this.f6407f = k0Var;
        this.f6408t = fVar2;
        this.f6409u = c1563d;
        this.f6399J = z8;
        this.f6410v = new n("ChunkSampleStream");
        this.f6411w = new p(5);
        ArrayList arrayList = new ArrayList();
        this.f6412x = arrayList;
        this.f6413y = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f6390A = new i0[length];
        this.f6405d = new boolean[length];
        int i11 = length + 1;
        int[] iArr2 = new int[i11];
        i0[] i0VarArr = new i0[i11];
        jVar.getClass();
        i0 i0Var = new i0(eVar, jVar, fVar);
        this.f6414z = i0Var;
        iArr2[0] = i9;
        i0VarArr[0] = i0Var;
        while (i10 < length) {
            i0 i0Var2 = new i0(eVar, null, null);
            this.f6390A[i10] = i0Var2;
            int i12 = i10 + 1;
            i0VarArr[i12] = i0Var2;
            iArr2[i12] = this.f6403b[i10];
            i10 = i12;
        }
        this.f6391B = new C(1, iArr2, i0VarArr);
        this.f6395F = j9;
        this.f6396G = j9;
    }

    public final void A() {
        int B8 = B(this.f6414z.q(), this.f6397H - 1);
        while (true) {
            int i9 = this.f6397H;
            if (i9 > B8) {
                return;
            }
            this.f6397H = i9 + 1;
            a aVar = (a) this.f6412x.get(i9);
            C1372o c1372o = aVar.f6379d;
            if (!c1372o.equals(this.f6393D)) {
                this.f6408t.b(this.f6402a, c1372o, aVar.f6380e, aVar.f6381f, aVar.f6382t);
            }
            this.f6393D = c1372o;
        }
    }

    public final int B(int i9, int i10) {
        ArrayList arrayList;
        do {
            i10++;
            arrayList = this.f6412x;
            if (i10 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((a) arrayList.get(i10)).e(0) <= i9);
        return i10 - 1;
    }

    public final void C(F0.d dVar) {
        this.f6394E = dVar;
        i0 i0Var = this.f6414z;
        i0Var.h();
        L5.c cVar = i0Var.f6084h;
        if (cVar != null) {
            cVar.U(i0Var.f6081e);
            i0Var.f6084h = null;
            i0Var.f6083g = null;
        }
        for (i0 i0Var2 : this.f6390A) {
            i0Var2.h();
            L5.c cVar2 = i0Var2.f6084h;
            if (cVar2 != null) {
                cVar2.U(i0Var2.f6081e);
                i0Var2.f6084h = null;
                i0Var2.f6083g = null;
            }
        }
        this.f6410v.e(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0036, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(long j9) {
        ArrayList arrayList;
        a aVar;
        boolean D8;
        this.f6396G = j9;
        int i9 = 0;
        this.f6399J = false;
        if (z()) {
            this.f6395F = j9;
            return;
        }
        int i10 = 0;
        while (true) {
            arrayList = this.f6412x;
            if (i10 >= arrayList.size()) {
                break;
            }
            aVar = (a) arrayList.get(i10);
            long j10 = aVar.f6382t;
            if (j10 == j9 && aVar.f6354x == -9223372036854775807L) {
                break;
            } else if (j10 > j9) {
                break;
            } else {
                i10++;
            }
        }
        i0 i0Var = this.f6414z;
        if (aVar != null) {
            D8 = i0Var.C(aVar.e(0));
        } else {
            long l = l();
            D8 = i0Var.D(j9, l == Long.MIN_VALUE || j9 < l);
        }
        i0[] i0VarArr = this.f6390A;
        if (D8) {
            this.f6397H = B(i0Var.q(), 0);
            int length = i0VarArr.length;
            while (i9 < length) {
                i0VarArr[i9].D(j9, true);
                i9++;
            }
            return;
        }
        this.f6395F = j9;
        this.f6401L = false;
        arrayList.clear();
        this.f6397H = 0;
        n nVar = this.f6410v;
        if (nVar.d()) {
            i0Var.h();
            int length2 = i0VarArr.length;
            while (i9 < length2) {
                i0VarArr[i9].h();
                i9++;
            }
            nVar.b();
            return;
        }
        nVar.f7224c = null;
        i0Var.B(false);
        for (i0 i0Var2 : i0VarArr) {
            i0Var2.B(false);
        }
    }

    @Override // S0.j0
    public final void a() {
        n nVar = this.f6410v;
        nVar.a();
        this.f6414z.w();
        if (nVar.d()) {
            return;
        }
        this.f6406e.a();
    }

    @Override // S0.l0
    public final boolean c() {
        return this.f6410v.d();
    }

    @Override // W0.i
    public final void d(W0.k kVar, long j9, long j10, int i9) {
        B b9;
        e eVar = (e) kVar;
        if (i9 == 0) {
            long j11 = eVar.f6376a;
            b9 = new B(eVar.f6377b);
        } else {
            long j12 = eVar.f6376a;
            Uri uri = eVar.f6384v.f3c;
            b9 = new B(j10);
        }
        B b10 = b9;
        int i10 = eVar.f6378c;
        this.f6408t.h(b10, i10, this.f6402a, eVar.f6379d, eVar.f6380e, eVar.f6381f, eVar.f6382t, eVar.f6383u, i9);
    }

    @Override // W0.l
    public final void e() {
        this.f6414z.A();
        for (i0 i0Var : this.f6390A) {
            i0Var.A();
        }
        this.f6406e.release();
        F0.d dVar = this.f6394E;
        if (dVar != null) {
            synchronized (dVar) {
                r rVar = (r) dVar.f2103A.remove(this);
                if (rVar != null) {
                    rVar.f2211a.A();
                }
            }
        }
    }

    @Override // S0.j0
    public final boolean f() {
        return !z() && this.f6414z.u(this.f6401L);
    }

    @Override // S0.j0
    public final int g(A0.l lVar, B0.g gVar, int i9) {
        if (z()) {
            return -3;
        }
        a aVar = this.f6398I;
        i0 i0Var = this.f6414z;
        if (aVar != null && aVar.e(0) <= i0Var.q()) {
            return -3;
        }
        A();
        return i0Var.z(lVar, gVar, i9, this.f6401L);
    }

    @Override // S0.j0
    public final int h(long j9) {
        if (z()) {
            return 0;
        }
        i0 i0Var = this.f6414z;
        int s5 = i0Var.s(j9, this.f6401L);
        a aVar = this.f6398I;
        if (aVar != null) {
            s5 = Math.min(s5, aVar.e(0) - i0Var.q());
        }
        i0Var.E(s5);
        A();
        return s5;
    }

    /* JADX WARN: Type inference failed for: r13v5, types: [S0.k0, java.lang.Object] */
    @Override // W0.i
    public final void i(W0.k kVar, long j9, long j10, boolean z8) {
        e eVar = (e) kVar;
        this.f6392C = null;
        this.f6398I = null;
        long j11 = eVar.f6376a;
        Uri uri = eVar.f6384v.f3c;
        B b9 = new B(j10);
        this.f6409u.getClass();
        this.f6408t.c(b9, eVar.f6378c, this.f6402a, eVar.f6379d, eVar.f6380e, eVar.f6381f, eVar.f6382t, eVar.f6383u);
        if (z8) {
            return;
        }
        if (z()) {
            this.f6414z.B(false);
            for (i0 i0Var : this.f6390A) {
                i0Var.B(false);
            }
        } else if (eVar instanceof a) {
            ArrayList arrayList = this.f6412x;
            j(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.f6395F = this.f6396G;
            }
        }
        this.f6407f.i(this);
    }

    public final a j(int i9) {
        ArrayList arrayList = this.f6412x;
        a aVar = (a) arrayList.get(i9);
        AbstractC1527v.R(arrayList, i9, arrayList.size());
        this.f6397H = Math.max(this.f6397H, arrayList.size());
        int i10 = 0;
        this.f6414z.k(aVar.e(0));
        while (true) {
            i0[] i0VarArr = this.f6390A;
            if (i10 >= i0VarArr.length) {
                return aVar;
            }
            i0 i0Var = i0VarArr[i10];
            i10++;
            i0Var.k(aVar.e(i10));
        }
    }

    @Override // S0.l0
    public final long l() {
        if (z()) {
            return this.f6395F;
        }
        if (this.f6401L) {
            return Long.MIN_VALUE;
        }
        return w().f6383u;
    }

    @Override // S0.l0
    public final boolean o(Y y8) {
        long j9;
        List list;
        if (!this.f6401L) {
            n nVar = this.f6410v;
            if (!nVar.d() && !nVar.c()) {
                boolean z8 = z();
                if (z8) {
                    list = Collections.EMPTY_LIST;
                    j9 = this.f6395F;
                } else {
                    j9 = w().f6383u;
                    list = this.f6413y;
                }
                this.f6406e.d(y8, j9, list, this.f6411w);
                p pVar = this.f6411w;
                boolean z9 = pVar.f1424b;
                e eVar = (e) pVar.f1425c;
                pVar.f1425c = null;
                pVar.f1424b = false;
                if (z9) {
                    this.f6395F = -9223372036854775807L;
                    this.f6401L = true;
                    return true;
                }
                if (eVar != null) {
                    this.f6392C = eVar;
                    boolean z10 = eVar instanceof a;
                    C c3 = this.f6391B;
                    if (z10) {
                        a aVar = (a) eVar;
                        if (z8) {
                            long j10 = this.f6395F;
                            if (aVar.f6382t < j10) {
                                this.f6414z.f6094t = j10;
                                for (i0 i0Var : this.f6390A) {
                                    i0Var.f6094t = this.f6395F;
                                }
                                if (this.f6399J) {
                                    C1372o c1372o = aVar.f6379d;
                                    this.f6400K = !AbstractC1341D.a(c1372o.f16970n, c1372o.f16969k);
                                }
                            }
                            this.f6399J = false;
                            this.f6395F = -9223372036854775807L;
                        }
                        aVar.f6356z = c3;
                        i0[] i0VarArr = (i0[]) c3.f5718c;
                        int[] iArr = new int[i0VarArr.length];
                        for (int i9 = 0; i9 < i0VarArr.length; i9++) {
                            i0 i0Var2 = i0VarArr[i9];
                            iArr[i9] = i0Var2.f6091q + i0Var2.f6090p;
                        }
                        aVar.f6353A = iArr;
                        this.f6412x.add(aVar);
                    } else if (eVar instanceof j) {
                        ((j) eVar).f6422x = c3;
                    }
                    nVar.f(eVar, this, this.f6409u.k(eVar.f6378c));
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ba  */
    /* JADX WARN: Type inference failed for: r1v4, types: [S0.k0, java.lang.Object] */
    @Override // W0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final I1.f p(W0.k kVar, long j9, long j10, IOException iOException, int i9) {
        I1.f fVar;
        boolean a2;
        e eVar = (e) kVar;
        long j11 = eVar.f6384v.f2b;
        boolean z8 = eVar instanceof a;
        ArrayList arrayList = this.f6412x;
        int size = arrayList.size() - 1;
        boolean z9 = (j11 != 0 && z8 && y(size)) ? false : true;
        Uri uri = eVar.f6384v.f3c;
        B b9 = new B(j10);
        AbstractC1527v.Y(eVar.f6382t);
        AbstractC1527v.Y(eVar.f6383u);
        w wVar = new w(iOException, i9);
        h hVar = this.f6406e;
        C1563d c1563d = this.f6409u;
        if (hVar.e(eVar, z9, wVar, c1563d)) {
            if (z9) {
                if (z8) {
                    AbstractC1506a.i(j(size) == eVar);
                    if (arrayList.isEmpty()) {
                        this.f6395F = this.f6396G;
                    }
                }
                fVar = n.f7220e;
                if (fVar == null) {
                    c1563d.getClass();
                    long m = C1563d.m(wVar);
                    fVar = m != -9223372036854775807L ? new I1.f(0, m, false) : n.f7221f;
                }
                a2 = fVar.a();
                this.f6408t.f(b9, eVar.f6378c, this.f6402a, eVar.f6379d, eVar.f6380e, eVar.f6381f, eVar.f6382t, eVar.f6383u, iOException, !a2);
                if (!a2) {
                    this.f6392C = null;
                    c1563d.getClass();
                    this.f6407f.i(this);
                }
                return fVar;
            }
            AbstractC1506a.A("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
        }
        fVar = null;
        if (fVar == null) {
        }
        a2 = fVar.a();
        this.f6408t.f(b9, eVar.f6378c, this.f6402a, eVar.f6379d, eVar.f6380e, eVar.f6381f, eVar.f6382t, eVar.f6383u, iOException, !a2);
        if (!a2) {
        }
        return fVar;
    }

    /* JADX WARN: Type inference failed for: r13v2, types: [S0.k0, java.lang.Object] */
    @Override // W0.i
    public final void r(W0.k kVar, long j9, long j10) {
        e eVar = (e) kVar;
        this.f6392C = null;
        this.f6406e.g(eVar);
        long j11 = eVar.f6376a;
        Uri uri = eVar.f6384v.f3c;
        B b9 = new B(j10);
        this.f6409u.getClass();
        this.f6408t.e(b9, eVar.f6378c, this.f6402a, eVar.f6379d, eVar.f6380e, eVar.f6381f, eVar.f6382t, eVar.f6383u);
        this.f6407f.i(this);
    }

    @Override // S0.l0
    public final long s() {
        if (this.f6401L) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.f6395F;
        }
        long j9 = this.f6396G;
        a w9 = w();
        if (!w9.d()) {
            ArrayList arrayList = this.f6412x;
            w9 = arrayList.size() > 1 ? (a) arrayList.get(arrayList.size() - 2) : null;
        }
        if (w9 != null) {
            j9 = Math.max(j9, w9.f6383u);
        }
        return Math.max(j9, this.f6414z.n());
    }

    public final void v(long j9) {
        long j10;
        if (z()) {
            return;
        }
        i0 i0Var = this.f6414z;
        int i9 = i0Var.f6091q;
        i0Var.g(j9, true);
        i0 i0Var2 = this.f6414z;
        int i10 = i0Var2.f6091q;
        if (i10 > i9) {
            synchronized (i0Var2) {
                j10 = i0Var2.f6090p == 0 ? Long.MIN_VALUE : i0Var2.f6088n[i0Var2.f6092r];
            }
            int i11 = 0;
            while (true) {
                i0[] i0VarArr = this.f6390A;
                if (i11 >= i0VarArr.length) {
                    break;
                }
                i0VarArr[i11].g(j10, this.f6405d[i11]);
                i11++;
            }
        }
        int min = Math.min(B(i10, 0), this.f6397H);
        if (min > 0) {
            AbstractC1527v.R(this.f6412x, 0, min);
            this.f6397H -= min;
        }
    }

    public final a w() {
        return (a) this.f6412x.get(r0.size() - 1);
    }

    @Override // S0.l0
    public final void x(long j9) {
        n nVar = this.f6410v;
        if (nVar.c() || z()) {
            return;
        }
        boolean d4 = nVar.d();
        h hVar = this.f6406e;
        ArrayList arrayList = this.f6412x;
        List list = this.f6413y;
        if (d4) {
            e eVar = this.f6392C;
            eVar.getClass();
            boolean z8 = eVar instanceof a;
            if (!(z8 && y(arrayList.size() - 1)) && hVar.c(j9, eVar, list)) {
                nVar.b();
                if (z8) {
                    this.f6398I = (a) eVar;
                    return;
                }
                return;
            }
            return;
        }
        int f9 = hVar.f(list, j9);
        if (f9 < arrayList.size()) {
            AbstractC1506a.i(!nVar.d());
            int size = arrayList.size();
            while (true) {
                if (f9 >= size) {
                    f9 = -1;
                    break;
                } else if (!y(f9)) {
                    break;
                } else {
                    f9++;
                }
            }
            if (f9 == -1) {
                return;
            }
            long j10 = w().f6383u;
            a j11 = j(f9);
            if (arrayList.isEmpty()) {
                this.f6395F = this.f6396G;
            }
            this.f6401L = false;
            this.f6408t.i(this.f6402a, j11.f6382t, j10);
        }
    }

    public final boolean y(int i9) {
        int q4;
        a aVar = (a) this.f6412x.get(i9);
        if (this.f6414z.q() > aVar.e(0)) {
            return true;
        }
        int i10 = 0;
        do {
            i0[] i0VarArr = this.f6390A;
            if (i10 >= i0VarArr.length) {
                return false;
            }
            q4 = i0VarArr[i10].q();
            i10++;
        } while (q4 <= aVar.e(i10));
        return true;
    }

    public final boolean z() {
        return this.f6395F != -9223372036854775807L;
    }
}
