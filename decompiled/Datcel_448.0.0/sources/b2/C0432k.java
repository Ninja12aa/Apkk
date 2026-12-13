package b2;

import java.util.List;

/* renamed from: b2.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0432k {

    /* renamed from: a, reason: collision with root package name */
    public final Object f9388a;

    public C0432k(List list) {
        this.f9388a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C0432k.class.equals(obj.getClass())) {
            return false;
        }
        return this.f9388a.equals(((C0432k) obj).f9388a);
    }

    public final int hashCode() {
        return this.f9388a.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Iterable, java.lang.Object] */
    public final String toString() {
        return y7.g.T(this.f9388a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", null, 56);
    }
}
