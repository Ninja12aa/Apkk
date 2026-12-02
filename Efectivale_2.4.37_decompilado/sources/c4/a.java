package c4;

import c4.c;
import c4.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends d {

    /* renamed from: b, reason: collision with root package name */
    private final String f5705b;

    /* renamed from: c, reason: collision with root package name */
    private final c.a f5706c;

    /* renamed from: d, reason: collision with root package name */
    private final String f5707d;

    /* renamed from: e, reason: collision with root package name */
    private final String f5708e;

    /* renamed from: f, reason: collision with root package name */
    private final long f5709f;

    /* renamed from: g, reason: collision with root package name */
    private final long f5710g;

    /* renamed from: h, reason: collision with root package name */
    private final String f5711h;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends d.a {

        /* renamed from: a, reason: collision with root package name */
        private String f5712a;

        /* renamed from: b, reason: collision with root package name */
        private c.a f5713b;

        /* renamed from: c, reason: collision with root package name */
        private String f5714c;

        /* renamed from: d, reason: collision with root package name */
        private String f5715d;

        /* renamed from: e, reason: collision with root package name */
        private Long f5716e;

        /* renamed from: f, reason: collision with root package name */
        private Long f5717f;

        /* renamed from: g, reason: collision with root package name */
        private String f5718g;

        @Override // c4.d.a
        public d a() {
            String str = "";
            if (this.f5713b == null) {
                str = " registrationStatus";
            }
            if (this.f5716e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f5717f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new a(this.f5712a, this.f5713b, this.f5714c, this.f5715d, this.f5716e.longValue(), this.f5717f.longValue(), this.f5718g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // c4.d.a
        public d.a b(String str) {
            this.f5714c = str;
            return this;
        }

        @Override // c4.d.a
        public d.a c(long j6) {
            this.f5716e = Long.valueOf(j6);
            return this;
        }

        @Override // c4.d.a
        public d.a d(String str) {
            this.f5712a = str;
            return this;
        }

        @Override // c4.d.a
        public d.a e(String str) {
            this.f5718g = str;
            return this;
        }

        @Override // c4.d.a
        public d.a f(String str) {
            this.f5715d = str;
            return this;
        }

        @Override // c4.d.a
        public d.a g(c.a aVar) {
            if (aVar != null) {
                this.f5713b = aVar;
                return this;
            }
            throw new NullPointerException("Null registrationStatus");
        }

        @Override // c4.d.a
        public d.a h(long j6) {
            this.f5717f = Long.valueOf(j6);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b() {
        }

        private b(d dVar) {
            this.f5712a = dVar.d();
            this.f5713b = dVar.g();
            this.f5714c = dVar.b();
            this.f5715d = dVar.f();
            this.f5716e = Long.valueOf(dVar.c());
            this.f5717f = Long.valueOf(dVar.h());
            this.f5718g = dVar.e();
        }
    }

    @Override // c4.d
    public String b() {
        return this.f5707d;
    }

    @Override // c4.d
    public long c() {
        return this.f5709f;
    }

    @Override // c4.d
    public String d() {
        return this.f5705b;
    }

    @Override // c4.d
    public String e() {
        return this.f5711h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str4 = this.f5705b;
            if (str4 != null ? str4.equals(dVar.d()) : dVar.d() == null) {
                if (this.f5706c.equals(dVar.g()) && ((str = this.f5707d) != null ? str.equals(dVar.b()) : dVar.b() == null) && ((str2 = this.f5708e) != null ? str2.equals(dVar.f()) : dVar.f() == null) && this.f5709f == dVar.c() && this.f5710g == dVar.h() && ((str3 = this.f5711h) != null ? str3.equals(dVar.e()) : dVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // c4.d
    public String f() {
        return this.f5708e;
    }

    @Override // c4.d
    public c.a g() {
        return this.f5706c;
    }

    @Override // c4.d
    public long h() {
        return this.f5710g;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String str = this.f5705b;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode4 = (((hashCode ^ 1000003) * 1000003) ^ this.f5706c.hashCode()) * 1000003;
        String str2 = this.f5707d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i7 = (hashCode4 ^ hashCode2) * 1000003;
        String str3 = this.f5708e;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i8 = (i7 ^ hashCode3) * 1000003;
        long j6 = this.f5709f;
        int i9 = (i8 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f5710g;
        int i10 = (i9 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        String str4 = this.f5711h;
        if (str4 != null) {
            i6 = str4.hashCode();
        }
        return i10 ^ i6;
    }

    @Override // c4.d
    public d.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f5705b + ", registrationStatus=" + this.f5706c + ", authToken=" + this.f5707d + ", refreshToken=" + this.f5708e + ", expiresInSecs=" + this.f5709f + ", tokenCreationEpochInSecs=" + this.f5710g + ", fisError=" + this.f5711h + "}";
    }

    private a(String str, c.a aVar, String str2, String str3, long j6, long j7, String str4) {
        this.f5705b = str;
        this.f5706c = aVar;
        this.f5707d = str2;
        this.f5708e = str3;
        this.f5709f = j6;
        this.f5710g = j7;
        this.f5711h = str4;
    }
}
