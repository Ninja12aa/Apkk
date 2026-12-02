package d1;

import d1.l;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class f extends l {

    /* renamed from: a, reason: collision with root package name */
    private final long f11499a;

    /* renamed from: b, reason: collision with root package name */
    private final Integer f11500b;

    /* renamed from: c, reason: collision with root package name */
    private final long f11501c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f11502d;

    /* renamed from: e, reason: collision with root package name */
    private final String f11503e;

    /* renamed from: f, reason: collision with root package name */
    private final long f11504f;

    /* renamed from: g, reason: collision with root package name */
    private final o f11505g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static final class b extends l.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f11506a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f11507b;

        /* renamed from: c, reason: collision with root package name */
        private Long f11508c;

        /* renamed from: d, reason: collision with root package name */
        private byte[] f11509d;

        /* renamed from: e, reason: collision with root package name */
        private String f11510e;

        /* renamed from: f, reason: collision with root package name */
        private Long f11511f;

        /* renamed from: g, reason: collision with root package name */
        private o f11512g;

        @Override // d1.l.a
        public l a() {
            String str = "";
            if (this.f11506a == null) {
                str = " eventTimeMs";
            }
            if (this.f11508c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f11511f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f11506a.longValue(), this.f11507b, this.f11508c.longValue(), this.f11509d, this.f11510e, this.f11511f.longValue(), this.f11512g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // d1.l.a
        public l.a b(Integer num) {
            this.f11507b = num;
            return this;
        }

        @Override // d1.l.a
        public l.a c(long j6) {
            this.f11506a = Long.valueOf(j6);
            return this;
        }

        @Override // d1.l.a
        public l.a d(long j6) {
            this.f11508c = Long.valueOf(j6);
            return this;
        }

        @Override // d1.l.a
        public l.a e(o oVar) {
            this.f11512g = oVar;
            return this;
        }

        @Override // d1.l.a
        l.a f(byte[] bArr) {
            this.f11509d = bArr;
            return this;
        }

        @Override // d1.l.a
        l.a g(String str) {
            this.f11510e = str;
            return this;
        }

        @Override // d1.l.a
        public l.a h(long j6) {
            this.f11511f = Long.valueOf(j6);
            return this;
        }
    }

    @Override // d1.l
    public Integer b() {
        return this.f11500b;
    }

    @Override // d1.l
    public long c() {
        return this.f11499a;
    }

    @Override // d1.l
    public long d() {
        return this.f11501c;
    }

    @Override // d1.l
    public o e() {
        return this.f11505g;
    }

    public boolean equals(Object obj) {
        Integer num;
        byte[] f6;
        String str;
        o oVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f11499a == lVar.c() && ((num = this.f11500b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.f11501c == lVar.d()) {
                byte[] bArr = this.f11502d;
                if (lVar instanceof f) {
                    f6 = ((f) lVar).f11502d;
                } else {
                    f6 = lVar.f();
                }
                if (Arrays.equals(bArr, f6) && ((str = this.f11503e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f11504f == lVar.h() && ((oVar = this.f11505g) != null ? oVar.equals(lVar.e()) : lVar.e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // d1.l
    public byte[] f() {
        return this.f11502d;
    }

    @Override // d1.l
    public String g() {
        return this.f11503e;
    }

    @Override // d1.l
    public long h() {
        return this.f11504f;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        long j6 = this.f11499a;
        int i6 = (((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f11500b;
        int i7 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        long j7 = this.f11501c;
        int hashCode3 = (((((i6 ^ hashCode) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f11502d)) * 1000003;
        String str = this.f11503e;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        long j8 = this.f11504f;
        int i8 = (((hashCode3 ^ hashCode2) * 1000003) ^ ((int) ((j8 >>> 32) ^ j8))) * 1000003;
        o oVar = this.f11505g;
        if (oVar != null) {
            i7 = oVar.hashCode();
        }
        return i8 ^ i7;
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f11499a + ", eventCode=" + this.f11500b + ", eventUptimeMs=" + this.f11501c + ", sourceExtension=" + Arrays.toString(this.f11502d) + ", sourceExtensionJsonProto3=" + this.f11503e + ", timezoneOffsetSeconds=" + this.f11504f + ", networkConnectionInfo=" + this.f11505g + "}";
    }

    private f(long j6, Integer num, long j7, byte[] bArr, String str, long j8, o oVar) {
        this.f11499a = j6;
        this.f11500b = num;
        this.f11501c = j7;
        this.f11502d = bArr;
        this.f11503e = str;
        this.f11504f = j8;
        this.f11505g = oVar;
    }
}
