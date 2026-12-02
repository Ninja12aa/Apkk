package Y1;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f5277a;

    /* renamed from: b, reason: collision with root package name */
    public final d f5278b;

    /* renamed from: c, reason: collision with root package name */
    public final b f5279c;

    public a(Object obj, d dVar, b bVar) {
        if (obj != null) {
            this.f5277a = obj;
            if (dVar != null) {
                this.f5278b = dVar;
                this.f5279c = bVar;
                return;
            }
            throw new NullPointerException("Null priority");
        }
        throw new NullPointerException("Null payload");
    }

    public final boolean equals(Object obj) {
        b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            b bVar2 = aVar.f5279c;
            if (this.f5277a.equals(aVar.f5277a) && this.f5278b.equals(aVar.f5278b) && ((bVar = this.f5279c) != null ? bVar.equals(bVar2) : bVar2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = ((((1000003 * 1000003) ^ this.f5277a.hashCode()) * 1000003) ^ this.f5278b.hashCode()) * 1000003;
        b bVar = this.f5279c;
        if (bVar == null) {
            hashCode = 0;
        } else {
            hashCode = bVar.hashCode();
        }
        return hashCode ^ hashCode2;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f5277a + ", priority=" + this.f5278b + ", productData=" + this.f5279c + "}";
    }
}
