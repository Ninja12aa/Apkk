package H;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0077h {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1325a;

    public C0077h(Object obj) {
        this.f1325a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0077h) {
            return this.f1325a.equals(((C0077h) obj).f1325a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1325a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "Identifier{value=" + this.f1325a + "}";
    }
}
