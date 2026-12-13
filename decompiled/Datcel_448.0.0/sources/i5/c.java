package i5;

import a1.C0355g;
import j5.C0869g;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final C0355g f12560b = new C0355g(19);

    /* renamed from: c, reason: collision with root package name */
    public static final Y7.b f12561c = new Y7.b(20);

    /* renamed from: d, reason: collision with root package name */
    public static final C0869g f12562d = new C0869g(Boolean.TRUE);

    /* renamed from: e, reason: collision with root package name */
    public static final C0869g f12563e = new C0869g(Boolean.FALSE);

    /* renamed from: a, reason: collision with root package name */
    public final C0869g f12564a;

    public c() {
        this.f12564a = C0869g.f13392d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f12564a.equals(((c) obj).f12564a);
    }

    public final int hashCode() {
        return this.f12564a.hashCode();
    }

    public final String toString() {
        return "{PruneForest:" + this.f12564a.toString() + "}";
    }

    public c(C0869g c0869g) {
        this.f12564a = c0869g;
    }
}
