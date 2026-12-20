package c9;

import c9.k;

/* loaded from: classes3.dex */
final class d extends k {

    /* renamed from: a, reason: collision with root package name */
    private final k.b f5801a;

    /* renamed from: b, reason: collision with root package name */
    private final long f5802b;

    /* renamed from: c, reason: collision with root package name */
    private final long f5803c;

    /* renamed from: d, reason: collision with root package name */
    private final long f5804d;

    static final class b extends k.a {

        /* renamed from: a, reason: collision with root package name */
        private k.b f5805a;

        /* renamed from: b, reason: collision with root package name */
        private Long f5806b;

        /* renamed from: c, reason: collision with root package name */
        private Long f5807c;

        /* renamed from: d, reason: collision with root package name */
        private Long f5808d;

        b() {
        }

        @Override // c9.k.a
        public k a() {
            String str = "";
            if (this.f5805a == null) {
                str = " type";
            }
            if (this.f5806b == null) {
                str = str + " messageId";
            }
            if (this.f5807c == null) {
                str = str + " uncompressedMessageSize";
            }
            if (this.f5808d == null) {
                str = str + " compressedMessageSize";
            }
            if (str.isEmpty()) {
                return new d(this.f5805a, this.f5806b.longValue(), this.f5807c.longValue(), this.f5808d.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // c9.k.a
        public k.a b(long j10) {
            this.f5808d = Long.valueOf(j10);
            return this;
        }

        @Override // c9.k.a
        k.a c(long j10) {
            this.f5806b = Long.valueOf(j10);
            return this;
        }

        @Override // c9.k.a
        public k.a d(long j10) {
            this.f5807c = Long.valueOf(j10);
            return this;
        }

        k.a e(k.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null type");
            }
            this.f5805a = bVar;
            return this;
        }
    }

    private d(k.b bVar, long j10, long j11, long j12) {
        this.f5801a = bVar;
        this.f5802b = j10;
        this.f5803c = j11;
        this.f5804d = j12;
    }

    @Override // c9.k
    public long b() {
        return this.f5804d;
    }

    @Override // c9.k
    public long c() {
        return this.f5802b;
    }

    @Override // c9.k
    public k.b d() {
        return this.f5801a;
    }

    @Override // c9.k
    public long e() {
        return this.f5803c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f5801a.equals(kVar.d()) && this.f5802b == kVar.c() && this.f5803c == kVar.e() && this.f5804d == kVar.b();
    }

    public int hashCode() {
        long hashCode = (this.f5801a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f5802b;
        long j11 = ((int) (hashCode ^ (j10 ^ (j10 >>> 32)))) * 1000003;
        long j12 = this.f5803c;
        long j13 = ((int) (j11 ^ (j12 ^ (j12 >>> 32)))) * 1000003;
        long j14 = this.f5804d;
        return (int) (j13 ^ (j14 ^ (j14 >>> 32)));
    }

    public String toString() {
        return "MessageEvent{type=" + this.f5801a + ", messageId=" + this.f5802b + ", uncompressedMessageSize=" + this.f5803c + ", compressedMessageSize=" + this.f5804d + "}";
    }
}
