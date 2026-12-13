package E0;

/* renamed from: E0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0041f {

    /* renamed from: d, reason: collision with root package name */
    public static final C0041f f1917d = new C0040e().a();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f1918a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f1919b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1920c;

    public C0041f(C0040e c0040e) {
        this.f1918a = c0040e.f1914a;
        this.f1919b = c0040e.f1915b;
        this.f1920c = c0040e.f1916c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0041f.class != obj.getClass()) {
            return false;
        }
        C0041f c0041f = (C0041f) obj;
        return this.f1918a == c0041f.f1918a && this.f1919b == c0041f.f1919b && this.f1920c == c0041f.f1920c;
    }

    public final int hashCode() {
        return ((this.f1918a ? 1 : 0) << 2) + ((this.f1919b ? 1 : 0) << 1) + (this.f1920c ? 1 : 0);
    }
}
