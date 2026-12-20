package aa;

/* loaded from: classes3.dex */
public final class m implements d {

    /* renamed from: a, reason: collision with root package name */
    private final Class f543a;

    /* renamed from: b, reason: collision with root package name */
    private final String f544b;

    public m(Class cls, String str) {
        k.f(cls, "jClass");
        k.f(str, "moduleName");
        this.f543a = cls;
        this.f544b = str;
    }

    @Override // aa.d
    public Class a() {
        return this.f543a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof m) && k.a(a(), ((m) obj).a());
    }

    public int hashCode() {
        return a().hashCode();
    }

    public String toString() {
        return a().toString() + " (Kotlin reflection is not available)";
    }
}
