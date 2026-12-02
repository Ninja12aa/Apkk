package Q;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final R.b f3830a;

    /* renamed from: b, reason: collision with root package name */
    public final R.b f3831b;

    public a(R.b bVar, R.b bVar2) {
        this.f3830a = bVar;
        this.f3831b = bVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f3830a.equals(aVar.f3830a) && this.f3831b.equals(aVar.f3831b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f3830a.hashCode() ^ 1000003) * 1000003) ^ this.f3831b.hashCode();
    }

    public final String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f3830a + ", secondaryOutConfig=" + this.f3831b + "}";
    }
}
