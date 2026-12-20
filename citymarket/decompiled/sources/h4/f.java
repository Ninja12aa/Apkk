package h4;

import aa.g;
import aa.k;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: j, reason: collision with root package name */
    public static final a f28671j = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final long f28672a;

    /* renamed from: b, reason: collision with root package name */
    private final long f28673b;

    /* renamed from: c, reason: collision with root package name */
    private final long f28674c;

    /* renamed from: d, reason: collision with root package name */
    private final long f28675d;

    /* renamed from: e, reason: collision with root package name */
    private final int f28676e;

    /* renamed from: f, reason: collision with root package name */
    private final int f28677f;

    /* renamed from: g, reason: collision with root package name */
    private final float f28678g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f28679h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f28680i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final f a() {
            return new f(0L, 1000L, 1000L, 0L, 0, 100, 0.0f, false, false);
        }
    }

    public f(long j10, long j11, long j12, long j13, int i10, int i11, float f10, boolean z10, boolean z11) {
        this.f28672a = j10;
        this.f28673b = j11;
        this.f28674c = j12;
        this.f28675d = j13;
        this.f28676e = i10;
        this.f28677f = i11;
        this.f28678g = f10;
        this.f28679h = z10;
        this.f28680i = z11;
    }

    public final long a() {
        return this.f28672a;
    }

    public final long b() {
        return this.f28673b;
    }

    public final boolean c() {
        return this.f28680i;
    }

    public final long d() {
        return this.f28674c;
    }

    public final long e() {
        return this.f28675d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f28672a == fVar.f28672a && this.f28673b == fVar.f28673b && this.f28674c == fVar.f28674c && this.f28675d == fVar.f28675d && this.f28676e == fVar.f28676e && this.f28677f == fVar.f28677f && k.a(Float.valueOf(this.f28678g), Float.valueOf(fVar.f28678g)) && this.f28679h == fVar.f28679h && this.f28680i == fVar.f28680i;
    }

    public final int f() {
        return this.f28676e;
    }

    public final int g() {
        return this.f28677f;
    }

    public final float h() {
        return this.f28678g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int a10 = ((((((((((((e.a(this.f28672a) * 31) + e.a(this.f28673b)) * 31) + e.a(this.f28674c)) * 31) + e.a(this.f28675d)) * 31) + this.f28676e) * 31) + this.f28677f) * 31) + Float.floatToIntBits(this.f28678g)) * 31;
        boolean z10 = this.f28679h;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        int i11 = (a10 + i10) * 31;
        boolean z11 = this.f28680i;
        return i11 + (z11 ? 1 : z11 ? 1 : 0);
    }

    public final boolean i() {
        return this.f28679h;
    }

    public String toString() {
        return "LocationRequestParameters(expirationTime=" + this.f28672a + ", fastestInterval=" + this.f28673b + ", interval=" + this.f28674c + ", maxWaitTime=" + this.f28675d + ", numUpdates=" + this.f28676e + ", priority=" + this.f28677f + ", smallestDisplacement=" + this.f28678g + ", useForegroundService=" + this.f28679h + ", includeHeadingSpeed=" + this.f28680i + PolyshapeWriter.KEY_ARG_END;
    }
}
