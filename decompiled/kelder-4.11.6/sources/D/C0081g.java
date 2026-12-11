package D;

/* renamed from: D.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0081g {

    /* renamed from: a, reason: collision with root package name */
    public final Object f1111a;

    public C0081g(Object obj) {
        this.f1111a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0081g)) {
            return false;
        }
        return this.f1111a.equals(((C0081g) obj).f1111a);
    }

    public final int hashCode() {
        return this.f1111a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "Identifier{value=" + this.f1111a + "}";
    }
}
