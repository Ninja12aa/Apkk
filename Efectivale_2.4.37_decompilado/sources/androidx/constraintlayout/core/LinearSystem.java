package androidx.constraintlayout.core;

import androidx.constraintlayout.core.f;
import java.util.Arrays;
import java.util.HashMap;
import n.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class LinearSystem {

    /* renamed from: r, reason: collision with root package name */
    public static boolean f1896r = false;

    /* renamed from: s, reason: collision with root package name */
    public static boolean f1897s = true;

    /* renamed from: t, reason: collision with root package name */
    public static boolean f1898t = true;

    /* renamed from: u, reason: collision with root package name */
    public static boolean f1899u = true;

    /* renamed from: v, reason: collision with root package name */
    public static boolean f1900v = false;

    /* renamed from: w, reason: collision with root package name */
    private static int f1901w = 1000;

    /* renamed from: x, reason: collision with root package name */
    public static long f1902x;

    /* renamed from: y, reason: collision with root package name */
    public static long f1903y;

    /* renamed from: d, reason: collision with root package name */
    private Row f1907d;

    /* renamed from: g, reason: collision with root package name */
    ArrayRow[] f1910g;

    /* renamed from: n, reason: collision with root package name */
    final b f1917n;

    /* renamed from: q, reason: collision with root package name */
    private Row f1920q;

    /* renamed from: a, reason: collision with root package name */
    public boolean f1904a = false;

    /* renamed from: b, reason: collision with root package name */
    int f1905b = 0;

    /* renamed from: c, reason: collision with root package name */
    private HashMap f1906c = null;

    /* renamed from: e, reason: collision with root package name */
    private int f1908e = 32;

    /* renamed from: f, reason: collision with root package name */
    private int f1909f = 32;

    /* renamed from: h, reason: collision with root package name */
    public boolean f1911h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1912i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean[] f1913j = new boolean[32];

    /* renamed from: k, reason: collision with root package name */
    int f1914k = 1;

    /* renamed from: l, reason: collision with root package name */
    int f1915l = 0;

    /* renamed from: m, reason: collision with root package name */
    private int f1916m = 32;

    /* renamed from: o, reason: collision with root package name */
    private f[] f1918o = new f[f1901w];

    /* renamed from: p, reason: collision with root package name */
    private int f1919p = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Row {
        void a(Row row);

        f b(LinearSystem linearSystem, boolean[] zArr);

        void c(f fVar);

        void clear();

        f getKey();

        boolean isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends ArrayRow {
        public a(b bVar) {
            this.f1894e = new g(this, bVar);
        }
    }

    public LinearSystem() {
        this.f1910g = null;
        this.f1910g = new ArrayRow[32];
        C();
        b bVar = new b();
        this.f1917n = bVar;
        this.f1907d = new e(bVar);
        if (f1900v) {
            this.f1920q = new a(bVar);
        } else {
            this.f1920q = new ArrayRow(bVar);
        }
    }

    private final int B(Row row, boolean z6) {
        for (int i6 = 0; i6 < this.f1914k; i6++) {
            this.f1913j[i6] = false;
        }
        boolean z7 = false;
        int i7 = 0;
        while (!z7) {
            i7++;
            if (i7 < this.f1914k * 2) {
                if (row.getKey() != null) {
                    this.f1913j[row.getKey().f1953f] = true;
                }
                f b7 = row.b(this, this.f1913j);
                if (b7 != null) {
                    boolean[] zArr = this.f1913j;
                    int i8 = b7.f1953f;
                    if (!zArr[i8]) {
                        zArr[i8] = true;
                    }
                }
                if (b7 != null) {
                    float f6 = Float.MAX_VALUE;
                    int i9 = -1;
                    for (int i10 = 0; i10 < this.f1915l; i10++) {
                        ArrayRow arrayRow = this.f1910g[i10];
                        if (arrayRow.f1890a.f1960m != f.a.UNRESTRICTED && !arrayRow.f1895f && arrayRow.t(b7)) {
                            float j6 = arrayRow.f1894e.j(b7);
                            if (j6 < 0.0f) {
                                float f7 = (-arrayRow.f1891b) / j6;
                                if (f7 < f6) {
                                    i9 = i10;
                                    f6 = f7;
                                }
                            }
                        }
                    }
                    if (i9 > -1) {
                        ArrayRow arrayRow2 = this.f1910g[i9];
                        arrayRow2.f1890a.f1954g = -1;
                        arrayRow2.x(b7);
                        f fVar = arrayRow2.f1890a;
                        fVar.f1954g = i9;
                        fVar.h(this, arrayRow2);
                    }
                } else {
                    z7 = true;
                }
            }
            return i7;
        }
        return i7;
    }

    private void C() {
        int i6 = 0;
        if (f1900v) {
            while (i6 < this.f1915l) {
                ArrayRow arrayRow = this.f1910g[i6];
                if (arrayRow != null) {
                    this.f1917n.f1934a.a(arrayRow);
                }
                this.f1910g[i6] = null;
                i6++;
            }
            return;
        }
        while (i6 < this.f1915l) {
            ArrayRow arrayRow2 = this.f1910g[i6];
            if (arrayRow2 != null) {
                this.f1917n.f1935b.a(arrayRow2);
            }
            this.f1910g[i6] = null;
            i6++;
        }
    }

    private f a(f.a aVar, String str) {
        f fVar = (f) this.f1917n.f1936c.b();
        if (fVar == null) {
            fVar = new f(aVar, str);
            fVar.g(aVar, str);
        } else {
            fVar.e();
            fVar.g(aVar, str);
        }
        int i6 = this.f1919p;
        int i7 = f1901w;
        if (i6 >= i7) {
            int i8 = i7 * 2;
            f1901w = i8;
            this.f1918o = (f[]) Arrays.copyOf(this.f1918o, i8);
        }
        f[] fVarArr = this.f1918o;
        int i9 = this.f1919p;
        this.f1919p = i9 + 1;
        fVarArr[i9] = fVar;
        return fVar;
    }

    private final void l(ArrayRow arrayRow) {
        int i6;
        if (f1898t && arrayRow.f1895f) {
            arrayRow.f1890a.f(this, arrayRow.f1891b);
        } else {
            ArrayRow[] arrayRowArr = this.f1910g;
            int i7 = this.f1915l;
            arrayRowArr[i7] = arrayRow;
            f fVar = arrayRow.f1890a;
            fVar.f1954g = i7;
            this.f1915l = i7 + 1;
            fVar.h(this, arrayRow);
        }
        if (f1898t && this.f1904a) {
            int i8 = 0;
            while (i8 < this.f1915l) {
                if (this.f1910g[i8] == null) {
                    System.out.println("WTF");
                }
                ArrayRow arrayRow2 = this.f1910g[i8];
                if (arrayRow2 != null && arrayRow2.f1895f) {
                    arrayRow2.f1890a.f(this, arrayRow2.f1891b);
                    if (f1900v) {
                        this.f1917n.f1934a.a(arrayRow2);
                    } else {
                        this.f1917n.f1935b.a(arrayRow2);
                    }
                    this.f1910g[i8] = null;
                    int i9 = i8 + 1;
                    int i10 = i9;
                    while (true) {
                        i6 = this.f1915l;
                        if (i9 >= i6) {
                            break;
                        }
                        ArrayRow[] arrayRowArr2 = this.f1910g;
                        int i11 = i9 - 1;
                        ArrayRow arrayRow3 = arrayRowArr2[i9];
                        arrayRowArr2[i11] = arrayRow3;
                        f fVar2 = arrayRow3.f1890a;
                        if (fVar2.f1954g == i9) {
                            fVar2.f1954g = i11;
                        }
                        i10 = i9;
                        i9++;
                    }
                    if (i10 < i6) {
                        this.f1910g[i10] = null;
                    }
                    this.f1915l = i6 - 1;
                    i8--;
                }
                i8++;
            }
            this.f1904a = false;
        }
    }

    private void n() {
        for (int i6 = 0; i6 < this.f1915l; i6++) {
            ArrayRow arrayRow = this.f1910g[i6];
            arrayRow.f1890a.f1956i = arrayRow.f1891b;
        }
    }

    public static ArrayRow s(LinearSystem linearSystem, f fVar, f fVar2, float f6) {
        return linearSystem.r().j(fVar, fVar2, f6);
    }

    private int u(Row row) {
        float f6;
        float f7;
        for (int i6 = 0; i6 < this.f1915l; i6++) {
            ArrayRow arrayRow = this.f1910g[i6];
            if (arrayRow.f1890a.f1960m != f.a.UNRESTRICTED) {
                float f8 = 0.0f;
                if (arrayRow.f1891b < 0.0f) {
                    boolean z6 = false;
                    int i7 = 0;
                    while (!z6) {
                        i7++;
                        float f9 = Float.MAX_VALUE;
                        int i8 = 0;
                        int i9 = -1;
                        int i10 = -1;
                        int i11 = 0;
                        while (true) {
                            if (i8 >= this.f1915l) {
                                break;
                            }
                            ArrayRow arrayRow2 = this.f1910g[i8];
                            if (arrayRow2.f1890a.f1960m != f.a.UNRESTRICTED && !arrayRow2.f1895f && arrayRow2.f1891b < f8) {
                                if (f1899u) {
                                    int a7 = arrayRow2.f1894e.a();
                                    int i12 = 0;
                                    while (i12 < a7) {
                                        f e6 = arrayRow2.f1894e.e(i12);
                                        float j6 = arrayRow2.f1894e.j(e6);
                                        if (j6 <= f8) {
                                            f7 = f8;
                                        } else {
                                            f7 = f8;
                                            for (int i13 = 0; i13 < 9; i13++) {
                                                float f10 = e6.f1958k[i13] / j6;
                                                if ((f10 < f9 && i13 == i11) || i13 > i11) {
                                                    i11 = i13;
                                                    i10 = e6.f1953f;
                                                    i9 = i8;
                                                    f9 = f10;
                                                }
                                            }
                                        }
                                        i12++;
                                        f8 = f7;
                                    }
                                } else {
                                    f6 = f8;
                                    for (int i14 = 1; i14 < this.f1914k; i14++) {
                                        f fVar = this.f1917n.f1937d[i14];
                                        float j7 = arrayRow2.f1894e.j(fVar);
                                        if (j7 > f6) {
                                            for (int i15 = 0; i15 < 9; i15++) {
                                                float f11 = fVar.f1958k[i15] / j7;
                                                if ((f11 < f9 && i15 == i11) || i15 > i11) {
                                                    i11 = i15;
                                                    i9 = i8;
                                                    i10 = i14;
                                                    f9 = f11;
                                                }
                                            }
                                        }
                                    }
                                    i8++;
                                    f8 = f6;
                                }
                            }
                            f6 = f8;
                            i8++;
                            f8 = f6;
                        }
                        float f12 = f8;
                        if (i9 != -1) {
                            ArrayRow arrayRow3 = this.f1910g[i9];
                            arrayRow3.f1890a.f1954g = -1;
                            arrayRow3.x(this.f1917n.f1937d[i10]);
                            f fVar2 = arrayRow3.f1890a;
                            fVar2.f1954g = i9;
                            fVar2.h(this, arrayRow3);
                        } else {
                            z6 = true;
                        }
                        if (i7 > this.f1914k / 2) {
                            z6 = true;
                        }
                        f8 = f12;
                    }
                    return i7;
                }
            }
        }
        return 0;
    }

    public static c w() {
        return null;
    }

    private void y() {
        int i6 = this.f1908e * 2;
        this.f1908e = i6;
        this.f1910g = (ArrayRow[]) Arrays.copyOf(this.f1910g, i6);
        b bVar = this.f1917n;
        bVar.f1937d = (f[]) Arrays.copyOf(bVar.f1937d, this.f1908e);
        int i7 = this.f1908e;
        this.f1913j = new boolean[i7];
        this.f1909f = i7;
        this.f1916m = i7;
    }

    void A(Row row) {
        u(row);
        B(row, false);
        n();
    }

    public void D() {
        b bVar;
        int i6 = 0;
        while (true) {
            bVar = this.f1917n;
            f[] fVarArr = bVar.f1937d;
            if (i6 >= fVarArr.length) {
                break;
            }
            f fVar = fVarArr[i6];
            if (fVar != null) {
                fVar.e();
            }
            i6++;
        }
        bVar.f1936c.c(this.f1918o, this.f1919p);
        this.f1919p = 0;
        Arrays.fill(this.f1917n.f1937d, (Object) null);
        HashMap hashMap = this.f1906c;
        if (hashMap != null) {
            hashMap.clear();
        }
        this.f1905b = 0;
        this.f1907d.clear();
        this.f1914k = 1;
        for (int i7 = 0; i7 < this.f1915l; i7++) {
            ArrayRow arrayRow = this.f1910g[i7];
            if (arrayRow != null) {
                arrayRow.f1892c = false;
            }
        }
        C();
        this.f1915l = 0;
        if (f1900v) {
            this.f1920q = new a(this.f1917n);
        } else {
            this.f1920q = new ArrayRow(this.f1917n);
        }
    }

    public void b(n.e eVar, n.e eVar2, float f6, int i6) {
        d.b bVar = d.b.LEFT;
        f q6 = q(eVar.o(bVar));
        d.b bVar2 = d.b.TOP;
        f q7 = q(eVar.o(bVar2));
        d.b bVar3 = d.b.RIGHT;
        f q8 = q(eVar.o(bVar3));
        d.b bVar4 = d.b.BOTTOM;
        f q9 = q(eVar.o(bVar4));
        f q10 = q(eVar2.o(bVar));
        f q11 = q(eVar2.o(bVar2));
        f q12 = q(eVar2.o(bVar3));
        f q13 = q(eVar2.o(bVar4));
        ArrayRow r6 = r();
        double d6 = f6;
        double d7 = i6;
        r6.q(q7, q9, q11, q13, (float) (Math.sin(d6) * d7));
        d(r6);
        ArrayRow r7 = r();
        r7.q(q6, q8, q10, q12, (float) (Math.cos(d6) * d7));
        d(r7);
    }

    public void c(f fVar, f fVar2, int i6, float f6, f fVar3, f fVar4, int i7, int i8) {
        ArrayRow r6 = r();
        r6.h(fVar, fVar2, i6, f6, fVar3, fVar4, i7);
        if (i8 != 8) {
            r6.d(this, i8);
        }
        d(r6);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(ArrayRow arrayRow) {
        f v6;
        if (arrayRow != null) {
            boolean z6 = true;
            if (this.f1915l + 1 >= this.f1916m || this.f1914k + 1 >= this.f1909f) {
                y();
            }
            boolean z7 = false;
            if (!arrayRow.f1895f) {
                arrayRow.D(this);
                if (!arrayRow.isEmpty()) {
                    arrayRow.r();
                    if (arrayRow.f(this)) {
                        f p6 = p();
                        arrayRow.f1890a = p6;
                        int i6 = this.f1915l;
                        l(arrayRow);
                        if (this.f1915l == i6 + 1) {
                            this.f1920q.a(arrayRow);
                            B(this.f1920q, true);
                            if (p6.f1954g == -1) {
                                if (arrayRow.f1890a == p6 && (v6 = arrayRow.v(p6)) != null) {
                                    arrayRow.x(v6);
                                }
                                if (!arrayRow.f1895f) {
                                    arrayRow.f1890a.h(this, arrayRow);
                                }
                                if (f1900v) {
                                    this.f1917n.f1934a.a(arrayRow);
                                } else {
                                    this.f1917n.f1935b.a(arrayRow);
                                }
                                this.f1915l--;
                            }
                            if (!arrayRow.s()) {
                                z7 = z6;
                            } else {
                                return;
                            }
                        }
                    }
                    z6 = false;
                    if (!arrayRow.s()) {
                    }
                } else {
                    return;
                }
            }
            if (!z7) {
                l(arrayRow);
            }
        }
    }

    public ArrayRow e(f fVar, f fVar2, int i6, int i7) {
        if (f1897s && i7 == 8 && fVar2.f1957j && fVar.f1954g == -1) {
            fVar.f(this, fVar2.f1956i + i6);
            return null;
        }
        ArrayRow r6 = r();
        r6.n(fVar, fVar2, i6);
        if (i7 != 8) {
            r6.d(this, i7);
        }
        d(r6);
        return r6;
    }

    public void f(f fVar, int i6) {
        if (f1897s && fVar.f1954g == -1) {
            float f6 = i6;
            fVar.f(this, f6);
            for (int i7 = 0; i7 < this.f1905b + 1; i7++) {
                f fVar2 = this.f1917n.f1937d[i7];
                if (fVar2 != null && fVar2.f1964q && fVar2.f1965r == fVar.f1953f) {
                    fVar2.f(this, fVar2.f1966s + f6);
                }
            }
            return;
        }
        int i8 = fVar.f1954g;
        if (i8 != -1) {
            ArrayRow arrayRow = this.f1910g[i8];
            if (arrayRow.f1895f) {
                arrayRow.f1891b = i6;
                return;
            }
            if (arrayRow.f1894e.a() == 0) {
                arrayRow.f1895f = true;
                arrayRow.f1891b = i6;
                return;
            } else {
                ArrayRow r6 = r();
                r6.m(fVar, i6);
                d(r6);
                return;
            }
        }
        ArrayRow r7 = r();
        r7.i(fVar, i6);
        d(r7);
    }

    public void g(f fVar, f fVar2, int i6, boolean z6) {
        ArrayRow r6 = r();
        f t6 = t();
        t6.f1955h = 0;
        r6.o(fVar, fVar2, t6, i6);
        d(r6);
    }

    public void h(f fVar, f fVar2, int i6, int i7) {
        ArrayRow r6 = r();
        f t6 = t();
        t6.f1955h = 0;
        r6.o(fVar, fVar2, t6, i6);
        if (i7 != 8) {
            m(r6, (int) (r6.f1894e.j(t6) * (-1.0f)), i7);
        }
        d(r6);
    }

    public void i(f fVar, f fVar2, int i6, boolean z6) {
        ArrayRow r6 = r();
        f t6 = t();
        t6.f1955h = 0;
        r6.p(fVar, fVar2, t6, i6);
        d(r6);
    }

    public void j(f fVar, f fVar2, int i6, int i7) {
        ArrayRow r6 = r();
        f t6 = t();
        t6.f1955h = 0;
        r6.p(fVar, fVar2, t6, i6);
        if (i7 != 8) {
            m(r6, (int) (r6.f1894e.j(t6) * (-1.0f)), i7);
        }
        d(r6);
    }

    public void k(f fVar, f fVar2, f fVar3, f fVar4, float f6, int i6) {
        ArrayRow r6 = r();
        r6.k(fVar, fVar2, fVar3, fVar4, f6);
        if (i6 != 8) {
            r6.d(this, i6);
        }
        d(r6);
    }

    void m(ArrayRow arrayRow, int i6, int i7) {
        arrayRow.e(o(i7, null), i6);
    }

    public f o(int i6, String str) {
        if (this.f1914k + 1 >= this.f1909f) {
            y();
        }
        f a7 = a(f.a.ERROR, str);
        int i7 = this.f1905b + 1;
        this.f1905b = i7;
        this.f1914k++;
        a7.f1953f = i7;
        a7.f1955h = i6;
        this.f1917n.f1937d[i7] = a7;
        this.f1907d.c(a7);
        return a7;
    }

    public f p() {
        if (this.f1914k + 1 >= this.f1909f) {
            y();
        }
        f a7 = a(f.a.SLACK, null);
        int i6 = this.f1905b + 1;
        this.f1905b = i6;
        this.f1914k++;
        a7.f1953f = i6;
        this.f1917n.f1937d[i6] = a7;
        return a7;
    }

    public f q(Object obj) {
        f fVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f1914k + 1 >= this.f1909f) {
            y();
        }
        if (obj instanceof n.d) {
            n.d dVar = (n.d) obj;
            fVar = dVar.i();
            if (fVar == null) {
                dVar.s(this.f1917n);
                fVar = dVar.i();
            }
            int i6 = fVar.f1953f;
            if (i6 != -1 && i6 <= this.f1905b && this.f1917n.f1937d[i6] != null) {
                return fVar;
            }
            if (i6 != -1) {
                fVar.e();
            }
            int i7 = this.f1905b + 1;
            this.f1905b = i7;
            this.f1914k++;
            fVar.f1953f = i7;
            fVar.f1960m = f.a.UNRESTRICTED;
            this.f1917n.f1937d[i7] = fVar;
        }
        return fVar;
    }

    public ArrayRow r() {
        ArrayRow arrayRow;
        if (f1900v) {
            arrayRow = (ArrayRow) this.f1917n.f1934a.b();
            if (arrayRow == null) {
                arrayRow = new a(this.f1917n);
                f1903y++;
            } else {
                arrayRow.y();
            }
        } else {
            arrayRow = (ArrayRow) this.f1917n.f1935b.b();
            if (arrayRow == null) {
                arrayRow = new ArrayRow(this.f1917n);
                f1902x++;
            } else {
                arrayRow.y();
            }
        }
        f.c();
        return arrayRow;
    }

    public f t() {
        if (this.f1914k + 1 >= this.f1909f) {
            y();
        }
        f a7 = a(f.a.SLACK, null);
        int i6 = this.f1905b + 1;
        this.f1905b = i6;
        this.f1914k++;
        a7.f1953f = i6;
        this.f1917n.f1937d[i6] = a7;
        return a7;
    }

    public b v() {
        return this.f1917n;
    }

    public int x(Object obj) {
        f i6 = ((n.d) obj).i();
        if (i6 != null) {
            return (int) (i6.f1956i + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (this.f1907d.isEmpty()) {
            n();
            return;
        }
        if (!this.f1911h && !this.f1912i) {
            A(this.f1907d);
            return;
        }
        for (int i6 = 0; i6 < this.f1915l; i6++) {
            if (!this.f1910g[i6].f1895f) {
                A(this.f1907d);
                return;
            }
        }
        n();
    }
}
