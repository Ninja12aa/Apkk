package d4;

import d4.f;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class b extends f {

    /* renamed from: a, reason: collision with root package name */
    private final String f11603a;

    /* renamed from: b, reason: collision with root package name */
    private final long f11604b;

    /* renamed from: c, reason: collision with root package name */
    private final f.b f11605c;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: d4.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0130b extends f.a {

        /* renamed from: a, reason: collision with root package name */
        private String f11606a;

        /* renamed from: b, reason: collision with root package name */
        private Long f11607b;

        /* renamed from: c, reason: collision with root package name */
        private f.b f11608c;

        @Override // d4.f.a
        public f a() {
            String str = "";
            if (this.f11607b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new b(this.f11606a, this.f11607b.longValue(), this.f11608c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // d4.f.a
        public f.a b(f.b bVar) {
            this.f11608c = bVar;
            return this;
        }

        @Override // d4.f.a
        public f.a c(String str) {
            this.f11606a = str;
            return this;
        }

        @Override // d4.f.a
        public f.a d(long j6) {
            this.f11607b = Long.valueOf(j6);
            return this;
        }
    }

    @Override // d4.f
    public f.b b() {
        return this.f11605c;
    }

    @Override // d4.f
    public String c() {
        return this.f11603a;
    }

    @Override // d4.f
    public long d() {
        return this.f11604b;
    }

    public boolean equals(Object obj) {
        f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            String str = this.f11603a;
            if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
                if (this.f11604b == fVar.d() && ((bVar = this.f11605c) != null ? bVar.equals(fVar.b()) : fVar.b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        String str = this.f11603a;
        int i6 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        long j6 = this.f11604b;
        int i7 = (((hashCode ^ 1000003) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        f.b bVar = this.f11605c;
        if (bVar != null) {
            i6 = bVar.hashCode();
        }
        return i7 ^ i6;
    }

    public String toString() {
        return "TokenResult{token=" + this.f11603a + ", tokenExpirationTimestamp=" + this.f11604b + ", responseCode=" + this.f11605c + "}";
    }

    private b(String str, long j6, f.b bVar) {
        this.f11603a = str;
        this.f11604b = j6;
        this.f11605c = bVar;
    }
}
