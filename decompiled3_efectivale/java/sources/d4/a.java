package d4;

import d4.d;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    private final String f11593a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11594b;

    /* renamed from: c, reason: collision with root package name */
    private final String f11595c;

    /* renamed from: d, reason: collision with root package name */
    private final f f11596d;

    /* renamed from: e, reason: collision with root package name */
    private final d.b f11597e;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static final class b extends d.a {

        /* renamed from: a, reason: collision with root package name */
        private String f11598a;

        /* renamed from: b, reason: collision with root package name */
        private String f11599b;

        /* renamed from: c, reason: collision with root package name */
        private String f11600c;

        /* renamed from: d, reason: collision with root package name */
        private f f11601d;

        /* renamed from: e, reason: collision with root package name */
        private d.b f11602e;

        @Override // d4.d.a
        public d a() {
            return new a(this.f11598a, this.f11599b, this.f11600c, this.f11601d, this.f11602e);
        }

        @Override // d4.d.a
        public d.a b(f fVar) {
            this.f11601d = fVar;
            return this;
        }

        @Override // d4.d.a
        public d.a c(String str) {
            this.f11599b = str;
            return this;
        }

        @Override // d4.d.a
        public d.a d(String str) {
            this.f11600c = str;
            return this;
        }

        @Override // d4.d.a
        public d.a e(d.b bVar) {
            this.f11602e = bVar;
            return this;
        }

        @Override // d4.d.a
        public d.a f(String str) {
            this.f11598a = str;
            return this;
        }
    }

    @Override // d4.d
    public f b() {
        return this.f11596d;
    }

    @Override // d4.d
    public String c() {
        return this.f11594b;
    }

    @Override // d4.d
    public String d() {
        return this.f11595c;
    }

    @Override // d4.d
    public d.b e() {
        return this.f11597e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            String str = this.f11593a;
            if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
                String str2 = this.f11594b;
                if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                    String str3 = this.f11595c;
                    if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                        f fVar = this.f11596d;
                        if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                            d.b bVar = this.f11597e;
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
        return this.f11593a;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String str = this.f11593a;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i7 = (hashCode ^ 1000003) * 1000003;
        String str2 = this.f11594b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i8 = (i7 ^ hashCode2) * 1000003;
        String str3 = this.f11595c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i9 = (i8 ^ hashCode3) * 1000003;
        f fVar = this.f11596d;
        if (fVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = fVar.hashCode();
        }
        int i10 = (i9 ^ hashCode4) * 1000003;
        d.b bVar = this.f11597e;
        if (bVar != null) {
            i6 = bVar.hashCode();
        }
        return i10 ^ i6;
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f11593a + ", fid=" + this.f11594b + ", refreshToken=" + this.f11595c + ", authToken=" + this.f11596d + ", responseCode=" + this.f11597e + "}";
    }

    private a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.f11593a = str;
        this.f11594b = str2;
        this.f11595c = str3;
        this.f11596d = fVar;
        this.f11597e = bVar;
    }
}
