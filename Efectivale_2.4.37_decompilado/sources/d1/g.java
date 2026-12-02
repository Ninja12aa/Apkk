package d1;

import d1.m;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class g extends m {

    /* renamed from: a, reason: collision with root package name */
    private final long f11513a;

    /* renamed from: b, reason: collision with root package name */
    private final long f11514b;

    /* renamed from: c, reason: collision with root package name */
    private final k f11515c;

    /* renamed from: d, reason: collision with root package name */
    private final Integer f11516d;

    /* renamed from: e, reason: collision with root package name */
    private final String f11517e;

    /* renamed from: f, reason: collision with root package name */
    private final List f11518f;

    /* renamed from: g, reason: collision with root package name */
    private final p f11519g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends m.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f11520a;

        /* renamed from: b, reason: collision with root package name */
        private Long f11521b;

        /* renamed from: c, reason: collision with root package name */
        private k f11522c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f11523d;

        /* renamed from: e, reason: collision with root package name */
        private String f11524e;

        /* renamed from: f, reason: collision with root package name */
        private List f11525f;

        /* renamed from: g, reason: collision with root package name */
        private p f11526g;

        @Override // d1.m.a
        public m a() {
            String str = "";
            if (this.f11520a == null) {
                str = " requestTimeMs";
            }
            if (this.f11521b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f11520a.longValue(), this.f11521b.longValue(), this.f11522c, this.f11523d, this.f11524e, this.f11525f, this.f11526g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // d1.m.a
        public m.a b(k kVar) {
            this.f11522c = kVar;
            return this;
        }

        @Override // d1.m.a
        public m.a c(List list) {
            this.f11525f = list;
            return this;
        }

        @Override // d1.m.a
        m.a d(Integer num) {
            this.f11523d = num;
            return this;
        }

        @Override // d1.m.a
        m.a e(String str) {
            this.f11524e = str;
            return this;
        }

        @Override // d1.m.a
        public m.a f(p pVar) {
            this.f11526g = pVar;
            return this;
        }

        @Override // d1.m.a
        public m.a g(long j6) {
            this.f11520a = Long.valueOf(j6);
            return this;
        }

        @Override // d1.m.a
        public m.a h(long j6) {
            this.f11521b = Long.valueOf(j6);
            return this;
        }
    }

    @Override // d1.m
    public k b() {
        return this.f11515c;
    }

    @Override // d1.m
    public List c() {
        return this.f11518f;
    }

    @Override // d1.m
    public Integer d() {
        return this.f11516d;
    }

    @Override // d1.m
    public String e() {
        return this.f11517e;
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List list;
        p pVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f11513a == mVar.g() && this.f11514b == mVar.h() && ((kVar = this.f11515c) != null ? kVar.equals(mVar.b()) : mVar.b() == null) && ((num = this.f11516d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.f11517e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f11518f) != null ? list.equals(mVar.c()) : mVar.c() == null) && ((pVar = this.f11519g) != null ? pVar.equals(mVar.f()) : mVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // d1.m
    public p f() {
        return this.f11519g;
    }

    @Override // d1.m
    public long g() {
        return this.f11513a;
    }

    @Override // d1.m
    public long h() {
        return this.f11514b;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        long j6 = this.f11513a;
        long j7 = this.f11514b;
        int i6 = (((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        k kVar = this.f11515c;
        int i7 = 0;
        if (kVar == null) {
            hashCode = 0;
        } else {
            hashCode = kVar.hashCode();
        }
        int i8 = (i6 ^ hashCode) * 1000003;
        Integer num = this.f11516d;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i9 = (i8 ^ hashCode2) * 1000003;
        String str = this.f11517e;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i10 = (i9 ^ hashCode3) * 1000003;
        List list = this.f11518f;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i11 = (i10 ^ hashCode4) * 1000003;
        p pVar = this.f11519g;
        if (pVar != null) {
            i7 = pVar.hashCode();
        }
        return i11 ^ i7;
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f11513a + ", requestUptimeMs=" + this.f11514b + ", clientInfo=" + this.f11515c + ", logSource=" + this.f11516d + ", logSourceName=" + this.f11517e + ", logEvents=" + this.f11518f + ", qosTier=" + this.f11519g + "}";
    }

    private g(long j6, long j7, k kVar, Integer num, String str, List list, p pVar) {
        this.f11513a = j6;
        this.f11514b = j7;
        this.f11515c = kVar;
        this.f11516d = num;
        this.f11517e = str;
        this.f11518f = list;
        this.f11519g = pVar;
    }
}
