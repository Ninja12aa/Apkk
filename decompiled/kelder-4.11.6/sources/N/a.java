package N;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final O.b f2480a;

    /* renamed from: b, reason: collision with root package name */
    public final O.b f2481b;

    public a(O.b bVar, O.b bVar2) {
        this.f2480a = bVar;
        this.f2481b = bVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f2480a.equals(aVar.f2480a) && this.f2481b.equals(aVar.f2481b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2480a.hashCode() ^ 1000003) * 1000003) ^ this.f2481b.hashCode();
    }

    public final String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f2480a + ", secondaryOutConfig=" + this.f2481b + "}";
    }
}
