package com.google.firebase.installations;

import com.google.firebase.installations.k;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends k {

    /* renamed from: a, reason: collision with root package name */
    private final String f10907a;

    /* renamed from: b, reason: collision with root package name */
    private final long f10908b;

    /* renamed from: c, reason: collision with root package name */
    private final long f10909c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends k.a {

        /* renamed from: a, reason: collision with root package name */
        private String f10910a;

        /* renamed from: b, reason: collision with root package name */
        private Long f10911b;

        /* renamed from: c, reason: collision with root package name */
        private Long f10912c;

        @Override // com.google.firebase.installations.k.a
        public k a() {
            String str = "";
            if (this.f10910a == null) {
                str = " token";
            }
            if (this.f10911b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f10912c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new a(this.f10910a, this.f10911b.longValue(), this.f10912c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.k.a
        public k.a b(String str) {
            if (str != null) {
                this.f10910a = str;
                return this;
            }
            throw new NullPointerException("Null token");
        }

        @Override // com.google.firebase.installations.k.a
        public k.a c(long j6) {
            this.f10912c = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.installations.k.a
        public k.a d(long j6) {
            this.f10911b = Long.valueOf(j6);
            return this;
        }
    }

    @Override // com.google.firebase.installations.k
    public String b() {
        return this.f10907a;
    }

    @Override // com.google.firebase.installations.k
    public long c() {
        return this.f10909c;
    }

    @Override // com.google.firebase.installations.k
    public long d() {
        return this.f10908b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f10907a.equals(kVar.b()) && this.f10908b == kVar.d() && this.f10909c == kVar.c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int hashCode = (this.f10907a.hashCode() ^ 1000003) * 1000003;
        long j6 = this.f10908b;
        long j7 = this.f10909c;
        return ((hashCode ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f10907a + ", tokenExpirationTimestamp=" + this.f10908b + ", tokenCreationTimestamp=" + this.f10909c + "}";
    }

    private a(String str, long j6, long j7) {
        this.f10907a = str;
        this.f10908b = j6;
        this.f10909c = j7;
    }
}
