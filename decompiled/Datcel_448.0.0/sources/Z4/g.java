package Z4;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final p f8147a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8148b;

    public g(p pVar, boolean z8) {
        this.f8147a = pVar;
        this.f8148b = z8;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (gVar.f8147a.equals(this.f8147a) && gVar.f8148b == this.f8148b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f8147a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f8148b).hashCode();
    }
}
