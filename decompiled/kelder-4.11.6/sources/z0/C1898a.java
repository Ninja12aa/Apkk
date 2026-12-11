package z0;

/* renamed from: z0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1898a {

    /* renamed from: a, reason: collision with root package name */
    public int f12674a;

    /* renamed from: b, reason: collision with root package name */
    public int f12675b;

    /* renamed from: c, reason: collision with root package name */
    public float f12676c;

    /* renamed from: d, reason: collision with root package name */
    public float f12677d;

    /* renamed from: e, reason: collision with root package name */
    public long f12678e;

    /* renamed from: f, reason: collision with root package name */
    public long f12679f;

    /* renamed from: g, reason: collision with root package name */
    public long f12680g;

    /* renamed from: h, reason: collision with root package name */
    public float f12681h;

    /* renamed from: i, reason: collision with root package name */
    public int f12682i;

    public final float a(long j) {
        if (j < this.f12678e) {
            return 0.0f;
        }
        long j6 = this.f12680g;
        if (j6 < 0 || j < j6) {
            return c.b((j - r0) / this.f12674a, 0.0f, 1.0f) * 0.5f;
        }
        float f6 = this.f12681h;
        return (c.b((j - j6) / this.f12682i, 0.0f, 1.0f) * f6) + (1.0f - f6);
    }
}
