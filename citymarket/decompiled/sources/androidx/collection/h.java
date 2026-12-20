package androidx.collection;

/* loaded from: classes.dex */
public class h implements Cloneable {

    /* renamed from: e, reason: collision with root package name */
    private static final Object f2228e = new Object();

    /* renamed from: a, reason: collision with root package name */
    private boolean f2229a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f2230b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f2231c;

    /* renamed from: d, reason: collision with root package name */
    private int f2232d;

    public h() {
        this(10);
    }

    private void d() {
        int i10 = this.f2232d;
        int[] iArr = this.f2230b;
        Object[] objArr = this.f2231c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f2228e) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f2229a = false;
        this.f2232d = i11;
    }

    public void a(int i10, Object obj) {
        int i11 = this.f2232d;
        if (i11 != 0 && i10 <= this.f2230b[i11 - 1]) {
            i(i10, obj);
            return;
        }
        if (this.f2229a && i11 >= this.f2230b.length) {
            d();
        }
        int i12 = this.f2232d;
        if (i12 >= this.f2230b.length) {
            int e10 = c.e(i12 + 1);
            int[] iArr = new int[e10];
            Object[] objArr = new Object[e10];
            int[] iArr2 = this.f2230b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f2231c;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f2230b = iArr;
            this.f2231c = objArr;
        }
        this.f2230b[i12] = i10;
        this.f2231c[i12] = obj;
        this.f2232d = i12 + 1;
    }

    public void b() {
        int i10 = this.f2232d;
        Object[] objArr = this.f2231c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f2232d = 0;
        this.f2229a = false;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public h clone() {
        try {
            h hVar = (h) super.clone();
            hVar.f2230b = (int[]) this.f2230b.clone();
            hVar.f2231c = (Object[]) this.f2231c.clone();
            return hVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public Object e(int i10) {
        return f(i10, null);
    }

    public Object f(int i10, Object obj) {
        Object obj2;
        int a10 = c.a(this.f2230b, this.f2232d, i10);
        return (a10 < 0 || (obj2 = this.f2231c[a10]) == f2228e) ? obj : obj2;
    }

    public int g(Object obj) {
        if (this.f2229a) {
            d();
        }
        for (int i10 = 0; i10 < this.f2232d; i10++) {
            if (this.f2231c[i10] == obj) {
                return i10;
            }
        }
        return -1;
    }

    public int h(int i10) {
        if (this.f2229a) {
            d();
        }
        return this.f2230b[i10];
    }

    public void i(int i10, Object obj) {
        int a10 = c.a(this.f2230b, this.f2232d, i10);
        if (a10 >= 0) {
            this.f2231c[a10] = obj;
            return;
        }
        int i11 = ~a10;
        int i12 = this.f2232d;
        if (i11 < i12) {
            Object[] objArr = this.f2231c;
            if (objArr[i11] == f2228e) {
                this.f2230b[i11] = i10;
                objArr[i11] = obj;
                return;
            }
        }
        if (this.f2229a && i12 >= this.f2230b.length) {
            d();
            i11 = ~c.a(this.f2230b, this.f2232d, i10);
        }
        int i13 = this.f2232d;
        if (i13 >= this.f2230b.length) {
            int e10 = c.e(i13 + 1);
            int[] iArr = new int[e10];
            Object[] objArr2 = new Object[e10];
            int[] iArr2 = this.f2230b;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f2231c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f2230b = iArr;
            this.f2231c = objArr2;
        }
        int i14 = this.f2232d;
        if (i14 - i11 != 0) {
            int[] iArr3 = this.f2230b;
            int i15 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i15, i14 - i11);
            Object[] objArr4 = this.f2231c;
            System.arraycopy(objArr4, i11, objArr4, i15, this.f2232d - i11);
        }
        this.f2230b[i11] = i10;
        this.f2231c[i11] = obj;
        this.f2232d++;
    }

    public void j(int i10) {
        int a10 = c.a(this.f2230b, this.f2232d, i10);
        if (a10 >= 0) {
            Object[] objArr = this.f2231c;
            Object obj = objArr[a10];
            Object obj2 = f2228e;
            if (obj != obj2) {
                objArr[a10] = obj2;
                this.f2229a = true;
            }
        }
    }

    public int k() {
        if (this.f2229a) {
            d();
        }
        return this.f2232d;
    }

    public Object l(int i10) {
        if (this.f2229a) {
            d();
        }
        return this.f2231c[i10];
    }

    public String toString() {
        if (k() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f2232d * 28);
        sb2.append('{');
        for (int i10 = 0; i10 < this.f2232d; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            sb2.append(h(i10));
            sb2.append('=');
            Object l10 = l(i10);
            if (l10 != this) {
                sb2.append(l10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        return sb2.toString();
    }

    public h(int i10) {
        this.f2229a = false;
        if (i10 == 0) {
            this.f2230b = c.f2198a;
            this.f2231c = c.f2200c;
        } else {
            int e10 = c.e(i10);
            this.f2230b = new int[e10];
            this.f2231c = new Object[e10];
        }
    }
}
