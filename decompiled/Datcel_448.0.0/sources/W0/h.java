package W0;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f7205a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7206b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7207c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7208d;

    public h(int i9, int i10, int i11, int i12) {
        this.f7205a = i9;
        this.f7206b = i10;
        this.f7207c = i11;
        this.f7208d = i12;
    }

    public final boolean a(int i9) {
        if (i9 == 1) {
            if (this.f7205a - this.f7206b <= 1) {
                return false;
            }
        } else if (this.f7207c - this.f7208d <= 1) {
            return false;
        }
        return true;
    }
}
