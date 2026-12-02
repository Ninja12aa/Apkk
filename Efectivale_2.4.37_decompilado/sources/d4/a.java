package d4;

import d4.d;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    private final String f11596a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11597b;

    /* renamed from: c, reason: collision with root package name */
    private final String f11598c;

    /* renamed from: d, reason: collision with root package name */
    private final f f11599d;

    /* renamed from: e, reason: collision with root package name */
    private final d.b f11600e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends d.a {

        /* renamed from: a, reason: collision with root package name */
        private String f11601a;

        /* renamed from: b, reason: collision with root package name */
        private String f11602b;

        /* renamed from: c, reason: collision with root package name */
        private String f11603c;

        /* renamed from: d, reason: collision with root package name */
        private f f11604d;

        /* renamed from: e, reason: collision with root package name */
        private d.b f11605e;

        @Override // d4.d.a
        public d a() {
            return new a(this.f11601a, this.f11602b, this.f11603c, this.f11604d, this.f11605e);
        }

        @Override // d4.d.a
        public d.a b(f fVar) {
            this.f11604d = fVar;
            return this;
        }

        @Override // d4.d.a
        public d.a c(String str) {
            this.f11602b = str;
            return this;
        }

        @Override // d4.d.a
        public d.a d(String str) {
            this.f11603c = str;
            return this;
        }

        @Override // d4.d.a
        public d.a e(d.b bVar) {
            this.f11605e = bVar;
            return this;
        }

        @Override // d4.d.a
        public d.a f(String str) {
            this.f11601a = str;
            return this;
        }
    }

    @Override // d4.d
    public f b() {
        return this.f11599d;
    }

    @Override // d4.d
    public String c() {
        return this.f11597b;
    }

    @Override // d4.d
    public String d() {
        return this.f11598c;
    }

    @Override // d4.d
    public d.b e() {
        return this.f11600e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f11596a;
            if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
                String str2 = this.f11597b;
                if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                    String str3 = this.f11598c;
                    if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                        f fVar = this.f11599d;
                        if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                            d.b bVar = this.f11600e;
                            if (bVar != null ? bVar.equals(dVar.e()) : dVar.e() == null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // d4.d
    public String f() {
        return this.f11596a;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String str = this.f11596a;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        String str2 = this.f11597b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i8 = (i7 ^ hashCode2) * 1000003;
        String str3 = this.f11598c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i9 = (i8 ^ hashCode3) * 1000003;
        f fVar = this.f11599d;
        if (fVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = fVar.hashCode();
        }
        int i10 = (i9 ^ hashCode4) * 1000003;
        d.b bVar = this.f11600e;
        if (bVar != null) {
            i6 = bVar.hashCode();
        }
        return i10 ^ i6;
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f11596a + ", fid=" + this.f11597b + ", refreshToken=" + this.f11598c + ", authToken=" + this.f11599d + ", responseCode=" + this.f11600e + "}";
    }

    private a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.f11596a = str;
        this.f11597b = str2;
        this.f11598c = str3;
        this.f11599d = fVar;
        this.f11600e = bVar;
    }
}
