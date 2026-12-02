package f4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0959a {

    /* renamed from: a, reason: collision with root package name */
    public final double f7490a;

    /* renamed from: b, reason: collision with root package name */
    public final double f7491b;

    /* renamed from: c, reason: collision with root package name */
    public final double f7492c;

    /* renamed from: d, reason: collision with root package name */
    public final double f7493d;

    /* renamed from: e, reason: collision with root package name */
    public final double f7494e;

    /* renamed from: f, reason: collision with root package name */
    public final double f7495f;

    public C0959a(double d6, double d7, double d8, double d9) {
        this.f7490a = d6;
        this.f7491b = d7;
        this.f7492c = d8;
        this.f7493d = d9;
        double d10 = d6 + d7;
        double d11 = 2;
        this.f7494e = d10 / d11;
        this.f7495f = (d8 + d9) / d11;
    }

    public final boolean a(double d6, double d7) {
        if (this.f7490a <= d6 && d6 <= this.f7491b && this.f7492c <= d7 && d7 <= this.f7493d) {
            return true;
        }
        return false;
    }

    public final boolean b(C0959a c0959a) {
        double d6 = c0959a.f7490a;
        double d7 = c0959a.f7491b;
        double d8 = c0959a.f7492c;
        double d9 = c0959a.f7493d;
        if (d6 < this.f7491b && this.f7490a < d7 && d8 < this.f7493d && this.f7492c < d9) {
            return true;
        }
        return false;
    }
}
