package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.f;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class c extends f.b {

    /* renamed from: a, reason: collision with root package name */
    private final long f6824a;

    /* renamed from: b, reason: collision with root package name */
    private final long f6825b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f6826c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends f.b.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f6827a;

        /* renamed from: b, reason: collision with root package name */
        private Long f6828b;

        /* renamed from: c, reason: collision with root package name */
        private Set f6829c;

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.f.b.a
        public f.b a() {
            String str = "";
            if (this.f6827a == null) {
                str = " delta";
            }
            if (this.f6828b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f6829c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f6827a.longValue(), this.f6828b.longValue(), this.f6829c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.f.b.a
        public f.b.a b(long j6) {
            this.f6827a = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.f.b.a
        public f.b.a c(Set set) {
            if (set != null) {
                this.f6829c = set;
                return this;
            }
            throw new NullPointerException("Null flags");
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.f.b.a
        public f.b.a d(long j6) {
            this.f6828b = Long.valueOf(j6);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.f.b
    long b() {
        return this.f6824a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.f.b
    Set c() {
        return this.f6826c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.f.b
    long d() {
        return this.f6825b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            if (this.f6824a == bVar.b() && this.f6825b == bVar.d() && this.f6826c.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j6 = this.f6824a;
        int i6 = (((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003;
        long j7 = this.f6825b;
        return ((i6 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ this.f6826c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f6824a + ", maxAllowedDelay=" + this.f6825b + ", flags=" + this.f6826c + "}";
    }

    private c(long j6, long j7, Set set) {
        this.f6824a = j6;
        this.f6825b = j7;
        this.f6826c = set;
    }
}
