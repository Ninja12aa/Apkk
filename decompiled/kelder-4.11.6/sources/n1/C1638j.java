package n1;

import java.util.List;

/* renamed from: n1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1638j {

    /* renamed from: a, reason: collision with root package name */
    public final Object f11304a;

    public C1638j(List list) {
        this.f11304a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C1638j.class.equals(obj.getClass())) {
            return false;
        }
        return this.f11304a.equals(((C1638j) obj).f11304a);
    }

    public final int hashCode() {
        return this.f11304a.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object] */
    public final String toString() {
        return G4.k.p(this.f11304a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
