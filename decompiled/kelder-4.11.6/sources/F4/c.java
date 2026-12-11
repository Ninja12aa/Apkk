package F4;

/* loaded from: classes.dex */
public final class c implements Comparable {

    /* renamed from: T, reason: collision with root package name */
    public static final c f1642T = new c();

    /* renamed from: S, reason: collision with root package name */
    public final int f1643S = 131850;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c other = (c) obj;
        kotlin.jvm.internal.l.f(other, "other");
        return this.f1643S - other.f1643S;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        c cVar = obj instanceof c ? (c) obj : null;
        return cVar != null && this.f1643S == cVar.f1643S;
    }

    public final int hashCode() {
        return this.f1643S;
    }

    public final String toString() {
        return "2.3.10";
    }
}
