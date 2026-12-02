package g4;

import com.google.android.gms.internal.firebase_messaging.zzq;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: p, reason: collision with root package name */
    private static final a f11843p = new C0136a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f11844a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11845b;

    /* renamed from: c, reason: collision with root package name */
    private final String f11846c;

    /* renamed from: d, reason: collision with root package name */
    private final c f11847d;

    /* renamed from: e, reason: collision with root package name */
    private final d f11848e;

    /* renamed from: f, reason: collision with root package name */
    private final String f11849f;

    /* renamed from: g, reason: collision with root package name */
    private final String f11850g;

    /* renamed from: h, reason: collision with root package name */
    private final int f11851h;

    /* renamed from: i, reason: collision with root package name */
    private final int f11852i;

    /* renamed from: j, reason: collision with root package name */
    private final String f11853j;

    /* renamed from: k, reason: collision with root package name */
    private final long f11854k;

    /* renamed from: l, reason: collision with root package name */
    private final b f11855l;

    /* renamed from: m, reason: collision with root package name */
    private final String f11856m;

    /* renamed from: n, reason: collision with root package name */
    private final long f11857n;

    /* renamed from: o, reason: collision with root package name */
    private final String f11858o;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: g4.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0136a {

        /* renamed from: a, reason: collision with root package name */
        private long f11859a = 0;

        /* renamed from: b, reason: collision with root package name */
        private String f11860b = "";

        /* renamed from: c, reason: collision with root package name */
        private String f11861c = "";

        /* renamed from: d, reason: collision with root package name */
        private c f11862d = c.UNKNOWN;

        /* renamed from: e, reason: collision with root package name */
        private d f11863e = d.UNKNOWN_OS;

        /* renamed from: f, reason: collision with root package name */
        private String f11864f = "";

        /* renamed from: g, reason: collision with root package name */
        private String f11865g = "";

        /* renamed from: h, reason: collision with root package name */
        private int f11866h = 0;

        /* renamed from: i, reason: collision with root package name */
        private int f11867i = 0;

        /* renamed from: j, reason: collision with root package name */
        private String f11868j = "";

        /* renamed from: k, reason: collision with root package name */
        private long f11869k = 0;

        /* renamed from: l, reason: collision with root package name */
        private b f11870l = b.UNKNOWN_EVENT;

        /* renamed from: m, reason: collision with root package name */
        private String f11871m = "";

        /* renamed from: n, reason: collision with root package name */
        private long f11872n = 0;

        /* renamed from: o, reason: collision with root package name */
        private String f11873o = "";

        C0136a() {
        }

        public a a() {
            return new a(this.f11859a, this.f11860b, this.f11861c, this.f11862d, this.f11863e, this.f11864f, this.f11865g, this.f11866h, this.f11867i, this.f11868j, this.f11869k, this.f11870l, this.f11871m, this.f11872n, this.f11873o);
        }

        public C0136a b(String str) {
            this.f11871m = str;
            return this;
        }

        public C0136a c(String str) {
            this.f11865g = str;
            return this;
        }

        public C0136a d(String str) {
            this.f11873o = str;
            return this;
        }

        public C0136a e(b bVar) {
            this.f11870l = bVar;
            return this;
        }

        public C0136a f(String str) {
            this.f11861c = str;
            return this;
        }

        public C0136a g(String str) {
            this.f11860b = str;
            return this;
        }

        public C0136a h(c cVar) {
            this.f11862d = cVar;
            return this;
        }

        public C0136a i(String str) {
            this.f11864f = str;
            return this;
        }

        public C0136a j(long j6) {
            this.f11859a = j6;
            return this;
        }

        public C0136a k(d dVar) {
            this.f11863e = dVar;
            return this;
        }

        public C0136a l(String str) {
            this.f11868j = str;
            return this;
        }

        public C0136a m(int i6) {
            this.f11867i = i6;
            return this;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum b implements zzq {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* renamed from: b, reason: collision with root package name */
        private final int f11878b;

        b(int i6) {
            this.f11878b = i6;
        }

        @Override // com.google.android.gms.internal.firebase_messaging.zzq
        public int a() {
            return this.f11878b;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum c implements zzq {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* renamed from: b, reason: collision with root package name */
        private final int f11884b;

        c(int i6) {
            this.f11884b = i6;
        }

        @Override // com.google.android.gms.internal.firebase_messaging.zzq
        public int a() {
            return this.f11884b;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum d implements zzq {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* renamed from: b, reason: collision with root package name */
        private final int f11890b;

        d(int i6) {
            this.f11890b = i6;
        }

        @Override // com.google.android.gms.internal.firebase_messaging.zzq
        public int a() {
            return this.f11890b;
        }
    }

    a(long j6, String str, String str2, c cVar, d dVar, String str3, String str4, int i6, int i7, String str5, long j7, b bVar, String str6, long j8, String str7) {
        this.f11844a = j6;
        this.f11845b = str;
        this.f11846c = str2;
        this.f11847d = cVar;
        this.f11848e = dVar;
        this.f11849f = str3;
        this.f11850g = str4;
        this.f11851h = i6;
        this.f11852i = i7;
        this.f11853j = str5;
        this.f11854k = j7;
        this.f11855l = bVar;
        this.f11856m = str6;
        this.f11857n = j8;
        this.f11858o = str7;
    }

    public static C0136a p() {
        return new C0136a();
    }

    public String a() {
        return this.f11856m;
    }

    public long b() {
        return this.f11854k;
    }

    public long c() {
        return this.f11857n;
    }

    public String d() {
        return this.f11850g;
    }

    public String e() {
        return this.f11858o;
    }

    public b f() {
        return this.f11855l;
    }

    public String g() {
        return this.f11846c;
    }

    public String h() {
        return this.f11845b;
    }

    public c i() {
        return this.f11847d;
    }

    public String j() {
        return this.f11849f;
    }

    public int k() {
        return this.f11851h;
    }

    public long l() {
        return this.f11844a;
    }

    public d m() {
        return this.f11848e;
    }

    public String n() {
        return this.f11853j;
    }

    public int o() {
        return this.f11852i;
    }
}
