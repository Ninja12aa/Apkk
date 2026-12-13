package V2;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final K5.e f7025a;

    /* renamed from: b, reason: collision with root package name */
    public final b f7026b;

    public a(K5.e eVar, b bVar) {
        this.f7025a = eVar;
        this.f7026b = bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        aVar.getClass();
        if (!this.f7025a.equals(aVar.f7025a)) {
            return false;
        }
        Object obj2 = d.f7029a;
        if (obj2.equals(obj2)) {
            return this.f7026b.equals(aVar.f7026b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7026b.hashCode() ^ (((((1000003 * 1000003) ^ this.f7025a.hashCode()) * 1000003) ^ d.f7029a.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f7025a + ", priority=" + d.f7029a + ", productData=" + this.f7026b + "}";
    }
}
