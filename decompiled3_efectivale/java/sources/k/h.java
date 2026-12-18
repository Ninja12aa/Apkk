package k;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class h implements Cloneable {

    /* renamed from: h, reason: collision with root package name */
    private static final Object f13112h = new Object();

    /* renamed from: b, reason: collision with root package name */
    private boolean f13113b;

    /* renamed from: e, reason: collision with root package name */
    private int[] f13114e;

    /* renamed from: f, reason: collision with root package name */
    private Object[] f13115f;

    /* renamed from: g, reason: collision with root package name */
    private int f13116g;

    public h() {
        this(10);
    }

    private void d() {
        int i6 = this.f13116g;
        int[] iArr = this.f13114e;
        Object[] objArr = this.f13115f;
        int i7 = 0;
        for (int i8 = 0; i8 < i6; i8++) {
            Object obj = objArr[i8];
            if (obj != f13112h) {
                if (i8 != i7) {
                    iArr[i7] = iArr[i8];
                    objArr[i7] = obj;
                    objArr[i8] = null;
                }
                i7++;
            }
        }
        this.f13113b = false;
        this.f13116g = i7;
    }

    public void a(int i6, Object obj) {
        int i7 = this.f13116g;
        if (i7 != 0 && i6 <= this.f13114e[i7 - 1]) {
            i(i6, obj);
            return;
        }
        if (this.f13113b && i7 >= this.f13114e.length) {
            d();
        }
        int i8 = this.f13116g;
        if (i8 >= this.f13114e.length) {
            int e6 = c.e(i8 + 1);
            int[] iArr = new int[e6];
            Object[] objArr = new Object[e6];
            int[] iArr2 = this.f13114e;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f13115f;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f13114e = iArr;
            this.f13115f = objArr;
        }
        this.f13114e[i8] = i6;
        this.f13115f[i8] = obj;
        this.f13116g = i8 + 1;
    }

    public void b() {
        int i6 = this.f13116g;
        Object[] objArr = this.f13115f;
        for (int i7 = 0; i7 < i6; i7++) {
            objArr[i7] = null;
        }
        this.f13116g = 0;
        this.f13113b = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public h clone() {
        try {
            h hVar = (h) super.clone();
            hVar.f13114e = (int[]) this.f13114e.clone();
            hVar.f13115f = (Object[]) this.f13115f.clone();
            return hVar;
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public Object e(int i6) {
        return f(i6, null);
    }

    public Object f(int i6, Object obj) {
        Object obj2;
        int a7 = c.a(this.f13114e, this.f13116g, i6);
        if (a7 >= 0 && (obj2 = this.f13115f[a7]) != f13112h) {
            return obj2;
        }
        return obj;
    }

    public int g(Object obj) {
        if (this.f13113b) {
            d();
        }
        for (int i6 = 0; i6 < this.f13116g; i6++) {
            if (this.f13115f[i6] == obj) {
                return i6;
            }
        }
        return -1;
    }

    public int h(int i6) {
        if (this.f13113b) {
            d();
        }
        return this.f13114e[i6];
    }

    public void i(int i6, Object obj) {
        int a7 = c.a(this.f13114e, this.f13116g, i6);
        if (a7 >= 0) {
            this.f13115f[a7] = obj;
            return;
        }
        int i7 = ~a7;
        int i8 = this.f13116g;
        if (i7 < i8) {
            Object[] objArr = this.f13115f;
            if (objArr[i7] == f13112h) {
                this.f13114e[i7] = i6;
                objArr[i7] = obj;
                return;
            }
        }
        if (this.f13113b && i8 >= this.f13114e.length) {
            d();
            i7 = ~c.a(this.f13114e, this.f13116g, i6);
        }
        int i9 = this.f13116g;
        if (i9 >= this.f13114e.length) {
            int e6 = c.e(i9 + 1);
            int[] iArr = new int[e6];
            Object[] objArr2 = new Object[e6];
            int[] iArr2 = this.f13114e;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f13115f;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f13114e = iArr;
            this.f13115f = objArr2;
        }
        int i10 = this.f13116g;
        if (i10 - i7 != 0) {
            int[] iArr3 = this.f13114e;
            int i11 = i7 + 1;
            System.arraycopy(iArr3, i7, iArr3, i11, i10 - i7);
            Object[] objArr4 = this.f13115f;
            System.arraycopy(objArr4, i7, objArr4, i11, this.f13116g - i7);
        }
        this.f13114e[i7] = i6;
        this.f13115f[i7] = obj;
        this.f13116g++;
    }

    public int j() {
        if (this.f13113b) {
            d();
        }
        return this.f13116g;
    }

    public Object k(int i6) {
        if (this.f13113b) {
            d();
        }
        return this.f13115f[i6];
    }

    public String toString() {
        if (j() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f13116g * 28);
        sb.append('{');
        for (int i6 = 0; i6 < this.f13116g; i6++) {
            if (i6 > 0) {
                sb.append(", ");
            }
            sb.append(h(i6));
            sb.append('=');
            Object k6 = k(i6);
            if (k6 != this) {
                sb.append(k6);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public h(int i6) {
        this.f13113b = false;
        if (i6 == 0) {
            this.f13114e = c.f13074a;
            this.f13115f = c.f13076c;
        } else {
            int e6 = c.e(i6);
            this.f13114e = new int[e6];
            this.f13115f = new Object[e6];
        }
    }
}
