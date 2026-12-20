package androidx.appcompat.widget;

/* loaded from: classes.dex */
class c1 {

    /* renamed from: a, reason: collision with root package name */
    private int f1737a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f1738b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f1739c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    private int f1740d = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    private int f1741e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f1742f = 0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1743g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1744h = false;

    c1() {
    }

    public int a() {
        return this.f1743g ? this.f1737a : this.f1738b;
    }

    public int b() {
        return this.f1737a;
    }

    public int c() {
        return this.f1738b;
    }

    public int d() {
        return this.f1743g ? this.f1738b : this.f1737a;
    }

    public void e(int i10, int i11) {
        this.f1744h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f1741e = i10;
            this.f1737a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1742f = i11;
            this.f1738b = i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001a, code lost:
    
        if (r2 != Integer.MIN_VALUE) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x002a, code lost:
    
        if (r2 != Integer.MIN_VALUE) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(boolean z10) {
        int i10;
        if (z10 == this.f1743g) {
            return;
        }
        this.f1743g = z10;
        if (this.f1744h) {
            if (z10) {
                int i11 = this.f1740d;
                if (i11 == Integer.MIN_VALUE) {
                    i11 = this.f1741e;
                }
                this.f1737a = i11;
                i10 = this.f1739c;
            } else {
                int i12 = this.f1739c;
                if (i12 == Integer.MIN_VALUE) {
                    i12 = this.f1741e;
                }
                this.f1737a = i12;
                i10 = this.f1740d;
            }
            this.f1738b = i10;
        }
        this.f1737a = this.f1741e;
        i10 = this.f1742f;
        this.f1738b = i10;
    }

    public void g(int i10, int i11) {
        this.f1739c = i10;
        this.f1740d = i11;
        this.f1744h = true;
        if (this.f1743g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f1737a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f1738b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f1737a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1738b = i11;
        }
    }
}
