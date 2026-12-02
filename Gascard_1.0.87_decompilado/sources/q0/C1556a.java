package q0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: q0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1556a {

    /* renamed from: a, reason: collision with root package name */
    public int f12376a;

    /* renamed from: b, reason: collision with root package name */
    public int f12377b;

    /* renamed from: c, reason: collision with root package name */
    public float f12378c;

    /* renamed from: d, reason: collision with root package name */
    public float f12379d;

    /* renamed from: e, reason: collision with root package name */
    public long f12380e;

    /* renamed from: f, reason: collision with root package name */
    public long f12381f;

    /* renamed from: g, reason: collision with root package name */
    public long f12382g;

    /* renamed from: h, reason: collision with root package name */
    public float f12383h;

    /* renamed from: i, reason: collision with root package name */
    public int f12384i;

    public final float a(long j) {
        long j6 = this.f12380e;
        if (j < j6) {
            return 0.0f;
        }
        long j7 = this.f12382g;
        if (j7 >= 0 && j >= j7) {
            float f2 = this.f12383h;
            return (d.b(((float) (j - j7)) / this.f12384i, 0.0f, 1.0f) * f2) + (1.0f - f2);
        }
        return d.b(((float) (j - j6)) / this.f12376a, 0.0f, 1.0f) * 0.5f;
    }
}
