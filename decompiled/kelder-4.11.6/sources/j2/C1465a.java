package j2;

/* renamed from: j2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1465a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10261a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC1468d f10262b;

    /* renamed from: c, reason: collision with root package name */
    public final C1466b f10263c;

    public C1465a(Object obj, EnumC1468d enumC1468d, C1466b c1466b) {
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f10261a = obj;
        this.f10262b = enumC1468d;
        this.f10263c = c1466b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1465a) {
            C1465a c1465a = (C1465a) obj;
            c1465a.getClass();
            if (this.f10261a.equals(c1465a.f10261a) && this.f10262b.equals(c1465a.f10262b)) {
                C1466b c1466b = c1465a.f10263c;
                C1466b c1466b2 = this.f10263c;
                if (c1466b2 != null ? c1466b2.equals(c1466b) : c1466b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((1000003 * 1000003) ^ this.f10261a.hashCode()) * 1000003) ^ this.f10262b.hashCode()) * 1000003;
        C1466b c1466b = this.f10263c;
        return (hashCode ^ (c1466b == null ? 0 : c1466b.hashCode())) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f10261a + ", priority=" + this.f10262b + ", productData=" + this.f10263c + ", eventContext=null}";
    }
}
