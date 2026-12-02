package k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d implements Cloneable {

    /* renamed from: h, reason: collision with root package name */
    private static final Object f13080h = new Object();

    /* renamed from: b, reason: collision with root package name */
    private boolean f13081b;

    /* renamed from: e, reason: collision with root package name */
    private long[] f13082e;

    /* renamed from: f, reason: collision with root package name */
    private Object[] f13083f;

    /* renamed from: g, reason: collision with root package name */
    private int f13084g;

    public d() {
        this(10);
    }

    private void d() {
        int i6 = this.f13084g;
        long[] jArr = this.f13082e;
        Object[] objArr = this.f13083f;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != f13080h) {
                if (i8 != i7) {
                    jArr[i7] = jArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        this.f13081b = false;
        this.f13084g = i7;
    }

    public void a(long j6, Object obj) {
        int i6 = this.f13084g;
        if (i6 != 0 && j6 <= this.f13082e[i6 - 1]) {
            i(j6, obj);
            return;
        }
        if (this.f13081b && i6 >= this.f13082e.length) {
            d();
        }
        int i7 = this.f13084g;
        if (i7 >= this.f13082e.length) {
            int f6 = c.f(i7 + 1);
            long[] jArr = new long[f6];
            Object[] objArr = new Object[f6];
            long[] jArr2 = this.f13082e;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f13083f;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f13082e = jArr;
            this.f13083f = objArr;
        }
        this.f13082e[i7] = j6;
        this.f13083f[i7] = obj;
        this.f13084g = i7 + 1;
    }

    public void b() {
        int i6 = this.f13084g;
        Object[] objArr = this.f13083f;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = null;
        }
        this.f13084g = 0;
        this.f13081b = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            d dVar = (d) super.clone();
            dVar.f13082e = (long[]) this.f13082e.clone();
            dVar.f13083f = (Object[]) this.f13083f.clone();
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
        int b7 = c.b(this.f13082e, this.f13084g, j6);
        if (b7 >= 0 && (obj2 = this.f13083f[b7]) != f13080h) {
            return obj2;
        }
        return obj;
    }

    public int g(long j6) {
        if (this.f13081b) {
            d();
        }
        return c.b(this.f13082e, this.f13084g, j6);
    }

    public long h(int i6) {
        if (this.f13081b) {
            d();
        }
        return this.f13082e[i6];
    }

    public void i(long j6, Object obj) {
        int b7 = c.b(this.f13082e, this.f13084g, j6);
        if (b7 >= 0) {
            this.f13083f[b7] = obj;
            return;
        }
        int i6 = ~b7;
        int i7 = this.f13084g;
        if (i6 < i7) {
            Object[] objArr = this.f13083f;
            if (objArr[i6] == f13080h) {
                this.f13082e[i6] = j6;
                objArr[i6] = obj;
                return;
            }
        }
        if (this.f13081b && i7 >= this.f13082e.length) {
            d();
            i6 = ~c.b(this.f13082e, this.f13084g, j6);
        }
        int i8 = this.f13084g;
        if (i8 >= this.f13082e.length) {
            int f6 = c.f(i8 + 1);
            long[] jArr = new long[f6];
            Object[] objArr2 = new Object[f6];
            long[] jArr2 = this.f13082e;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f13083f;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f13082e = jArr;
            this.f13083f = objArr2;
        }
        int i9 = this.f13084g;
        if (i9 - i6 != 0) {
            long[] jArr3 = this.f13082e;
            int i10 = i6 + 1;
            System.arraycopy(jArr3, i6, jArr3, i10, i9 - i6);
            Object[] objArr4 = this.f13083f;
            System.arraycopy(objArr4, i6, objArr4, i10, this.f13084g - i6);
        }
        this.f13082e[i6] = j6;
        this.f13083f[i6] = obj;
        this.f13084g++;
    }

    public void j(long j6) {
        int b7 = c.b(this.f13082e, this.f13084g, j6);
        if (b7 >= 0) {
            Object[] objArr = this.f13083f;
            Object obj = objArr[b7];
            Object obj2 = f13080h;
            if (obj != obj2) {
                objArr[b7] = obj2;
                this.f13081b = true;
            }
        }
    }

    public void k(int i6) {
        Object[] objArr = this.f13083f;
        Object obj = objArr[i6];
        Object obj2 = f13080h;
        if (obj != obj2) {
            objArr[i6] = obj2;
            this.f13081b = true;
        }
    }

    public int l() {
        if (this.f13081b) {
            d();
        }
        return this.f13084g;
    }

    public Object m(int i6) {
        if (this.f13081b) {
            d();
        }
        return this.f13083f[i6];
    }

    public String toString() {
        if (l() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f13084g * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f13084g; i6++) {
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
        this.f13081b = false;
        if (i6 == 0) {
            this.f13082e = c.f13078b;
            this.f13083f = c.f13079c;
        } else {
            int f6 = c.f(i6);
            this.f13082e = new long[f6];
            this.f13083f = new Object[f6];
        }
    }
}
