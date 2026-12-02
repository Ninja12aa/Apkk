package w3;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final r f13963a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13964b;

    public g(r rVar, boolean z3) {
        this.f13963a = rVar;
        this.f13964b = z3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (gVar.f13963a.equals(this.f13963a) && gVar.f13964b == this.f13964b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f13963a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f13964b).hashCode();
    }
}
