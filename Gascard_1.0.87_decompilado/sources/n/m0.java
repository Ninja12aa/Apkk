package n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public int f11977a;

    /* renamed from: b, reason: collision with root package name */
    public int f11978b;

    /* renamed from: c, reason: collision with root package name */
    public int f11979c;

    /* renamed from: d, reason: collision with root package name */
    public int f11980d;

    /* renamed from: e, reason: collision with root package name */
    public int f11981e;

    /* renamed from: f, reason: collision with root package name */
    public int f11982f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11983g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f11984h;

    public final void a(int i6, int i7) {
        this.f11979c = i6;
        this.f11980d = i7;
        this.f11984h = true;
        if (this.f11983g) {
            if (i7 != Integer.MIN_VALUE) {
                this.f11977a = i7;
            }
            if (i6 != Integer.MIN_VALUE) {
                this.f11978b = i6;
                return;
            }
            return;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f11977a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f11978b = i7;
        }
    }
}
