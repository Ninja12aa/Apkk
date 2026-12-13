package kotlin.jvm.internal;

/* loaded from: classes.dex */
public final class m implements d {

    /* renamed from: a, reason: collision with root package name */
    public final Class f13726a;

    public m(Class jClass) {
        k.f(jClass, "jClass");
        this.f13726a = jClass;
    }

    @Override // kotlin.jvm.internal.d
    public final Class a() {
        return this.f13726a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return k.a(this.f13726a, ((m) obj).f13726a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f13726a.hashCode();
    }

    public final String toString() {
        return this.f13726a + " (Kotlin reflection is not available)";
    }
}
