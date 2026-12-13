package X2;

/* loaded from: classes.dex */
public final class j extends q {

    /* renamed from: a, reason: collision with root package name */
    public final h f7387a;

    public j(h hVar) {
        this.f7387a = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        Object obj2 = p.f7404a;
        ((j) qVar).getClass();
        return obj2.equals(obj2) && this.f7387a.equals(((j) qVar).f7387a);
    }

    public final int hashCode() {
        return ((p.f7404a.hashCode() ^ 1000003) * 1000003) ^ this.f7387a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + p.f7404a + ", androidClientInfo=" + this.f7387a + "}";
    }
}
