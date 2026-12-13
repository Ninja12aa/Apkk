package S0;

import android.util.SparseArray;
import java.io.EOFException;
import java.util.Objects;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import v0.AbstractC1341D;
import v0.C1369l;
import v0.C1371n;
import v0.C1372o;
import v0.InterfaceC1365h;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public class i0 implements a1.I {

    /* renamed from: A, reason: collision with root package name */
    public C1372o f6070A;

    /* renamed from: B, reason: collision with root package name */
    public C1372o f6071B;

    /* renamed from: C, reason: collision with root package name */
    public long f6072C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f6073D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f6074E;

    /* renamed from: F, reason: collision with root package name */
    public long f6075F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f6076G;

    /* renamed from: a, reason: collision with root package name */
    public final e0 f6077a;

    /* renamed from: c, reason: collision with root package name */
    public final D0.k f6079c;

    /* renamed from: d, reason: collision with root package name */
    public final H0.j f6080d;

    /* renamed from: e, reason: collision with root package name */
    public final H0.f f6081e;

    /* renamed from: f, reason: collision with root package name */
    public h0 f6082f;

    /* renamed from: g, reason: collision with root package name */
    public C1372o f6083g;

    /* renamed from: h, reason: collision with root package name */
    public L5.c f6084h;

    /* renamed from: p, reason: collision with root package name */
    public int f6090p;

    /* renamed from: q, reason: collision with root package name */
    public int f6091q;

    /* renamed from: r, reason: collision with root package name */
    public int f6092r;

    /* renamed from: s, reason: collision with root package name */
    public int f6093s;

    /* renamed from: t, reason: collision with root package name */
    public long f6094t;

    /* renamed from: u, reason: collision with root package name */
    public long f6095u;

    /* renamed from: v, reason: collision with root package name */
    public long f6096v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f6097w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f6098x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f6099y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f6100z;

    /* renamed from: b, reason: collision with root package name */
    public final K0.g f6078b = new K0.g();

    /* renamed from: i, reason: collision with root package name */
    public int f6085i = PipesIterator.DEFAULT_QUEUE_SIZE;

    /* renamed from: j, reason: collision with root package name */
    public long[] f6086j = new long[PipesIterator.DEFAULT_QUEUE_SIZE];

    /* renamed from: k, reason: collision with root package name */
    public long[] f6087k = new long[PipesIterator.DEFAULT_QUEUE_SIZE];

    /* renamed from: n, reason: collision with root package name */
    public long[] f6088n = new long[PipesIterator.DEFAULT_QUEUE_SIZE];
    public int[] m = new int[PipesIterator.DEFAULT_QUEUE_SIZE];
    public int[] l = new int[PipesIterator.DEFAULT_QUEUE_SIZE];

    /* renamed from: o, reason: collision with root package name */
    public a1.H[] f6089o = new a1.H[PipesIterator.DEFAULT_QUEUE_SIZE];

    public i0(W0.e eVar, H0.j jVar, H0.f fVar) {
        this.f6080d = jVar;
        this.f6081e = fVar;
        this.f6077a = new e0(eVar);
        f0 f0Var = new f0(0);
        D0.k kVar = new D0.k();
        kVar.f1285b = new SparseArray();
        kVar.f1286c = f0Var;
        kVar.f1284a = -1;
        this.f6079c = kVar;
        this.f6094t = Long.MIN_VALUE;
        this.f6095u = Long.MIN_VALUE;
        this.f6096v = Long.MIN_VALUE;
        this.f6099y = true;
        this.f6098x = true;
        this.f6073D = true;
    }

    public final void A() {
        B(true);
        L5.c cVar = this.f6084h;
        if (cVar != null) {
            cVar.U(this.f6081e);
            this.f6084h = null;
            this.f6083g = null;
        }
    }

    public final void B(boolean z8) {
        D0.k kVar;
        SparseArray sparseArray;
        e0 e0Var = this.f6077a;
        e0Var.a(e0Var.f6048d);
        d0 d0Var = e0Var.f6048d;
        int i9 = 0;
        AbstractC1506a.i(((W0.a) d0Var.f6038c) == null);
        d0Var.f6036a = 0L;
        d0Var.f6037b = e0Var.f6046b;
        d0 d0Var2 = e0Var.f6048d;
        e0Var.f6049e = d0Var2;
        e0Var.f6050f = d0Var2;
        e0Var.f6051g = 0L;
        e0Var.f6045a.b();
        this.f6090p = 0;
        this.f6091q = 0;
        this.f6092r = 0;
        this.f6093s = 0;
        this.f6098x = true;
        this.f6094t = Long.MIN_VALUE;
        this.f6095u = Long.MIN_VALUE;
        this.f6096v = Long.MIN_VALUE;
        this.f6097w = false;
        while (true) {
            kVar = this.f6079c;
            sparseArray = (SparseArray) kVar.f1285b;
            if (i9 >= sparseArray.size()) {
                break;
            }
            ((f0) kVar.f1286c).accept(sparseArray.valueAt(i9));
            i9++;
        }
        kVar.f1284a = -1;
        sparseArray.clear();
        if (z8) {
            this.f6070A = null;
            this.f6071B = null;
            this.f6099y = true;
            this.f6073D = true;
        }
    }

    public final synchronized boolean C(int i9) {
        synchronized (this) {
            this.f6093s = 0;
            e0 e0Var = this.f6077a;
            e0Var.f6049e = e0Var.f6048d;
        }
        int i10 = this.f6091q;
        if (i9 >= i10 && i9 <= this.f6090p + i10) {
            this.f6094t = Long.MIN_VALUE;
            this.f6093s = i9 - i10;
            return true;
        }
        return false;
    }

    /* JADX WARN: Finally extract failed */
    public final synchronized boolean D(long j9, boolean z8) {
        Throwable th;
        i0 i0Var;
        long j10;
        int l;
        try {
            synchronized (this) {
                try {
                    try {
                        this.f6093s = 0;
                        e0 e0Var = this.f6077a;
                        e0Var.f6049e = e0Var.f6048d;
                        int r9 = r(0);
                        int i9 = this.f6093s;
                        int i10 = this.f6090p;
                        if (!(i9 != i10) || j9 < this.f6088n[r9] || (j9 > this.f6096v && !z8)) {
                            return false;
                        }
                        if (this.f6073D) {
                            l = i10 - i9;
                            int i11 = 0;
                            while (true) {
                                if (i11 < l) {
                                    try {
                                        if (this.f6088n[r9] >= j9) {
                                            l = i11;
                                            break;
                                        }
                                        r9++;
                                        if (r9 == this.f6085i) {
                                            r9 = 0;
                                        }
                                        i11++;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        throw th;
                                    }
                                } else if (!z8) {
                                    l = -1;
                                }
                            }
                            i0Var = this;
                            j10 = j9;
                        } else {
                            i0Var = this;
                            j10 = j9;
                            l = i0Var.l(r9, i10 - i9, j10, true);
                        }
                        if (l == -1) {
                            return false;
                        }
                        i0Var.f6094t = j10;
                        i0Var.f6093s += l;
                        return true;
                    } catch (Throwable th3) {
                        th = th3;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    th = th;
                    throw th;
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public final synchronized void E(int i9) {
        boolean z8;
        if (i9 >= 0) {
            try {
                if (this.f6093s + i9 <= this.f6090p) {
                    z8 = true;
                    AbstractC1506a.c(z8);
                    this.f6093s += i9;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z8 = false;
        AbstractC1506a.c(z8);
        this.f6093s += i9;
    }

    @Override // a1.I
    public final int a(InterfaceC1365h interfaceC1365h, int i9, boolean z8) {
        e0 e0Var = this.f6077a;
        int c3 = e0Var.c(i9);
        d0 d0Var = e0Var.f6050f;
        W0.a aVar = (W0.a) d0Var.f6038c;
        int read = interfaceC1365h.read(aVar.f7169a, ((int) (e0Var.f6051g - d0Var.f6036a)) + aVar.f7170b, c3);
        if (read == -1) {
            if (z8) {
                return -1;
            }
            throw new EOFException();
        }
        long j9 = e0Var.f6051g + read;
        e0Var.f6051g = j9;
        d0 d0Var2 = e0Var.f6050f;
        if (j9 == d0Var2.f6037b) {
            e0Var.f6050f = (d0) d0Var2.f6039d;
        }
        return read;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x010a, code lost:
    
        if (((S0.g0) r10.valueAt(r10.size() - 1)).f6057a.equals(r9.f6071B) == false) goto L75;
     */
    @Override // a1.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(long j9, int i9, int i10, int i11, a1.H h9) {
        H0.i iVar;
        boolean z8;
        if (this.f6100z) {
            C1372o c1372o = this.f6070A;
            AbstractC1506a.j(c1372o);
            c(c1372o);
        }
        int i12 = i9 & 1;
        boolean z9 = i12 != 0;
        if (this.f6098x) {
            if (!z9) {
                return;
            } else {
                this.f6098x = false;
            }
        }
        long j10 = j9 + this.f6075F;
        if (this.f6073D) {
            if (j10 < this.f6094t) {
                return;
            }
            if (i12 == 0) {
                if (!this.f6074E) {
                    AbstractC1506a.A("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f6071B);
                    this.f6074E = true;
                }
                i9 |= 1;
            }
        }
        if (this.f6076G) {
            if (!z9) {
                return;
            }
            synchronized (this) {
                if (this.f6090p == 0) {
                    z8 = j10 > this.f6095u;
                } else if (o() >= j10) {
                    z8 = false;
                } else {
                    j(this.f6091q + e(j10));
                    z8 = true;
                }
            }
            if (!z8) {
                return;
            } else {
                this.f6076G = false;
            }
        }
        long j11 = (this.f6077a.f6051g - i10) - i11;
        synchronized (this) {
            try {
                int i13 = this.f6090p;
                if (i13 > 0) {
                    int r9 = r(i13 - 1);
                    AbstractC1506a.c(this.f6087k[r9] + ((long) this.l[r9]) <= j11);
                }
                this.f6097w = (536870912 & i9) != 0;
                this.f6096v = Math.max(this.f6096v, j10);
                int r10 = r(this.f6090p);
                this.f6088n[r10] = j10;
                this.f6087k[r10] = j11;
                this.l[r10] = i10;
                this.m[r10] = i9;
                this.f6089o[r10] = h9;
                this.f6086j[r10] = this.f6072C;
                if (!(((SparseArray) this.f6079c.f1285b).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.f6079c.f1285b;
                }
                C1372o c1372o2 = this.f6071B;
                c1372o2.getClass();
                H0.j jVar = this.f6080d;
                if (jVar != null) {
                    jVar.getClass();
                    iVar = H0.i.f2490a;
                } else {
                    iVar = H0.i.f2490a;
                }
                D0.k kVar = this.f6079c;
                int i14 = this.f6091q + this.f6090p;
                g0 g0Var = new g0(c1372o2, iVar);
                int i15 = kVar.f1284a;
                SparseArray sparseArray2 = (SparseArray) kVar.f1285b;
                if (i15 == -1) {
                    AbstractC1506a.i(sparseArray2.size() == 0);
                    kVar.f1284a = 0;
                }
                if (sparseArray2.size() > 0) {
                    int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
                    AbstractC1506a.c(i14 >= keyAt);
                    if (keyAt == i14) {
                        ((f0) kVar.f1286c).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
                    }
                }
                sparseArray2.append(i14, g0Var);
                int i16 = this.f6090p + 1;
                this.f6090p = i16;
                int i17 = this.f6085i;
                if (i16 == i17) {
                    int i18 = i17 + PipesIterator.DEFAULT_QUEUE_SIZE;
                    long[] jArr = new long[i18];
                    long[] jArr2 = new long[i18];
                    long[] jArr3 = new long[i18];
                    int[] iArr = new int[i18];
                    int[] iArr2 = new int[i18];
                    a1.H[] hArr = new a1.H[i18];
                    int i19 = this.f6092r;
                    int i20 = i17 - i19;
                    System.arraycopy(this.f6087k, i19, jArr2, 0, i20);
                    System.arraycopy(this.f6088n, this.f6092r, jArr3, 0, i20);
                    System.arraycopy(this.m, this.f6092r, iArr, 0, i20);
                    System.arraycopy(this.l, this.f6092r, iArr2, 0, i20);
                    System.arraycopy(this.f6089o, this.f6092r, hArr, 0, i20);
                    System.arraycopy(this.f6086j, this.f6092r, jArr, 0, i20);
                    int i21 = this.f6092r;
                    System.arraycopy(this.f6087k, 0, jArr2, i20, i21);
                    System.arraycopy(this.f6088n, 0, jArr3, i20, i21);
                    System.arraycopy(this.m, 0, iArr, i20, i21);
                    System.arraycopy(this.l, 0, iArr2, i20, i21);
                    System.arraycopy(this.f6089o, 0, hArr, i20, i21);
                    System.arraycopy(this.f6086j, 0, jArr, i20, i21);
                    this.f6087k = jArr2;
                    this.f6088n = jArr3;
                    this.m = iArr;
                    this.l = iArr2;
                    this.f6089o = hArr;
                    this.f6086j = jArr;
                    this.f6092r = 0;
                    this.f6085i = i18;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a1.I
    public final void c(C1372o c1372o) {
        C1372o m = m(c1372o);
        boolean z8 = false;
        this.f6100z = false;
        this.f6070A = c1372o;
        synchronized (this) {
            try {
                this.f6099y = false;
                if (!Objects.equals(m, this.f6071B)) {
                    if (!(((SparseArray) this.f6079c.f1285b).size() == 0)) {
                        SparseArray sparseArray = (SparseArray) this.f6079c.f1285b;
                        if (((g0) sparseArray.valueAt(sparseArray.size() - 1)).f6057a.equals(m)) {
                            SparseArray sparseArray2 = (SparseArray) this.f6079c.f1285b;
                            this.f6071B = ((g0) sparseArray2.valueAt(sparseArray2.size() - 1)).f6057a;
                            boolean z9 = this.f6073D;
                            C1372o c1372o2 = this.f6071B;
                            this.f6073D = z9 & AbstractC1341D.a(c1372o2.f16970n, c1372o2.f16969k);
                            this.f6074E = false;
                            z8 = true;
                        }
                    }
                    this.f6071B = m;
                    boolean z92 = this.f6073D;
                    C1372o c1372o22 = this.f6071B;
                    this.f6073D = z92 & AbstractC1341D.a(c1372o22.f16970n, c1372o22.f16969k);
                    this.f6074E = false;
                    z8 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        h0 h0Var = this.f6082f;
        if (h0Var == null || !z8) {
            return;
        }
        h0Var.a();
    }

    @Override // a1.I
    public final void d(C1521p c1521p, int i9, int i10) {
        while (true) {
            e0 e0Var = this.f6077a;
            if (i9 <= 0) {
                e0Var.getClass();
                return;
            }
            int c3 = e0Var.c(i9);
            d0 d0Var = e0Var.f6050f;
            W0.a aVar = (W0.a) d0Var.f6038c;
            c1521p.i(aVar.f7169a, ((int) (e0Var.f6051g - d0Var.f6036a)) + aVar.f7170b, c3);
            i9 -= c3;
            long j9 = e0Var.f6051g + c3;
            e0Var.f6051g = j9;
            d0 d0Var2 = e0Var.f6050f;
            if (j9 == d0Var2.f6037b) {
                e0Var.f6050f = (d0) d0Var2.f6039d;
            }
        }
    }

    public final int e(long j9) {
        int i9 = this.f6090p;
        int r9 = r(i9 - 1);
        while (i9 > this.f6093s && this.f6088n[r9] >= j9) {
            i9--;
            r9--;
            if (r9 == -1) {
                r9 = this.f6085i - 1;
            }
        }
        return i9;
    }

    public final long f(int i9) {
        this.f6095u = Math.max(this.f6095u, p(i9));
        this.f6090p -= i9;
        int i10 = this.f6091q + i9;
        this.f6091q = i10;
        int i11 = this.f6092r + i9;
        this.f6092r = i11;
        int i12 = this.f6085i;
        if (i11 >= i12) {
            this.f6092r = i11 - i12;
        }
        int i13 = this.f6093s - i9;
        this.f6093s = i13;
        int i14 = 0;
        if (i13 < 0) {
            this.f6093s = 0;
        }
        while (true) {
            D0.k kVar = this.f6079c;
            SparseArray sparseArray = (SparseArray) kVar.f1285b;
            if (i14 >= sparseArray.size() - 1) {
                break;
            }
            int i15 = i14 + 1;
            if (i10 < sparseArray.keyAt(i15)) {
                break;
            }
            ((f0) kVar.f1286c).accept(sparseArray.valueAt(i14));
            sparseArray.removeAt(i14);
            int i16 = kVar.f1284a;
            if (i16 > 0) {
                kVar.f1284a = i16 - 1;
            }
            i14 = i15;
        }
        if (this.f6090p != 0) {
            return this.f6087k[this.f6092r];
        }
        int i17 = this.f6092r;
        if (i17 == 0) {
            i17 = this.f6085i;
        }
        return this.f6087k[i17 - 1] + this.l[r7];
    }

    public final void g(long j9, boolean z8) {
        Throwable th;
        e0 e0Var = this.f6077a;
        synchronized (this) {
            try {
                try {
                    int i9 = this.f6090p;
                    long j10 = -1;
                    if (i9 != 0) {
                        long[] jArr = this.f6088n;
                        int i10 = this.f6092r;
                        if (j9 >= jArr[i10]) {
                            if (z8) {
                                try {
                                    int i11 = this.f6093s;
                                    if (i11 != i9) {
                                        i9 = i11 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            int l = l(i10, i9, j9, false);
                            if (l != -1) {
                                j10 = f(l);
                            }
                            e0Var.b(j10);
                        }
                    }
                    e0Var.b(j10);
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        }
    }

    public final void h() {
        long f9;
        e0 e0Var = this.f6077a;
        synchronized (this) {
            int i9 = this.f6090p;
            f9 = i9 == 0 ? -1L : f(i9);
        }
        e0Var.b(f9);
    }

    public final void i(long j9) {
        if (this.f6090p == 0) {
            return;
        }
        AbstractC1506a.c(j9 > o());
        k(this.f6091q + e(j9));
    }

    public final long j(int i9) {
        int i10 = this.f6091q;
        int i11 = this.f6090p;
        int i12 = (i10 + i11) - i9;
        boolean z8 = false;
        AbstractC1506a.c(i12 >= 0 && i12 <= i11 - this.f6093s);
        int i13 = this.f6090p - i12;
        this.f6090p = i13;
        this.f6096v = Math.max(this.f6095u, p(i13));
        if (i12 == 0 && this.f6097w) {
            z8 = true;
        }
        this.f6097w = z8;
        D0.k kVar = this.f6079c;
        SparseArray sparseArray = (SparseArray) kVar.f1285b;
        for (int size = sparseArray.size() - 1; size >= 0 && i9 < sparseArray.keyAt(size); size--) {
            ((f0) kVar.f1286c).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        kVar.f1284a = sparseArray.size() > 0 ? Math.min(kVar.f1284a, sparseArray.size() - 1) : -1;
        int i14 = this.f6090p;
        if (i14 == 0) {
            return 0L;
        }
        return this.f6087k[r(i14 - 1)] + this.l[r9];
    }

    public final void k(int i9) {
        long j9 = j(i9);
        e0 e0Var = this.f6077a;
        AbstractC1506a.c(j9 <= e0Var.f6051g);
        e0Var.f6051g = j9;
        int i10 = e0Var.f6046b;
        if (j9 != 0) {
            d0 d0Var = e0Var.f6048d;
            if (j9 != d0Var.f6036a) {
                while (e0Var.f6051g > d0Var.f6037b) {
                    d0Var = (d0) d0Var.f6039d;
                }
                d0 d0Var2 = (d0) d0Var.f6039d;
                d0Var2.getClass();
                e0Var.a(d0Var2);
                d0 d0Var3 = new d0(i10, d0Var.f6037b);
                d0Var.f6039d = d0Var3;
                if (e0Var.f6051g == d0Var.f6037b) {
                    d0Var = d0Var3;
                }
                e0Var.f6050f = d0Var;
                if (e0Var.f6049e == d0Var2) {
                    e0Var.f6049e = d0Var3;
                    return;
                }
                return;
            }
        }
        e0Var.a(e0Var.f6048d);
        d0 d0Var4 = new d0(i10, e0Var.f6051g);
        e0Var.f6048d = d0Var4;
        e0Var.f6049e = d0Var4;
        e0Var.f6050f = d0Var4;
    }

    public final int l(int i9, int i10, long j9, boolean z8) {
        int i11 = -1;
        for (int i12 = 0; i12 < i10; i12++) {
            long j10 = this.f6088n[i9];
            if (j10 > j9) {
                break;
            }
            if (!z8 || (this.m[i9] & 1) != 0) {
                if (j10 == j9) {
                    return i12;
                }
                i11 = i12;
            }
            i9++;
            if (i9 == this.f6085i) {
                i9 = 0;
            }
        }
        return i11;
    }

    public C1372o m(C1372o c1372o) {
        if (this.f6075F == 0 || c1372o.f16975s == Long.MAX_VALUE) {
            return c1372o;
        }
        C1371n a2 = c1372o.a();
        a2.f16935r = c1372o.f16975s + this.f6075F;
        return new C1372o(a2);
    }

    public final synchronized long n() {
        return this.f6096v;
    }

    public final synchronized long o() {
        return Math.max(this.f6095u, p(this.f6093s));
    }

    public final long p(int i9) {
        long j9 = Long.MIN_VALUE;
        if (i9 == 0) {
            return Long.MIN_VALUE;
        }
        int r9 = r(i9 - 1);
        for (int i10 = 0; i10 < i9; i10++) {
            j9 = Math.max(j9, this.f6088n[r9]);
            if ((this.m[r9] & 1) != 0) {
                return j9;
            }
            r9--;
            if (r9 == -1) {
                r9 = this.f6085i - 1;
            }
        }
        return j9;
    }

    public final int q() {
        return this.f6091q + this.f6093s;
    }

    public final int r(int i9) {
        int i10 = this.f6092r + i9;
        int i11 = this.f6085i;
        return i10 < i11 ? i10 : i10 - i11;
    }

    public final synchronized int s(long j9, boolean z8) {
        try {
            try {
                int r9 = r(this.f6093s);
                int i9 = this.f6093s;
                int i10 = this.f6090p;
                if (!(i9 != i10) || j9 < this.f6088n[r9]) {
                    return 0;
                }
                if (j9 > this.f6096v && z8) {
                    return i10 - i9;
                }
                int l = l(r9, i10 - i9, j9, true);
                if (l == -1) {
                    return 0;
                }
                return l;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final synchronized C1372o t() {
        return this.f6099y ? null : this.f6071B;
    }

    public final synchronized boolean u(boolean z8) {
        C1372o c1372o;
        boolean z9 = false;
        if (this.f6093s != this.f6090p) {
            if (((g0) this.f6079c.i(q())).f6057a != this.f6083g) {
                return true;
            }
            return v(r(this.f6093s));
        }
        if (z8 || this.f6097w || ((c1372o = this.f6071B) != null && c1372o != this.f6083g)) {
            z9 = true;
        }
        return z9;
    }

    public final boolean v(int i9) {
        L5.c cVar = this.f6084h;
        if (cVar == null || cVar.M() == 4) {
            return true;
        }
        if ((this.m[i9] & 1073741824) != 0) {
            return false;
        }
        this.f6084h.getClass();
        return false;
    }

    public final void w() {
        L5.c cVar = this.f6084h;
        if (cVar == null || cVar.M() != 1) {
            return;
        }
        H0.d K8 = this.f6084h.K();
        K8.getClass();
        throw K8;
    }

    public final void x(C1372o c1372o, A0.l lVar) {
        C1372o c1372o2;
        C1372o c1372o3 = this.f6083g;
        boolean z8 = c1372o3 == null;
        C1369l c1369l = c1372o3 == null ? null : c1372o3.f16974r;
        this.f6083g = c1372o;
        C1369l c1369l2 = c1372o.f16974r;
        H0.j jVar = this.f6080d;
        if (jVar != null) {
            int c3 = jVar.c(c1372o);
            C1371n a2 = c1372o.a();
            a2.f16919N = c3;
            c1372o2 = new C1372o(a2);
        } else {
            c1372o2 = c1372o;
        }
        lVar.f51c = c1372o2;
        lVar.f50b = this.f6084h;
        if (jVar == null) {
            return;
        }
        if (z8 || !Objects.equals(c1369l, c1369l2)) {
            L5.c cVar = this.f6084h;
            H0.f fVar = this.f6081e;
            L5.c b9 = jVar.b(fVar, c1372o);
            this.f6084h = b9;
            lVar.f50b = b9;
            if (cVar != null) {
                cVar.U(fVar);
            }
        }
    }

    public final synchronized long y() {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.f6093s != this.f6090p ? this.f6086j[r(this.f6093s)] : this.f6072C;
    }

    public final int z(A0.l lVar, B0.g gVar, int i9, boolean z8) {
        int i10;
        boolean z9 = (i9 & 2) != 0;
        K0.g gVar2 = this.f6078b;
        synchronized (this) {
            try {
                gVar.f254f = false;
                i10 = -3;
                if (this.f6093s != this.f6090p) {
                    C1372o c1372o = ((g0) this.f6079c.i(q())).f6057a;
                    if (!z9 && c1372o == this.f6083g) {
                        int r9 = r(this.f6093s);
                        if (v(r9)) {
                            gVar.f240b = this.m[r9];
                            if (this.f6093s == this.f6090p - 1 && (z8 || this.f6097w)) {
                                gVar.i(536870912);
                            }
                            gVar.f255t = this.f6088n[r9];
                            gVar2.f4035a = this.l[r9];
                            gVar2.f4036b = this.f6087k[r9];
                            gVar2.f4037c = this.f6089o[r9];
                            i10 = -4;
                        } else {
                            gVar.f254f = true;
                        }
                    }
                    x(c1372o, lVar);
                    i10 = -5;
                } else {
                    if (!z8 && !this.f6097w) {
                        C1372o c1372o2 = this.f6071B;
                        if (c1372o2 == null || (!z9 && c1372o2 == this.f6083g)) {
                        }
                        x(c1372o2, lVar);
                        i10 = -5;
                    }
                    gVar.f240b = 4;
                    gVar.f255t = Long.MIN_VALUE;
                    i10 = -4;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i10 == -4 && !gVar.p(4)) {
            boolean z10 = (i9 & 1) != 0;
            if ((i9 & 4) == 0) {
                if (z10) {
                    e0 e0Var = this.f6077a;
                    e0.f(e0Var.f6049e, gVar, this.f6078b, e0Var.f6047c);
                } else {
                    e0 e0Var2 = this.f6077a;
                    e0Var2.f6049e = e0.f(e0Var2.f6049e, gVar, this.f6078b, e0Var2.f6047c);
                }
            }
            if (!z10) {
                this.f6093s++;
            }
        }
        return i10;
    }
}
