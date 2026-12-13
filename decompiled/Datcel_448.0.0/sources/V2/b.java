package V2;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f7027a;

    public b(Integer num) {
        this.f7027a = num;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        Integer num = this.f7027a;
        return num == null ? bVar.f7027a == null : num.equals(bVar.f7027a);
    }

    public final int hashCode() {
        Integer num = this.f7027a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return "ProductData{productId=" + this.f7027a + "}";
    }
}
