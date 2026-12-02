package s5;

import kotlin.jvm.internal.ClassBasedDeclarationContainer;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j implements ClassBasedDeclarationContainer {

    /* renamed from: b, reason: collision with root package name */
    private final Class f14605b;

    /* renamed from: e, reason: collision with root package name */
    private final String f14606e;

    public j(Class cls, String str) {
        h.f(cls, "jClass");
        h.f(str, "moduleName");
        this.f14605b = cls;
        this.f14606e = str;
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    public Class b() {
        return this.f14605b;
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
