package d1;

import d1.m;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class g extends m {

    /* renamed from: a, reason: collision with root package name */
    private final long f11510a;

    /* renamed from: b, reason: collision with root package name */
    private final long f11511b;

    /* renamed from: c, reason: collision with root package name */
    private final k f11512c;

    /* renamed from: d, reason: collision with root package name */
    private final Integer f11513d;

    /* renamed from: e, reason: collision with root package name */
    private final String f11514e;

    /* renamed from: f, reason: collision with root package name */
    private final List f11515f;

    /* renamed from: g, reason: collision with root package name */
    private final p f11516g;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    static final class b extends m.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f11517a;

        /* renamed from: b, reason: collision with root package name */
        private Long f11518b;

        /* renamed from: c, reason: collision with root package name */
        private k f11519c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f11520d;

        /* renamed from: e, reason: collision with root package name */
        private String f11521e;

        /* renamed from: f, reason: collision with root package name */
        private List f11522f;

        /* renamed from: g, reason: collision with root package name */
        private p f11523g;

        @Override // d1.m.a
        public m a() {
            String str = "";
            if (this.f11517a == null) {
                str = " requestTimeMs";
            }
            if (this.f11518b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f11517a.longValue(), this.f11518b.longValue(), this.f11519c, this.f11520d, this.f11521e, this.f11522f, this.f11523g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // d1.m.a
        public m.a b(k kVar) {
            this.f11519c = kVar;
            return this;
        }

        @Override // d1.m.a
        public m.a c(List list) {
            this.f11522f = list;
            return this;
        }

        @Override // d1.m.a
        m.a d(Integer num) {
            this.f11520d = num;
            return this;
        }

        @Override // d1.m.a
        m.a e(String str) {
            this.f11521e = str;
            return this;
        }

        @Override // d1.m.a
        public m.a f(p pVar) {
            this.f11523g = pVar;
            return this;
        }

        @Override // d1.m.a
        public m.a g(long j6) {
            this.f11517a = Long.valueOf(j6);
            return this;
        }

        @Override // d1.m.a
        public m.a h(long j6) {
            this.f11518b = Long.valueOf(j6);
            return this;
        }
    }

    @Override // d1.m
    public k b() {
        return this.f11512c;
    }

    @Override // d1.m
    public List c() {
        return this.f11515f;
    }

    @Override // d1.m
    public Integer d() {
        return this.f11513d;
    }

    @Override // d1.m
    public String e() {
        return this.f11514e;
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
            if (this.f11510a == mVar.g() && this.f11511b == mVar.h() && ((kVar = this.f11512c) != null ? kVar.equals(mVar.b()) : mVar.b() == null) && ((num = this.f11513d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.f11514e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f11515f) != null ? list.equals(mVar.c()) : mVar.c() == null) && ((pVar = this.f11516g) != null ? pVar.equals(mVar.f()) : mVar.f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // d1.m
    public p f() {
        return this.f11516g;
    }

    @Override // d1.m
    public long g() {
        return this.f11510a;
    }

    @Override // d1.m
    public long h() {
        return this.f11511b;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        long j6 = this.f11510a;
        long j7 = this.f11511b;
        int i6 = (((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        k kVar = this.f11512c;
        int i7 = 0;
        if (kVar == null) {
            hashCode = 0;
        } else {
            hashCode = kVar.hashCode();
        }
        int i8 = (i6 ^ hashCode) * 1000003;
        Integer num = this.f11513d;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i9 = (i8 ^ hashCode2) * 1000003;
        String str = this.f11514e;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i10 = (i9 ^ hashCode3) * 1000003;
        List list = this.f11515f;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i11 = (i10 ^ hashCode4) * 1000003;
        p pVar = this.f11516g;
        if (pVar != null) {
            i7 = pVar.hashCode();
        }
        return i11 ^ i7;
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f11510a + ", requestUptimeMs=" + this.f11511b + ", clientInfo=" + this.f11512c + ", logSource=" + this.f11513d + ", logSourceName=" + this.f11514e + ", logEvents=" + this.f11515f + ", qosTier=" + this.f11516g + "}";
    }

    private g(long j6, long j7, k kVar, Integer num, String str, List list, p pVar) {
        this.f11510a = j6;
        this.f11511b = j7;
        this.f11512c = kVar;
        this.f11513d = num;
        this.f11514e = str;
        this.f11515f = list;
        this.f11516g = pVar;
    }
}
