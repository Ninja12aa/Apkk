package G0;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2377a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2378b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2379c;

    public /* synthetic */ u(String str, int i9, String str2) {
        this.f2377a = i9;
        this.f2378b = str;
        this.f2379c = str2;
    }

    public String toString() {
        switch (this.f2377a) {
            case 0:
                return this.f2378b + ", " + this.f2379c;
            default:
                return super.toString();
        }
    }

    public u(String str) {
        this.f2377a = 3;
        this.f2378b = "LibraryVersion";
        this.f2379c = (str == null || str.length() <= 0) ? null : str;
    }
}
