package d4;

import d4.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b extends f {

    /* renamed from: a, reason: collision with root package name */
    private final String f11606a;

    /* renamed from: b, reason: collision with root package name */
    private final long f11607b;

    /* renamed from: c, reason: collision with root package name */
    private final f.b f11608c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: d4.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0130b extends f.a {

        /* renamed from: a, reason: collision with root package name */
        private String f11609a;

        /* renamed from: b, reason: collision with root package name */
        private Long f11610b;

        /* renamed from: c, reason: collision with root package name */
        private f.b f11611c;

        @Override // d4.f.a
        public f a() {
            String str = "";
            if (this.f11610b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new b(this.f11609a, this.f11610b.longValue(), this.f11611c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // d4.f.a
        public f.a b(f.b bVar) {
            this.f11611c = bVar;
            return this;
        }

        @Override // d4.f.a
        public f.a c(String str) {
            this.f11609a = str;
            return this;
        }

        @Override // d4.f.a
        public f.a d(long j6) {
            this.f11610b = Long.valueOf(j6);
            return this;
        }
    }

    @Override // d4.f
    public f.b b() {
        return this.f11608c;
    }

    @Override // d4.f
    public String c() {
        return this.f11606a;
    }

    @Override // d4.f
    public long d() {
        return this.f11607b;
    }

    public boolean equals(Object obj) {
        f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            String str = this.f11606a;
            if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
                if (this.f11607b == fVar.d() && ((bVar = this.f11608c) != null ? bVar.equals(fVar.b()) : fVar.b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        String str = this.f11606a;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        long j6 = this.f11607b;
        int i7 = (((hashCode ^ 1000003) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        f.b bVar = this.f11608c;
        if (bVar != null) {
            i6 = bVar.hashCode();
        }
        return i7 ^ i6;
    }

    public String toString() {
        return "TokenResult{token=" + this.f11606a + ", tokenExpirationTimestamp=" + this.f11607b + ", responseCode=" + this.f11608c + "}";
    }

    private b(String str, long j6, f.b bVar) {
        this.f11606a = str;
        this.f11607b = j6;
        this.f11608c = bVar;
    }
}
