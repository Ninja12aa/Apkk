package n6;

/* loaded from: classes.dex */
public class a extends k6.a {
    private boolean A;
    private int B;
    private int C;
    public int D;
    public int E;
    public boolean F;
    private j G;
    private boolean H = false;
    private String I = "";
    private String J = "";
    public boolean K;
    private boolean L;
    public String M;
    public String N;
    private String O;

    /* renamed from: b, reason: collision with root package name */
    private e f31624b;

    /* renamed from: c, reason: collision with root package name */
    public String f31625c;

    /* renamed from: d, reason: collision with root package name */
    public String f31626d;

    /* renamed from: e, reason: collision with root package name */
    public String f31627e;

    /* renamed from: f, reason: collision with root package name */
    public String f31628f;

    /* renamed from: g, reason: collision with root package name */
    public String f31629g;

    /* renamed from: h, reason: collision with root package name */
    public String f31630h;

    /* renamed from: i, reason: collision with root package name */
    public int f31631i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f31632j;

    /* renamed from: k, reason: collision with root package name */
    public int f31633k;

    /* renamed from: l, reason: collision with root package name */
    public String f31634l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f31635m;

    /* renamed from: n, reason: collision with root package name */
    public f f31636n;

    /* renamed from: o, reason: collision with root package name */
    public int f31637o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f31638p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f31639q;

    /* renamed from: r, reason: collision with root package name */
    public int f31640r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f31641s;

    /* renamed from: t, reason: collision with root package name */
    public int f31642t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f31643u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f31644v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f31645w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f31646x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f31647y;

    /* renamed from: z, reason: collision with root package name */
    private int f31648z;

    public a(String str, String str2, String str3, String str4, String str5, j jVar, boolean z10, boolean z11, String str6, String str7, int i10, int i11, boolean z12, String str8, String str9, boolean z13, String str10, String str11, int i12, int i13, boolean z14, int i14, boolean z15, boolean z16, int i15, boolean z17, int i16, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, int i17, boolean z23, int i18, int i19) {
        this.f30173a = str;
        this.f31627e = str2;
        this.f31628f = str3;
        this.f31625c = str4;
        this.f31626d = str5;
        this.G = jVar;
        this.K = z10;
        this.L = z11;
        this.M = str6;
        this.N = str7;
        this.f31631i = i11;
        this.f31632j = z12;
        this.f31633k = i10;
        this.f31634l = str9;
        this.f31635m = z13;
        this.f31629g = str10;
        this.f31630h = str11;
        this.f31637o = i14;
        boolean z24 = i14 == 0 ? false : z21;
        this.f31646x = z24;
        this.f31638p = z24 ? z15 : true;
        this.f31645w = i15 != 0 ? z16 : false;
        this.f31640r = i15;
        this.f31641s = z16 ? z17 : true;
        this.f31642t = i16;
        this.f31643u = z18;
        this.f31639q = z19;
        this.f31644v = z20;
        this.f31647y = z22;
        this.f31648z = i17;
        this.A = z23;
        this.B = i18;
        this.C = i19;
        this.D = i12;
        this.F = z14;
        e(str8);
        this.E = i13;
        this.f31636n.s(this.f31630h);
        if (z19) {
            this.f31636n.t();
        }
        if (i10 <= 0) {
            throw new InternalError("The preference Maximum open cursors per connection has an invalid value (0)");
        }
    }

    private void e(String str) {
        this.f31636n = new f();
    }

    @Override // k6.a
    public String a() {
        return this.f30173a;
    }

    public e b() {
        return this.f31624b;
    }

    public void c() {
    }

    void d(d dVar) {
        e b10;
        if (this.G.b() == 2) {
            this.G.c(Integer.toString(dVar.hashCode()));
            b10 = new e(this.G);
        } else {
            b10 = b();
        }
        dVar.r0(b10);
    }

    public void f(e eVar) {
        this.f31624b = eVar;
    }

    public void g(String str) {
        this.O = str;
    }
}
