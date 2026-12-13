package H1;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final a1.I f2715a;

    /* renamed from: b, reason: collision with root package name */
    public long f2716b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2717c;

    /* renamed from: d, reason: collision with root package name */
    public int f2718d;

    /* renamed from: e, reason: collision with root package name */
    public long f2719e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f2720f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f2721g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f2722h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2723i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2724j;

    /* renamed from: k, reason: collision with root package name */
    public long f2725k;
    public long l;
    public boolean m;

    public r(a1.I i9) {
        this.f2715a = i9;
    }

    public final void a(int i9) {
        long j9 = this.l;
        if (j9 != -9223372036854775807L) {
            long j10 = this.f2716b;
            long j11 = this.f2725k;
            if (j10 == j11) {
                return;
            }
            int i10 = (int) (j10 - j11);
            this.f2715a.b(j9, this.m ? 1 : 0, i10, i9, null);
        }
    }
}
