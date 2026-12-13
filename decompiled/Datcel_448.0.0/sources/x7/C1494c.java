package x7;

/* renamed from: x7.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1494c implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final C1494c f17656b = new C1494c();

    /* renamed from: a, reason: collision with root package name */
    public final int f17657a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1494c other = (C1494c) obj;
        kotlin.jvm.internal.k.f(other, "other");
        return this.f17657a - other.f17657a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C1494c c1494c = obj instanceof C1494c ? (C1494c) obj : null;
        return c1494c != null && this.f17657a == c1494c.f17657a;
    }

    public final int hashCode() {
        return this.f17657a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
