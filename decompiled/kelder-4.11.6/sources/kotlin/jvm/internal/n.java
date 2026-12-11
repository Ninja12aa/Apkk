package kotlin.jvm.internal;

/* loaded from: classes.dex */
public final class n implements d {

    /* renamed from: S, reason: collision with root package name */
    public final Class f10555S;

    public n(Class jClass) {
        l.f(jClass, "jClass");
        this.f10555S = jClass;
    }

    @Override // kotlin.jvm.internal.d
    public final Class a() {
        return this.f10555S;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return l.a(this.f10555S, ((n) obj).f10555S);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10555S.hashCode();
    }

    public final String toString() {
        return this.f10555S.toString() + " (Kotlin reflection is not available)";
    }
}
