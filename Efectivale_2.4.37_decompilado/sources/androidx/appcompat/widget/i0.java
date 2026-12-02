package androidx.appcompat.widget;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class i0 {

    /* renamed from: a, reason: collision with root package name */
    private int f1521a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f1522b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f1523c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    private int f1524d = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    private int f1525e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f1526f = 0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1527g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1528h = false;

    public int a() {
        if (this.f1527g) {
            return this.f1521a;
        }
        return this.f1522b;
    }

    public int b() {
        return this.f1521a;
    }

    public int c() {
        return this.f1522b;
    }

    public int d() {
        if (this.f1527g) {
            return this.f1522b;
        }
        return this.f1521a;
    }

    public void e(int i6, int i7) {
        this.f1528h = false;
        if (i6 != Integer.MIN_VALUE) {
            this.f1525e = i6;
            this.f1521a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f1526f = i7;
            this.f1522b = i7;
        }
    }

    public void f(boolean z6) {
        if (z6 == this.f1527g) {
            return;
        }
        this.f1527g = z6;
        if (this.f1528h) {
            if (z6) {
                int i6 = this.f1524d;
                if (i6 == Integer.MIN_VALUE) {
                    i6 = this.f1525e;
                }
                this.f1521a = i6;
                int i7 = this.f1523c;
                if (i7 == Integer.MIN_VALUE) {
                    i7 = this.f1526f;
                }
                this.f1522b = i7;
                return;
            }
            int i8 = this.f1523c;
            if (i8 == Integer.MIN_VALUE) {
                i8 = this.f1525e;
            }
            this.f1521a = i8;
            int i9 = this.f1524d;
            if (i9 == Integer.MIN_VALUE) {
                i9 = this.f1526f;
            }
            this.f1522b = i9;
            return;
        }
        this.f1521a = this.f1525e;
        this.f1522b = this.f1526f;
    }

    public void g(int i6, int i7) {
        this.f1523c = i6;
        this.f1524d = i7;
        this.f1528h = true;
        if (this.f1527g) {
            if (i7 != Integer.MIN_VALUE) {
                this.f1521a = i7;
            }
            if (i6 != Integer.MIN_VALUE) {
                this.f1522b = i6;
                return;
            }
            return;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f1521a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f1522b = i7;
        }
    }
}
