package g4;

import com.google.android.gms.internal.firebase_messaging.zzq;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: p, reason: collision with root package name */
    private static final a f11840p = new C0136a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f11841a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11842b;

    /* renamed from: c, reason: collision with root package name */
    private final String f11843c;

    /* renamed from: d, reason: collision with root package name */
    private final c f11844d;

    /* renamed from: e, reason: collision with root package name */
    private final d f11845e;

    /* renamed from: f, reason: collision with root package name */
    private final String f11846f;

    /* renamed from: g, reason: collision with root package name */
    private final String f11847g;

    /* renamed from: h, reason: collision with root package name */
    private final int f11848h;

    /* renamed from: i, reason: collision with root package name */
    private final int f11849i;

    /* renamed from: j, reason: collision with root package name */
    private final String f11850j;

    /* renamed from: k, reason: collision with root package name */
    private final long f11851k;

    /* renamed from: l, reason: collision with root package name */
    private final b f11852l;

    /* renamed from: m, reason: collision with root package name */
    private final String f11853m;

    /* renamed from: n, reason: collision with root package name */
    private final long f11854n;

    /* renamed from: o, reason: collision with root package name */
    private final String f11855o;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: g4.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0136a {

        /* renamed from: a, reason: collision with root package name */
        private long f11856a = 0;

        /* renamed from: b, reason: collision with root package name */
        private String f11857b = "";

        /* renamed from: c, reason: collision with root package name */
        private String f11858c = "";

        /* renamed from: d, reason: collision with root package name */
        private c f11859d = c.UNKNOWN;

        /* renamed from: e, reason: collision with root package name */
        private d f11860e = d.UNKNOWN_OS;

        /* renamed from: f, reason: collision with root package name */
        private String f11861f = "";

        /* renamed from: g, reason: collision with root package name */
        private String f11862g = "";

        /* renamed from: h, reason: collision with root package name */
        private int f11863h = 0;

        /* renamed from: i, reason: collision with root package name */
        private int f11864i = 0;

        /* renamed from: j, reason: collision with root package name */
        private String f11865j = "";

        /* renamed from: k, reason: collision with root package name */
        private long f11866k = 0;

        /* renamed from: l, reason: collision with root package name */
        private b f11867l = b.UNKNOWN_EVENT;

        /* renamed from: m, reason: collision with root package name */
        private String f11868m = "";

        /* renamed from: n, reason: collision with root package name */
        private long f11869n = 0;

        /* renamed from: o, reason: collision with root package name */
        private String f11870o = "";

        C0136a() {
        }

        public a a() {
            return new a(this.f11856a, this.f11857b, this.f11858c, this.f11859d, this.f11860e, this.f11861f, this.f11862g, this.f11863h, this.f11864i, this.f11865j, this.f11866k, this.f11867l, this.f11868m, this.f11869n, this.f11870o);
        }

        public C0136a b(String str) {
            this.f11868m = str;
            return this;
        }

        public C0136a c(String str) {
            this.f11862g = str;
            return this;
        }

        public C0136a d(String str) {
            this.f11870o = str;
            return this;
        }

        public C0136a e(b bVar) {
            this.f11867l = bVar;
            return this;
        }

        public C0136a f(String str) {
            this.f11858c = str;
            return this;
        }

        public C0136a g(String str) {
            this.f11857b = str;
            return this;
        }

        public C0136a h(c cVar) {
            this.f11859d = cVar;
            return this;
        }

        public C0136a i(String str) {
            this.f11861f = str;
            return this;
        }

        public C0136a j(long j6) {
            this.f11856a = j6;
            return this;
        }

        public C0136a k(d dVar) {
            this.f11860e = dVar;
            return this;
        }

        public C0136a l(String str) {
            this.f11865j = str;
            return this;
        }

        public C0136a m(int i6) {
            this.f11864i = i6;
            return this;
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public enum b implements zzq {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* renamed from: b, reason: collision with root package name */
        private final int f11875b;

        b(int i6) {
            this.f11875b = i6;
        }

        @Override // com.google.android.gms.internal.firebase_messaging.zzq
        public int a() {
            return this.f11875b;
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public enum c implements zzq {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* renamed from: b, reason: collision with root package name */
        private final int f11881b;

        c(int i6) {
            this.f11881b = i6;
        }

        @Override // com.google.android.gms.internal.firebase_messaging.zzq
        public int a() {
            return this.f11881b;
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public enum d implements zzq {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* renamed from: b, reason: collision with root package name */
        private final int f11887b;

        d(int i6) {
            this.f11887b = i6;
        }

        @Override // com.google.android.gms.internal.firebase_messaging.zzq
        public int a() {
            return this.f11887b;
        }
    }

    a(long j6, String str, String str2, c cVar, d dVar, String str3, String str4, int i6, int i7, String str5, long j7, b bVar, String str6, long j8, String str7) {
        this.f11841a = j6;
        this.f11842b = str;
        this.f11843c = str2;
        this.f11844d = cVar;
        this.f11845e = dVar;
        this.f11846f = str3;
        this.f11847g = str4;
        this.f11848h = i6;
        this.f11849i = i7;
        this.f11850j = str5;
        this.f11851k = j7;
        this.f11852l = bVar;
        this.f11853m = str6;
        this.f11854n = j8;
        this.f11855o = str7;
    }

    public static C0136a p() {
        return new C0136a();
    }

    public String a() {
        return this.f11853m;
    }

    public long b() {
        return this.f11851k;
    }

    public long c() {
        return this.f11854n;
    }

    public String d() {
        return this.f11847g;
    }

    public String e() {
        return this.f11855o;
    }

    public b f() {
        return this.f11852l;
    }

    public String g() {
        return this.f11843c;
    }

    public String h() {
        return this.f11842b;
    }

    public c i() {
        return this.f11844d;
    }

    public String j() {
        return this.f11846f;
    }

    public int k() {
        return this.f11848h;
    }

    public long l() {
        return this.f11841a;
    }

    public d m() {
        return this.f11845e;
    }

    public String n() {
        return this.f11850j;
    }

    public int o() {
        return this.f11849i;
    }
}
