package C0;

/* renamed from: C0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0016i {

    /* renamed from: a, reason: collision with root package name */
    public final float f896a;

    /* renamed from: b, reason: collision with root package name */
    public final float f897b;

    /* renamed from: c, reason: collision with root package name */
    public final long f898c;

    /* renamed from: d, reason: collision with root package name */
    public final float f899d;

    /* renamed from: e, reason: collision with root package name */
    public final long f900e;

    /* renamed from: f, reason: collision with root package name */
    public final long f901f;

    /* renamed from: g, reason: collision with root package name */
    public final float f902g;

    /* renamed from: n, reason: collision with root package name */
    public float f907n;

    /* renamed from: o, reason: collision with root package name */
    public float f908o;

    /* renamed from: h, reason: collision with root package name */
    public long f903h = -9223372036854775807L;

    /* renamed from: i, reason: collision with root package name */
    public long f904i = -9223372036854775807L;

    /* renamed from: k, reason: collision with root package name */
    public long f906k = -9223372036854775807L;
    public long l = -9223372036854775807L;

    /* renamed from: p, reason: collision with root package name */
    public float f909p = 1.0f;

    /* renamed from: q, reason: collision with root package name */
    public long f910q = -9223372036854775807L;

    /* renamed from: j, reason: collision with root package name */
    public long f905j = -9223372036854775807L;
    public long m = -9223372036854775807L;

    /* renamed from: r, reason: collision with root package name */
    public long f911r = -9223372036854775807L;

    /* renamed from: s, reason: collision with root package name */
    public long f912s = -9223372036854775807L;

    public C0016i(float f9, float f10, long j9, float f11, long j10, long j11, float f12) {
        this.f896a = f9;
        this.f897b = f10;
        this.f898c = j9;
        this.f899d = f11;
        this.f900e = j10;
        this.f901f = j11;
        this.f902g = f12;
        this.f908o = f9;
        this.f907n = f10;
    }

    public final void a() {
        long j9;
        long j10 = this.f903h;
        if (j10 != -9223372036854775807L) {
            j9 = this.f904i;
            if (j9 == -9223372036854775807L) {
                long j11 = this.f906k;
                if (j11 != -9223372036854775807L && j10 < j11) {
                    j10 = j11;
                }
                j9 = this.l;
                if (j9 == -9223372036854775807L || j10 <= j9) {
                    j9 = j10;
                }
            }
        } else {
            j9 = -9223372036854775807L;
        }
        if (this.f905j == j9) {
            return;
        }
        this.f905j = j9;
        this.m = j9;
        this.f911r = -9223372036854775807L;
        this.f912s = -9223372036854775807L;
        this.f910q = -9223372036854775807L;
    }
}
