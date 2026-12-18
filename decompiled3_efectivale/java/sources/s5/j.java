package s5;

import kotlin.jvm.internal.ClassBasedDeclarationContainer;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class j implements ClassBasedDeclarationContainer {

    /* renamed from: b, reason: collision with root package name */
    private final Class f14603b;

    /* renamed from: e, reason: collision with root package name */
    private final String f14604e;

    public j(Class cls, String str) {
        h.f(cls, "jClass");
        h.f(str, "moduleName");
        this.f14603b = cls;
        this.f14604e = str;
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public Class b() {
        return this.f14603b;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof j) && h.a(b(), ((j) obj).b())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return b().hashCode();
    }

    public String toString() {
        return b().toString() + " (Kotlin reflection is not available)";
    }
}
