package B;

/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: d, reason: collision with root package name */
    public static final s0 f271d = new s0(0, false, false);

    /* renamed from: e, reason: collision with root package name */
    public static final s0 f272e = new s0(500, true, false);

    /* renamed from: f, reason: collision with root package name */
    public static final s0 f273f;

    /* renamed from: a, reason: collision with root package name */
    public final long f274a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f275b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f276c;

    static {
        new s0(100L, true, false);
        f273f = new s0(0L, false, true);
    }

    public s0(long j, boolean z2, boolean z6) {
        this.f275b = z2;
        this.f274a = j;
        if (z6) {
            v0.e.b(!z2, "shouldRetry must be false when completeWithoutFailure is set to true");
        }
        this.f276c = z6;
    }
}
