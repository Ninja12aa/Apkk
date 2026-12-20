package nc;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: d, reason: collision with root package name */
    static final d[] f31972d = new d[0];

    /* renamed from: a, reason: collision with root package name */
    private d[] f31973a;

    /* renamed from: b, reason: collision with root package name */
    private int f31974b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f31975c;

    public e() {
        this(10);
    }

    static d[] b(d[] dVarArr) {
        return dVarArr.length < 1 ? f31972d : (d[]) dVarArr.clone();
    }

    private void e(int i10) {
        d[] dVarArr = new d[Math.max(this.f31973a.length, i10 + (i10 >> 1))];
        System.arraycopy(this.f31973a, 0, dVarArr, 0, this.f31974b);
        this.f31973a = dVarArr;
        this.f31975c = false;
    }

    public void a(d dVar) {
        if (dVar == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        int length = this.f31973a.length;
        int i10 = this.f31974b + 1;
        if (this.f31975c | (i10 > length)) {
            e(i10);
        }
        this.f31973a[this.f31974b] = dVar;
        this.f31974b = i10;
    }

    d[] c() {
        int i10 = this.f31974b;
        if (i10 == 0) {
            return f31972d;
        }
        d[] dVarArr = new d[i10];
        System.arraycopy(this.f31973a, 0, dVarArr, 0, i10);
        return dVarArr;
    }

    public d d(int i10) {
        if (i10 < this.f31974b) {
            return this.f31973a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10 + " >= " + this.f31974b);
    }

    public int f() {
        return this.f31974b;
    }

    d[] g() {
        int i10 = this.f31974b;
        if (i10 == 0) {
            return f31972d;
        }
        d[] dVarArr = this.f31973a;
        if (dVarArr.length == i10) {
            this.f31975c = true;
            return dVarArr;
        }
        d[] dVarArr2 = new d[i10];
        System.arraycopy(dVarArr, 0, dVarArr2, 0, i10);
        return dVarArr2;
    }

    public e(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("'initialCapacity' must not be negative");
        }
        this.f31973a = i10 == 0 ? f31972d : new d[i10];
        this.f31974b = 0;
        this.f31975c = false;
    }
}
