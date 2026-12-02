package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.c;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends c {

    /* renamed from: b, reason: collision with root package name */
    private final long f6884b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6885c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6886d;

    /* renamed from: e, reason: collision with root package name */
    private final long f6887e;

    /* renamed from: f, reason: collision with root package name */
    private final int f6888f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends c.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f6889a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f6890b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f6891c;

        /* renamed from: d, reason: collision with root package name */
        private Long f6892d;

        /* renamed from: e, reason: collision with root package name */
        private Integer f6893e;

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c a() {
            String str = "";
            if (this.f6889a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f6890b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f6891c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f6892d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f6893e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new a(this.f6889a.longValue(), this.f6890b.intValue(), this.f6891c.intValue(), this.f6892d.longValue(), this.f6893e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c.a b(int i6) {
            this.f6891c = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c.a c(long j6) {
            this.f6892d = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c.a d(int i6) {
            this.f6890b = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c.a e(int i6) {
            this.f6893e = Integer.valueOf(i6);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.c.a
        c.a f(long j6) {
            this.f6889a = Long.valueOf(j6);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    int b() {
        return this.f6886d;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    long c() {
        return this.f6887e;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    int d() {
        return this.f6885c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    int e() {
        return this.f6888f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f6884b == cVar.f() && this.f6885c == cVar.d() && this.f6886d == cVar.b() && this.f6887e == cVar.c() && this.f6888f == cVar.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.c
    long f() {
        return this.f6884b;
    }

    public int hashCode() {
        long j6 = this.f6884b;
        int i6 = (((((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ this.f6885c) * 1000003) ^ this.f6886d) * 1000003;
        long j7 = this.f6887e;
        return ((i6 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ this.f6888f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f6884b + ", loadBatchSize=" + this.f6885c + ", criticalSectionEnterTimeoutMs=" + this.f6886d + ", eventCleanUpAge=" + this.f6887e + ", maxBlobByteSizePerRow=" + this.f6888f + "}";
    }

    private a(long j6, int i6, int i7, long j7, int i8) {
        this.f6884b = j6;
        this.f6885c = i6;
        this.f6886d = i7;
        this.f6887e = j7;
        this.f6888f = i8;
    }
}
