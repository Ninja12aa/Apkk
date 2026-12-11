package j2;

/* renamed from: j2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1466b {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f10264a;

    public C1466b(Integer num) {
        this.f10264a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1466b)) {
            return false;
        }
        C1466b c1466b = (C1466b) obj;
        Integer num = this.f10264a;
        return num == null ? c1466b.f10264a == null : num.equals(c1466b.f10264a);
    }

    public final int hashCode() {
        Integer num = this.f10264a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f10264a + "}";
    }
}
