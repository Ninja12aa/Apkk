package B3;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final double f381a;

    /* renamed from: b, reason: collision with root package name */
    public final double f382b;

    /* renamed from: c, reason: collision with root package name */
    public final double f383c;

    /* renamed from: d, reason: collision with root package name */
    public final double f384d;

    /* renamed from: e, reason: collision with root package name */
    public final double f385e;

    /* renamed from: f, reason: collision with root package name */
    public final double f386f;

    public a(double d4, double d6, double d7, double d8) {
        this.f381a = d4;
        this.f382b = d6;
        this.f383c = d7;
        this.f384d = d8;
        double d9 = d4 + d6;
        double d10 = 2;
        this.f385e = d9 / d10;
        this.f386f = (d7 + d8) / d10;
    }

    public final boolean a(double d4, double d6) {
        return this.f381a <= d4 && d4 <= this.f382b && this.f383c <= d6 && d6 <= this.f384d;
    }

    public final boolean b(a aVar) {
        if (aVar.f381a >= this.f382b || this.f381a >= aVar.f382b) {
            return false;
        }
        return aVar.f383c < this.f384d && this.f383c < aVar.f384d;
    }
}
