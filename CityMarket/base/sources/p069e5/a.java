package p069e5;

import p183l7.h;

/* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f26689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f26691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f26692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26693f;

    /* JADX INFO: compiled from: AutoValue_EventStoreConfig.java */
    public static final class b extends e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f26694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f26695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f26696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Long f26697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Integer f26698e;
    }

    private a(long j10, int i10, int i11, long j11, int i12) {
        this.f26689b = j10;
        this.f26690c = i10;
        this.f26691d = i11;
        this.f26692e = j11;
        this.f26693f = i12;
    }

    @Override // p069e5.e
    public final int a() {
        return this.f26691d;
    }

    @Override // p069e5.e
    public final long b() {
        return this.f26692e;
    }

    @Override // p069e5.e
    public final int c() {
        return this.f26690c;
    }

    @Override // p069e5.e
    public final int d() {
        return this.f26693f;
    }

    @Override // p069e5.e
    public final long e() {
        return this.f26689b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f26689b == eVar.e() && this.f26690c == eVar.c() && this.f26691d == eVar.a() && this.f26692e == eVar.b() && this.f26693f == eVar.d();
    }

    public final int hashCode() {
        long j10 = this.f26689b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f26690c) * 1000003) ^ this.f26691d) * 1000003;
        long j11 = this.f26692e;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f26693f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f26689b);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f26690c);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.f26691d);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f26692e);
        sb2.append(", maxBlobByteSizePerRow=");
        return h.g(sb2, this.f26693f, "}");
    }
}
