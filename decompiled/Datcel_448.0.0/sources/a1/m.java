package a1;

/* loaded from: classes.dex */
public class m implements C {

    /* renamed from: a, reason: collision with root package name */
    public final long f8358a;

    /* renamed from: b, reason: collision with root package name */
    public final long f8359b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8360c;

    /* renamed from: d, reason: collision with root package name */
    public final long f8361d;

    /* renamed from: e, reason: collision with root package name */
    public final int f8362e;

    /* renamed from: f, reason: collision with root package name */
    public final long f8363f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f8364g;

    public m(long j9, long j10, int i9, int i10, boolean z8) {
        this.f8358a = j9;
        this.f8359b = j10;
        this.f8360c = i10 == -1 ? 1 : i10;
        this.f8362e = i9;
        this.f8364g = z8;
        if (j9 == -1) {
            this.f8361d = -1L;
            this.f8363f = -9223372036854775807L;
        } else {
            long j11 = j9 - j10;
            this.f8361d = j11;
            this.f8363f = (Math.max(0L, j11) * 8000000) / i9;
        }
    }

    @Override // a1.C
    public final boolean g() {
        return this.f8361d != -1 || this.f8364g;
    }

    @Override // a1.C
    public final B h(long j9) {
        long j10 = this.f8361d;
        long j11 = this.f8359b;
        if (j10 == -1 && !this.f8364g) {
            D d4 = new D(0L, j11);
            return new B(d4, d4);
        }
        int i9 = this.f8362e;
        long j12 = this.f8360c;
        long j13 = (((i9 * j9) / 8000000) / j12) * j12;
        if (j10 != -1) {
            j13 = Math.min(j13, j10 - j12);
        }
        long max = Math.max(j13, 0L) + j11;
        long max2 = (Math.max(0L, max - j11) * 8000000) / i9;
        D d7 = new D(max2, max);
        if (j10 != -1 && max2 < j9) {
            long j14 = max + j12;
            if (j14 < this.f8358a) {
                return new B(d7, new D((Math.max(0L, j14 - j11) * 8000000) / i9, j14));
            }
        }
        return new B(d7, d7);
    }

    @Override // a1.C
    public final long k() {
        return this.f8363f;
    }
}
