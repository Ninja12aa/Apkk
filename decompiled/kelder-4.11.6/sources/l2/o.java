package l2;

/* loaded from: classes.dex */
public final class o extends z {

    /* renamed from: a, reason: collision with root package name */
    public final m f10671a;

    public o(m mVar) {
        this.f10671a = mVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        Object obj2 = y.f10695S;
        ((o) zVar).getClass();
        return obj2.equals(obj2) && this.f10671a.equals(((o) zVar).f10671a);
    }

    public final int hashCode() {
        return ((y.f10695S.hashCode() ^ 1000003) * 1000003) ^ this.f10671a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + y.f10695S + ", androidClientInfo=" + this.f10671a + "}";
    }
}
