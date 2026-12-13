package q;

/* loaded from: classes.dex */
public final class O0 {

    /* renamed from: a, reason: collision with root package name */
    public int f15190a;

    /* renamed from: b, reason: collision with root package name */
    public int f15191b;

    /* renamed from: c, reason: collision with root package name */
    public int f15192c;

    /* renamed from: d, reason: collision with root package name */
    public int f15193d;

    /* renamed from: e, reason: collision with root package name */
    public int f15194e;

    /* renamed from: f, reason: collision with root package name */
    public int f15195f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f15196g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f15197h;

    public final void a(int i9, int i10) {
        this.f15192c = i9;
        this.f15193d = i10;
        this.f15197h = true;
        if (this.f15196g) {
            if (i10 != Integer.MIN_VALUE) {
                this.f15190a = i10;
            }
            if (i9 != Integer.MIN_VALUE) {
                this.f15191b = i9;
                return;
            }
            return;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f15190a = i9;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f15191b = i10;
        }
    }
}
