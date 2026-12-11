package v0;

import java.util.Objects;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Object f12236a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12237b;

    public b(Object obj, Object obj2) {
        this.f12236a = obj;
        this.f12237b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(bVar.f12236a, this.f12236a) && Objects.equals(bVar.f12237b, this.f12237b);
    }

    public final int hashCode() {
        Object obj = this.f12236a;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f12237b;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "Pair{" + this.f12236a + " " + this.f12237b + "}";
    }
}
