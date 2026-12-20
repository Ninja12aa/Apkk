package x3;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final Object f36074a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f36075b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f36076c;

    public x(Object obj, Object obj2, Object obj3) {
        this.f36074a = obj;
        this.f36075b = obj2;
        this.f36076c = obj3;
    }

    private static boolean a(Object obj, Object obj2) {
        return obj != null ? obj.equals(obj2) : obj2 == null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x.class != obj.getClass()) {
            return false;
        }
        x xVar = (x) obj;
        return a(this.f36074a, xVar.f36074a) && a(this.f36075b, xVar.f36075b) && a(this.f36076c, xVar.f36076c);
    }

    public int hashCode() {
        Object obj = this.f36074a;
        int hashCode = obj != null ? obj.hashCode() : 0;
        Object obj2 = this.f36075b;
        int hashCode2 = hashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        Object obj3 = this.f36076c;
        return hashCode2 ^ (obj3 != null ? obj3.hashCode() : 0);
    }

    public String toString() {
        return String.format("[%s;%s;%s]", this.f36074a, this.f36075b, this.f36076c);
    }
}
