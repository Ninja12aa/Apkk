package n;

/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public int f11181a;

    /* renamed from: b, reason: collision with root package name */
    public int f11182b;

    /* renamed from: c, reason: collision with root package name */
    public int f11183c;

    /* renamed from: d, reason: collision with root package name */
    public int f11184d;

    /* renamed from: e, reason: collision with root package name */
    public int f11185e;

    /* renamed from: f, reason: collision with root package name */
    public int f11186f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11187g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f11188h;

    public final void a(int i5, int i6) {
        this.f11183c = i5;
        this.f11184d = i6;
        this.f11188h = true;
        if (this.f11187g) {
            if (i6 != Integer.MIN_VALUE) {
                this.f11181a = i6;
            }
            if (i5 != Integer.MIN_VALUE) {
                this.f11182b = i5;
                return;
            }
            return;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f11181a = i5;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f11182b = i6;
        }
    }
}
