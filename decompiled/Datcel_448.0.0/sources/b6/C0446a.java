package b6;

/* renamed from: b6.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0446a {

    /* renamed from: h, reason: collision with root package name */
    public static final C0446a f9458h = new C0446a(4201, 4096, 1);

    /* renamed from: i, reason: collision with root package name */
    public static final C0446a f9459i = new C0446a(1033, 1024, 1);

    /* renamed from: j, reason: collision with root package name */
    public static final C0446a f9460j;

    /* renamed from: k, reason: collision with root package name */
    public static final C0446a f9461k;
    public static final C0446a l;
    public static final C0446a m;

    /* renamed from: n, reason: collision with root package name */
    public static final C0446a f9462n;

    /* renamed from: o, reason: collision with root package name */
    public static final C0446a f9463o;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f9464a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f9465b;

    /* renamed from: c, reason: collision with root package name */
    public final C0447b f9466c;

    /* renamed from: d, reason: collision with root package name */
    public final C0447b f9467d;

    /* renamed from: e, reason: collision with root package name */
    public final int f9468e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9469f;

    /* renamed from: g, reason: collision with root package name */
    public final int f9470g;

    static {
        C0446a c0446a = new C0446a(67, 64, 1);
        f9460j = c0446a;
        f9461k = new C0446a(19, 16, 1);
        l = new C0446a(285, 256, 0);
        C0446a c0446a2 = new C0446a(301, 256, 1);
        m = c0446a2;
        f9462n = c0446a2;
        f9463o = c0446a;
    }

    public C0446a(int i9, int i10, int i11) {
        this.f9469f = i9;
        this.f9468e = i10;
        this.f9470g = i11;
        this.f9464a = new int[i10];
        this.f9465b = new int[i10];
        int i12 = 1;
        for (int i13 = 0; i13 < i10; i13++) {
            this.f9464a[i13] = i12;
            i12 <<= 1;
            if (i12 >= i10) {
                i12 = (i12 ^ i9) & (i10 - 1);
            }
        }
        for (int i14 = 0; i14 < i10 - 1; i14++) {
            this.f9465b[this.f9464a[i14]] = i14;
        }
        this.f9466c = new C0447b(this, new int[]{0});
        this.f9467d = new C0447b(this, new int[]{1});
    }

    public final C0447b a(int i9, int i10) {
        if (i9 < 0) {
            throw new IllegalArgumentException();
        }
        if (i10 == 0) {
            return this.f9466c;
        }
        int[] iArr = new int[i9 + 1];
        iArr[0] = i10;
        return new C0447b(this, iArr);
    }

    public final int b(int i9) {
        if (i9 == 0) {
            throw new ArithmeticException();
        }
        return this.f9464a[(this.f9468e - this.f9465b[i9]) - 1];
    }

    public final int c(int i9, int i10) {
        if (i9 == 0 || i10 == 0) {
            return 0;
        }
        int[] iArr = this.f9465b;
        return this.f9464a[(iArr[i9] + iArr[i10]) % (this.f9468e - 1)];
    }

    public final String toString() {
        return "GF(0x" + Integer.toHexString(this.f9469f) + ',' + this.f9468e + ')';
    }
}
