package k;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class d implements Cloneable {

    /* renamed from: h, reason: collision with root package name */
    private static final Object f13077h = new Object();

    /* renamed from: b, reason: collision with root package name */
    private boolean f13078b;

    /* renamed from: e, reason: collision with root package name */
    private long[] f13079e;

    /* renamed from: f, reason: collision with root package name */
    private Object[] f13080f;

    /* renamed from: g, reason: collision with root package name */
    private int f13081g;

    public d() {
        this(10);
    }

    private void d() {
        int i6 = this.f13081g;
        long[] jArr = this.f13079e;
        Object[] objArr = this.f13080f;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != f13077h) {
                if (i8 != i7) {
                    jArr[i7] = jArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        this.f13078b = false;
        this.f13081g = i7;
    }

    public void a(long j6, Object obj) {
        int i6 = this.f13081g;
        if (i6 != 0 && j6 <= this.f13079e[i6 - 1]) {
            i(j6, obj);
            return;
        }
        if (this.f13078b && i6 >= this.f13079e.length) {
            d();
        }
        int i7 = this.f13081g;
        if (i7 >= this.f13079e.length) {
            int f6 = c.f(i7 + 1);
            long[] jArr = new long[f6];
            Object[] objArr = new Object[f6];
            long[] jArr2 = this.f13079e;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f13080f;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f13079e = jArr;
            this.f13080f = objArr;
        }
        this.f13079e[i7] = j6;
        this.f13080f[i7] = obj;
        this.f13081g = i7 + 1;
    }

    public void b() {
        int i6 = this.f13081g;
        Object[] objArr = this.f13080f;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = null;
        }
        this.f13081g = 0;
        this.f13078b = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            d dVar = (d) super.clone();
            dVar.f13079e = (long[]) this.f13079e.clone();
            dVar.f13080f = (Object[]) this.f13080f.clone();
            return dVar;
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public Object e(long j6) {
        return f(j6, null);
    }

    public Object f(long j6, Object obj) {
        Object obj2;
        int b7 = c.b(this.f13079e, this.f13081g, j6);
        if (b7 >= 0 && (obj2 = this.f13080f[b7]) != f13077h) {
            return obj2;
        }
        return obj;
    }

    public int g(long j6) {
        if (this.f13078b) {
            d();
        }
        return c.b(this.f13079e, this.f13081g, j6);
    }

    public long h(int i6) {
        if (this.f13078b) {
            d();
        }
        return this.f13079e[i6];
    }

    public void i(long j6, Object obj) {
        int b7 = c.b(this.f13079e, this.f13081g, j6);
        if (b7 >= 0) {
            this.f13080f[b7] = obj;
            return;
        }
        int i6 = ~b7;
        int i7 = this.f13081g;
        if (i6 < i7) {
            Object[] objArr = this.f13080f;
            if (objArr[i6] == f13077h) {
                this.f13079e[i6] = j6;
                objArr[i6] = obj;
                return;
            }
        }
        if (this.f13078b && i7 >= this.f13079e.length) {
            d();
            i6 = ~c.b(this.f13079e, this.f13081g, j6);
        }
        int i8 = this.f13081g;
        if (i8 >= this.f13079e.length) {
            int f6 = c.f(i8 + 1);
            long[] jArr = new long[f6];
            Object[] objArr2 = new Object[f6];
            long[] jArr2 = this.f13079e;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f13080f;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f13079e = jArr;
            this.f13080f = objArr2;
        }
        int i9 = this.f13081g;
        if (i9 - i6 != 0) {
            long[] jArr3 = this.f13079e;
            int i10 = i6 + 1;
            System.arraycopy(jArr3, i6, jArr3, i10, i9 - i6);
            Object[] objArr4 = this.f13080f;
            System.arraycopy(objArr4, i6, objArr4, i10, this.f13081g - i6);
        }
        this.f13079e[i6] = j6;
        this.f13080f[i6] = obj;
        this.f13081g++;
    }

    public void j(long j6) {
        int b7 = c.b(this.f13079e, this.f13081g, j6);
        if (b7 >= 0) {
            Object[] objArr = this.f13080f;
            Object obj = objArr[b7];
            Object obj2 = f13077h;
            if (obj != obj2) {
                objArr[b7] = obj2;
                this.f13078b = true;
            }
        }
    }

    public void k(int i6) {
        Object[] objArr = this.f13080f;
        Object obj = objArr[i6];
        Object obj2 = f13077h;
        if (obj != obj2) {
            objArr[i6] = obj2;
            this.f13078b = true;
        }
    }

    public int l() {
        if (this.f13078b) {
            d();
        }
        return this.f13081g;
    }

    public Object m(int i6) {
        if (this.f13078b) {
            d();
        }
        return this.f13080f[i6];
    }

    public String toString() {
        if (l() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f13081g * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f13081g; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(h(i6));
            sb.append('=');
            Object m6 = m(i6);
            if (m6 != this) {
                sb.append(m6);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public d(int i6) {
        this.f13078b = false;
        if (i6 == 0) {
            this.f13079e = c.f13075b;
            this.f13080f = c.f13076c;
        } else {
            int f6 = c.f(i6);
            this.f13079e = new long[f6];
            this.f13080f = new Object[f6];
        }
    }
}
