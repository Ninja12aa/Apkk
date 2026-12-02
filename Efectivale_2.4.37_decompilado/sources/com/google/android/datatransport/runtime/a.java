package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.f;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends f {

    /* renamed from: a, reason: collision with root package name */
    private final String f6741a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f6742b;

    /* renamed from: c, reason: collision with root package name */
    private final e f6743c;

    /* renamed from: d, reason: collision with root package name */
    private final long f6744d;

    /* renamed from: e, reason: collision with root package name */
    private final long f6745e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f6746f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends f.a {

        /* renamed from: a, reason: collision with root package name */
        private String f6747a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f6748b;

        /* renamed from: c, reason: collision with root package name */
        private e f6749c;

        /* renamed from: d, reason: collision with root package name */
        private Long f6750d;

        /* renamed from: e, reason: collision with root package name */
        private Long f6751e;

        /* renamed from: f, reason: collision with root package name */
        private Map f6752f;

        @Override // com.google.android.datatransport.runtime.f.a
        public f d() {
            String str = "";
            if (this.f6747a == null) {
                str = " transportName";
            }
            if (this.f6749c == null) {
                str = str + " encodedPayload";
            }
            if (this.f6750d == null) {
                str = str + " eventMillis";
            }
            if (this.f6751e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f6752f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new a(this.f6747a, this.f6748b, this.f6749c, this.f6750d.longValue(), this.f6751e.longValue(), this.f6752f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.f.a
        protected Map e() {
            Map map = this.f6752f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.android.datatransport.runtime.f.a
        public f.a f(Map map) {
            if (map != null) {
                this.f6752f = map;
                return this;
            }
            throw new NullPointerException("Null autoMetadata");
        }

        @Override // com.google.android.datatransport.runtime.f.a
        public f.a g(Integer num) {
            this.f6748b = num;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.f.a
        public f.a h(e eVar) {
            if (eVar != null) {
                this.f6749c = eVar;
                return this;
            }
            throw new NullPointerException("Null encodedPayload");
        }

        @Override // com.google.android.datatransport.runtime.f.a
        public f.a i(long j6) {
            this.f6750d = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.f.a
        public f.a j(String str) {
            if (str != null) {
                this.f6747a = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }

        @Override // com.google.android.datatransport.runtime.f.a
        public f.a k(long j6) {
            this.f6751e = Long.valueOf(j6);
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.datatransport.runtime.f
    public Map c() {
        return this.f6746f;
    }

    @Override // com.google.android.datatransport.runtime.f
    public Integer d() {
        return this.f6742b;
    }

    @Override // com.google.android.datatransport.runtime.f
    public e e() {
        return this.f6743c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f6741a.equals(fVar.j()) && ((num = this.f6742b) != null ? num.equals(fVar.d()) : fVar.d() == null) && this.f6743c.equals(fVar.e()) && this.f6744d == fVar.f() && this.f6745e == fVar.k() && this.f6746f.equals(fVar.c())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.f
    public long f() {
        return this.f6744d;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.f6741a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f6742b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int hashCode3 = (((hashCode2 ^ hashCode) * 1000003) ^ this.f6743c.hashCode()) * 1000003;
        long j6 = this.f6744d;
        int i6 = (hashCode3 ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        long j7 = this.f6745e;
        return ((i6 ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ this.f6746f.hashCode();
    }

    @Override // com.google.android.datatransport.runtime.f
    public String j() {
        return this.f6741a;
    }

    @Override // com.google.android.datatransport.runtime.f
    public long k() {
        return this.f6745e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f6741a + ", code=" + this.f6742b + ", encodedPayload=" + this.f6743c + ", eventMillis=" + this.f6744d + ", uptimeMillis=" + this.f6745e + ", autoMetadata=" + this.f6746f + "}";
    }

    private a(String str, Integer num, e eVar, long j6, long j7, Map map) {
        this.f6741a = str;
        this.f6742b = num;
        this.f6743c = eVar;
        this.f6744d = j6;
        this.f6745e = j7;
        this.f6746f = map;
    }
}
