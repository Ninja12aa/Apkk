package X;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f7296a;

    /* renamed from: b, reason: collision with root package name */
    public int f7297b;

    /* renamed from: c, reason: collision with root package name */
    public float f7298c;

    /* renamed from: d, reason: collision with root package name */
    public float f7299d;

    /* renamed from: e, reason: collision with root package name */
    public long f7300e;

    /* renamed from: f, reason: collision with root package name */
    public long f7301f;

    /* renamed from: g, reason: collision with root package name */
    public long f7302g;

    /* renamed from: h, reason: collision with root package name */
    public float f7303h;

    /* renamed from: i, reason: collision with root package name */
    public int f7304i;

    public final float a(long j9) {
        if (j9 < this.f7300e) {
            return 0.0f;
        }
        long j10 = this.f7302g;
        if (j10 < 0 || j9 < j10) {
            return d.b((j9 - r0) / this.f7296a, 0.0f, 1.0f) * 0.5f;
        }
        float f9 = this.f7303h;
        return (d.b((j9 - j10) / this.f7304i, 0.0f, 1.0f) * f9) + (1.0f - f9);
    }
}
