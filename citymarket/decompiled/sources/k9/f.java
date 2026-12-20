package k9;

import java.security.PrivilegedAction;

/* loaded from: classes3.dex */
class f implements PrivilegedAction {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ ClassLoader f30198a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f30199b;

    f(ClassLoader classLoader, String str) {
        this.f30198a = classLoader;
        this.f30199b = str;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        ClassLoader classLoader = this.f30198a;
        return classLoader == null ? ClassLoader.getSystemResourceAsStream(this.f30199b) : classLoader.getResourceAsStream(this.f30199b);
    }
}
