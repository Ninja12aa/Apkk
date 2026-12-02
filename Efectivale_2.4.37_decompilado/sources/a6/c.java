package a6;

import okhttp3.internal._CacheControlCommonKt;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: n, reason: collision with root package name */
    public static final b f164n;

    /* renamed from: o, reason: collision with root package name */
    public static final c f165o;

    /* renamed from: p, reason: collision with root package name */
    public static final c f166p;

    /* renamed from: a, reason: collision with root package name */
    private final boolean f167a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f168b;

    /* renamed from: c, reason: collision with root package name */
    private final int f169c;

    /* renamed from: d, reason: collision with root package name */
    private final int f170d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f171e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f172f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f173g;

    /* renamed from: h, reason: collision with root package name */
    private final int f174h;

    /* renamed from: i, reason: collision with root package name */
    private final int f175i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f176j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f177k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f178l;

    /* renamed from: m, reason: collision with root package name */
    private String f179m;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f180a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f181b;

        /* renamed from: c, reason: collision with root package name */
        private int f182c = -1;

        /* renamed from: d, reason: collision with root package name */
        private int f183d = -1;

        /* renamed from: e, reason: collision with root package name */
        private int f184e = -1;

        /* renamed from: f, reason: collision with root package name */
        private boolean f185f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f186g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f187h;

        public final c a() {
            return _CacheControlCommonKt.commonBuild(this);
        }

        public final boolean b() {
            return this.f187h;
        }

        public final int c() {
            return this.f182c;
        }

        public final int d() {
            return this.f183d;
        }

        public final int e() {
            return this.f184e;
        }

        public final boolean f() {
            return this.f180a;
        }

        public final boolean g() {
            return this.f181b;
        }

        public final boolean h() {
            return this.f186g;
        }

        public final boolean i() {
            return this.f185f;
        }

        public final a j(long j6) {
            long c7 = kotlin.time.a.c(j6);
            if (c7 >= 0) {
                this.f183d = _CacheControlCommonKt.commonClampToInt(c7);
                return this;
            }
            throw new IllegalArgumentException(("maxStale < 0: " + c7).toString());
        }

        public final a k() {
            return _CacheControlCommonKt.commonNoCache(this);
        }

        public final a l() {
            return _CacheControlCommonKt.commonOnlyIfCached(this);
        }

        public final void m(boolean z6) {
            this.f187h = z6;
        }

        public final void n(boolean z6) {
            this.f180a = z6;
        }

        public final void o(boolean z6) {
            this.f181b = z6;
        }

        public final void p(boolean z6) {
            this.f186g = z6;
        }

        public final void q(boolean z6) {
            this.f185f = z6;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b {
        public /* synthetic */ b(s5.f fVar) {
            this();
        }

        public final c a(t tVar) {
            s5.h.f(tVar, "headers");
            return _CacheControlCommonKt.commonParse(this, tVar);
        }

        private b() {
        }
    }

    static {
        b bVar = new b(null);
        f164n = bVar;
        f165o = _CacheControlCommonKt.commonForceNetwork(bVar);
        f166p = _CacheControlCommonKt.commonForceCache(bVar);
    }

    public c(boolean z6, boolean z7, int i6, int i7, boolean z8, boolean z9, boolean z10, int i8, int i9, boolean z11, boolean z12, boolean z13, String str) {
        this.f167a = z6;
        this.f168b = z7;
        this.f169c = i6;
        this.f170d = i7;
        this.f171e = z8;
        this.f172f = z9;
        this.f173g = z10;
        this.f174h = i8;
        this.f175i = i9;
        this.f176j = z11;
        this.f177k = z12;
        this.f178l = z13;
        this.f179m = str;
    }

    public final String a() {
        return this.f179m;
    }

    public final boolean b() {
        return this.f178l;
    }

    public final boolean c() {
        return this.f171e;
    }

    public final boolean d() {
        return this.f172f;
    }

    public final int e() {
        return this.f169c;
    }

    public final int f() {
        return this.f174h;
    }

    public final int g() {
        return this.f175i;
    }

    public final boolean h() {
        return this.f173g;
    }

    public final boolean i() {
        return this.f167a;
    }

    public final boolean j() {
        return this.f168b;
    }

    public final boolean k() {
        return this.f177k;
    }

    public final boolean l() {
        return this.f176j;
    }

    public final int m() {
        return this.f170d;
    }

    public final void n(String str) {
        this.f179m = str;
    }

    public String toString() {
        return _CacheControlCommonKt.commonToString(this);
    }
}
