package androidx.collection;

/* loaded from: classes.dex */
public class d implements Cloneable {

    /* renamed from: e, reason: collision with root package name */
    private static final Object f2201e = new Object();

    /* renamed from: a, reason: collision with root package name */
    private boolean f2202a;

    /* renamed from: b, reason: collision with root package name */
    private long[] f2203b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f2204c;

    /* renamed from: d, reason: collision with root package name */
    private int f2205d;

    public d() {
        this(10);
    }

    private void e() {
        int i10 = this.f2205d;
        long[] jArr = this.f2203b;
        Object[] objArr = this.f2204c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f2201e) {
                if (i12 != i11) {
                    jArr[i11] = jArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f2202a = false;
        this.f2205d = i11;
    }

    public void a(long j10, Object obj) {
        int i10 = this.f2205d;
        if (i10 != 0 && j10 <= this.f2203b[i10 - 1]) {
            j(j10, obj);
            return;
        }
        if (this.f2202a && i10 >= this.f2203b.length) {
            e();
        }
        int i11 = this.f2205d;
        if (i11 >= this.f2203b.length) {
            int f10 = c.f(i11 + 1);
            long[] jArr = new long[f10];
            Object[] objArr = new Object[f10];
            long[] jArr2 = this.f2203b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f2204c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f2203b = jArr;
            this.f2204c = objArr;
        }
        this.f2203b[i11] = j10;
        this.f2204c[i11] = obj;
        this.f2205d = i11 + 1;
    }

    public void b() {
        int i10 = this.f2205d;
        Object[] objArr = this.f2204c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f2205d = 0;
        this.f2202a = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            d dVar = (d) super.clone();
            dVar.f2203b = (long[]) this.f2203b.clone();
            dVar.f2204c = (Object[]) this.f2204c.clone();
            return dVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public boolean d(long j10) {
        return h(j10) >= 0;
    }

    public Object f(long j10) {
        return g(j10, null);
    }

    public Object g(long j10, Object obj) {
        Object obj2;
        int b10 = c.b(this.f2203b, this.f2205d, j10);
        return (b10 < 0 || (obj2 = this.f2204c[b10]) == f2201e) ? obj : obj2;
    }

    public int h(long j10) {
        if (this.f2202a) {
            e();
        }
        return c.b(this.f2203b, this.f2205d, j10);
    }

    public long i(int i10) {
        if (this.f2202a) {
            e();
        }
        return this.f2203b[i10];
    }

    public void j(long j10, Object obj) {
        int b10 = c.b(this.f2203b, this.f2205d, j10);
        if (b10 >= 0) {
            this.f2204c[b10] = obj;
            return;
        }
        int i10 = ~b10;
        int i11 = this.f2205d;
        if (i10 < i11) {
            Object[] objArr = this.f2204c;
            if (objArr[i10] == f2201e) {
                this.f2203b[i10] = j10;
                objArr[i10] = obj;
                return;
            }
        }
        if (this.f2202a && i11 >= this.f2203b.length) {
            e();
            i10 = ~c.b(this.f2203b, this.f2205d, j10);
        }
        int i12 = this.f2205d;
        if (i12 >= this.f2203b.length) {
            int f10 = c.f(i12 + 1);
            long[] jArr = new long[f10];
            Object[] objArr2 = new Object[f10];
            long[] jArr2 = this.f2203b;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f2204c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f2203b = jArr;
            this.f2204c = objArr2;
        }
        int i13 = this.f2205d;
        if (i13 - i10 != 0) {
            long[] jArr3 = this.f2203b;
            int i14 = i10 + 1;
            System.arraycopy(jArr3, i10, jArr3, i14, i13 - i10);
            Object[] objArr4 = this.f2204c;
            System.arraycopy(objArr4, i10, objArr4, i14, this.f2205d - i10);
        }
        this.f2203b[i10] = j10;
        this.f2204c[i10] = obj;
        this.f2205d++;
    }

    public void k(long j10) {
        int b10 = c.b(this.f2203b, this.f2205d, j10);
        if (b10 >= 0) {
            Object[] objArr = this.f2204c;
            Object obj = objArr[b10];
            Object obj2 = f2201e;
            if (obj != obj2) {
                objArr[b10] = obj2;
                this.f2202a = true;
            }
        }
    }

    public void l(int i10) {
        Object[] objArr = this.f2204c;
        Object obj = objArr[i10];
        Object obj2 = f2201e;
        if (obj != obj2) {
            objArr[i10] = obj2;
            this.f2202a = true;
        }
    }

    public int m() {
        if (this.f2202a) {
            e();
        }
        return this.f2205d;
    }

    public Object n(int i10) {
        if (this.f2202a) {
            e();
        }
        return this.f2204c[i10];
    }

    public String toString() {
        if (m() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f2205d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f2205d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(i(i10));
            sb2.append('=');
            Object n10 = n(i10);
            if (n10 != this) {
                sb2.append(n10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public d(int i10) {
        this.f2202a = false;
        if (i10 == 0) {
            this.f2203b = c.f2199b;
            this.f2204c = c.f2200c;
        } else {
            int f10 = c.f(i10);
            this.f2203b = new long[f10];
            this.f2204c = new Object[f10];
        }
    }
}
