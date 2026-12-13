package H1;

import C0.C0010c;
import a1.C0355g;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v0.C1342E;
import y0.AbstractC1506a;
import y0.C1521p;
import y0.C1526u;

/* loaded from: classes.dex */
public final class F implements a1.q {

    /* renamed from: a, reason: collision with root package name */
    public final int f2524a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2525b;

    /* renamed from: c, reason: collision with root package name */
    public final List f2526c;

    /* renamed from: d, reason: collision with root package name */
    public final C1521p f2527d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseIntArray f2528e;

    /* renamed from: f, reason: collision with root package name */
    public final C0048f f2529f;

    /* renamed from: g, reason: collision with root package name */
    public final x1.j f2530g;

    /* renamed from: h, reason: collision with root package name */
    public final SparseArray f2531h;

    /* renamed from: i, reason: collision with root package name */
    public final SparseBooleanArray f2532i;

    /* renamed from: j, reason: collision with root package name */
    public final SparseBooleanArray f2533j;

    /* renamed from: k, reason: collision with root package name */
    public final z f2534k;
    public y l;
    public a1.s m;

    /* renamed from: n, reason: collision with root package name */
    public int f2535n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f2536o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2537p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2538q;

    /* renamed from: r, reason: collision with root package name */
    public I f2539r;

    /* renamed from: s, reason: collision with root package name */
    public int f2540s;

    /* renamed from: t, reason: collision with root package name */
    public int f2541t;

    public F(int i9, int i10, x1.j jVar, C1526u c1526u, C0048f c0048f) {
        this.f2529f = c0048f;
        this.f2524a = i9;
        this.f2525b = i10;
        this.f2530g = jVar;
        if (i9 == 1 || i9 == 2) {
            this.f2526c = Collections.singletonList(c1526u);
        } else {
            ArrayList arrayList = new ArrayList();
            this.f2526c = arrayList;
            arrayList.add(c1526u);
        }
        this.f2527d = new C1521p(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f2532i = sparseBooleanArray;
        this.f2533j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f2531h = sparseArray;
        this.f2528e = new SparseIntArray();
        this.f2534k = new z(1);
        this.m = a1.s.f8383k;
        this.f2541t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i11 = 0; i11 < size; i11++) {
            sparseArray.put(sparseArray2.keyAt(i11), (I) sparseArray2.valueAt(i11));
        }
        sparseArray.put(0, new D(new A0.l(this)));
        this.f2539r = null;
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        y yVar;
        long j11;
        AbstractC1506a.i(this.f2524a != 2);
        List list = this.f2526c;
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            C1526u c1526u = (C1526u) list.get(i9);
            synchronized (c1526u) {
                j11 = c1526u.f17728b;
            }
            boolean z8 = j11 == -9223372036854775807L;
            if (!z8) {
                long d4 = c1526u.d();
                z8 = (d4 == -9223372036854775807L || d4 == 0 || d4 == j10) ? false : true;
            }
            if (z8) {
                c1526u.f(j10);
            }
        }
        if (j10 != 0 && (yVar = this.l) != null) {
            yVar.d(j10);
        }
        this.f2527d.G(0);
        this.f2528e.clear();
        int i10 = 0;
        while (true) {
            SparseArray sparseArray = this.f2531h;
            if (i10 >= sparseArray.size()) {
                this.f2540s = 0;
                return;
            } else {
                ((I) sparseArray.valueAt(i10)).a();
                i10++;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a1.q
    public final int d(a1.r rVar, a1.u uVar) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        long j9;
        long j10;
        long j11 = ((a1.n) rVar).f8367c;
        int i14 = this.f2524a;
        boolean z8 = i14 == 2;
        if (this.f2536o) {
            z zVar = this.f2534k;
            if (j11 != -1 && !z8 && !zVar.f2810d) {
                int i15 = this.f2541t;
                if (i15 <= 0) {
                    zVar.a((a1.n) rVar);
                    return 0;
                }
                boolean z9 = zVar.f2812f;
                C1521p c1521p = zVar.f2809c;
                if (z9) {
                    if (zVar.f2814h == -9223372036854775807L) {
                        zVar.a((a1.n) rVar);
                        return 0;
                    }
                    if (zVar.f2811e) {
                        long j12 = zVar.f2813g;
                        if (j12 == -9223372036854775807L) {
                            zVar.a((a1.n) rVar);
                            return 0;
                        }
                        C1526u c1526u = zVar.f2808b;
                        zVar.f2815i = c1526u.c(zVar.f2814h) - c1526u.b(j12);
                        zVar.a((a1.n) rVar);
                        return 0;
                    }
                    a1.n nVar = (a1.n) rVar;
                    int min = (int) Math.min(112800, nVar.f8367c);
                    long j13 = 0;
                    if (nVar.f8368d != j13) {
                        uVar.f8384a = j13;
                        return 1;
                    }
                    c1521p.G(min);
                    nVar.f8370f = 0;
                    nVar.t(c1521p.f17717a, 0, min, false);
                    int i16 = c1521p.f17718b;
                    int i17 = c1521p.f17719c;
                    while (true) {
                        if (i16 >= i17) {
                            j9 = -9223372036854775807L;
                            break;
                        }
                        if (c1521p.f17717a[i16] == 71) {
                            j9 = E2.e.E(c1521p, i16, i15);
                            if (j9 != -9223372036854775807L) {
                                break;
                            }
                        }
                        i16++;
                    }
                    zVar.f2813g = j9;
                    zVar.f2811e = true;
                    return 0;
                }
                a1.n nVar2 = (a1.n) rVar;
                long j14 = nVar2.f8367c;
                int min2 = (int) Math.min(112800, j14);
                long j15 = j14 - min2;
                if (nVar2.f8368d != j15) {
                    uVar.f8384a = j15;
                    return 1;
                }
                c1521p.G(min2);
                nVar2.f8370f = 0;
                nVar2.t(c1521p.f17717a, 0, min2, false);
                int i18 = c1521p.f17718b;
                int i19 = c1521p.f17719c;
                int i20 = i19 - 188;
                while (true) {
                    if (i20 < i18) {
                        j10 = -9223372036854775807L;
                        break;
                    }
                    byte[] bArr = c1521p.f17717a;
                    int i21 = -4;
                    int i22 = 0;
                    while (true) {
                        if (i21 > 4) {
                            break;
                        }
                        int i23 = (i21 * 188) + i20;
                        if (i23 < i18 || i23 >= i19 || bArr[i23] != 71) {
                            i22 = 0;
                        } else {
                            i22++;
                            if (i22 == 5) {
                                long E8 = E2.e.E(c1521p, i20, i15);
                                if (E8 != -9223372036854775807L) {
                                    j10 = E8;
                                    break;
                                }
                            }
                        }
                        i21++;
                    }
                    i20--;
                }
                zVar.f2814h = j10;
                zVar.f2812f = true;
                return 0;
            }
            if (this.f2537p) {
                i10 = i14;
            } else {
                this.f2537p = true;
                long j16 = zVar.f2815i;
                if (j16 != -9223372036854775807L) {
                    int i24 = this.f2541t;
                    C0355g c0355g = new C0355g(0);
                    C1526u c1526u2 = zVar.f2808b;
                    D0.k kVar = new D0.k();
                    kVar.f1284a = i24;
                    kVar.f1285b = c1526u2;
                    kVar.f1286c = new C1521p();
                    i10 = i14;
                    y yVar = new y(c0355g, kVar, j16, 1 + j16, 0L, j11, 188L, 940);
                    this.l = yVar;
                    this.m.h(yVar.f2803a);
                } else {
                    i10 = i14;
                    this.m.h(new a1.v(j16));
                }
            }
            if (this.f2538q) {
                this.f2538q = false;
                a(0L, 0L);
                if (((a1.n) rVar).f8368d != 0) {
                    uVar.f8384a = 0L;
                    return 1;
                }
            }
            i9 = 1;
            y yVar2 = this.l;
            if (yVar2 != null && yVar2.f2805c != null) {
                return yVar2.b((a1.n) rVar, uVar);
            }
        } else {
            i9 = 1;
            i10 = i14;
        }
        C1521p c1521p2 = this.f2527d;
        byte[] bArr2 = c1521p2.f17717a;
        if (9400 - c1521p2.f17718b < 188) {
            int a2 = c1521p2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, c1521p2.f17718b, bArr2, 0, a2);
            }
            c1521p2.H(bArr2, a2);
        }
        while (true) {
            int a4 = c1521p2.a();
            SparseArray sparseArray = this.f2531h;
            if (a4 >= 188) {
                int i25 = c1521p2.f17718b;
                int i26 = c1521p2.f17719c;
                byte[] bArr3 = c1521p2.f17717a;
                int i27 = i25;
                while (i27 < i26 && bArr3[i27] != 71) {
                    i27++;
                }
                c1521p2.J(i27);
                int i28 = i27 + 188;
                if (i28 > i26) {
                    int i29 = (i27 - i25) + this.f2540s;
                    this.f2540s = i29;
                    i11 = i10;
                    i12 = 2;
                    if (i11 == 2 && i29 > 376) {
                        throw C1342E.a(null, "Cannot find sync byte. Most likely not a Transport Stream.");
                    }
                } else {
                    i11 = i10;
                    i12 = 2;
                    this.f2540s = 0;
                }
                int i30 = c1521p2.f17719c;
                if (i28 > i30) {
                    return 0;
                }
                int k2 = c1521p2.k();
                if ((8388608 & k2) != 0) {
                    c1521p2.J(i28);
                    return 0;
                }
                int i31 = (4194304 & k2) != 0 ? i9 : 0;
                int i32 = (2096896 & k2) >> 8;
                int i33 = (k2 & 32) != 0 ? i9 : 0;
                I i34 = (k2 & 16) != 0 ? (I) sparseArray.get(i32) : null;
                if (i34 == null) {
                    c1521p2.J(i28);
                    return 0;
                }
                if (i11 != i12) {
                    int i35 = k2 & 15;
                    SparseIntArray sparseIntArray = this.f2528e;
                    i13 = i9;
                    int i36 = sparseIntArray.get(i32, i35 - 1);
                    sparseIntArray.put(i32, i35);
                    if (i36 == i35) {
                        c1521p2.J(i28);
                        return 0;
                    }
                    if (i35 != ((i36 + 1) & 15)) {
                        i34.a();
                    }
                } else {
                    i13 = i9;
                }
                if (i33 != 0) {
                    int x8 = c1521p2.x();
                    i31 |= (c1521p2.x() & 64) != 0 ? i12 : 0;
                    c1521p2.K(x8 - 1);
                }
                boolean z10 = this.f2536o;
                if (i11 == i12 || z10 || !this.f2533j.get(i32, false)) {
                    c1521p2.I(i28);
                    i34.c(i31, c1521p2);
                    c1521p2.I(i30);
                }
                if (i11 != i12 && !z10 && this.f2536o && j11 != -1) {
                    this.f2538q = i13;
                }
                c1521p2.J(i28);
                return 0;
            }
            int i37 = c1521p2.f17719c;
            int read = ((a1.n) rVar).read(bArr2, i37, 9400 - i37);
            if (read == -1) {
                for (int i38 = 0; i38 < sparseArray.size(); i38++) {
                    I i39 = (I) sparseArray.valueAt(i38);
                    if (i39 instanceof x) {
                        x xVar = (x) i39;
                        int i40 = (!z8 || xVar.e()) ? i9 : 0;
                        if (xVar.f2794c == 3 && xVar.f2801j == -1 && ((!z8 || !(xVar.f2792a instanceof k)) && i40 != 0)) {
                            xVar.c(i9, new C1521p());
                        }
                    }
                }
                return -1;
            }
            c1521p2.I(i37 + read);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r2 = r2 + 1;
     */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(a1.r rVar) {
        byte[] bArr = this.f2527d.f17717a;
        a1.n nVar = (a1.n) rVar;
        nVar.t(bArr, 0, 940, false);
        int i9 = 0;
        while (i9 < 188) {
            for (int i10 = 0; i10 < 5; i10++) {
                if (bArr[(i10 * 188) + i9] != 71) {
                    break;
                }
            }
            nVar.k(i9, false);
            return true;
        }
        return false;
    }

    @Override // a1.q
    public final void l(a1.s sVar) {
        if ((this.f2525b & 1) == 0) {
            sVar = new C0010c(sVar, this.f2530g);
        }
        this.m = sVar;
    }

    @Override // a1.q
    public final void release() {
    }
}
