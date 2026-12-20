package j9;

import java.security.PrivilegedAction;

/* loaded from: classes3.dex */
class k implements PrivilegedAction {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ ClassLoader f29767a;

    /* renamed from: b, reason: collision with root package name */
    private final /* synthetic */ String f29768b;

    k(ClassLoader classLoader, String str) {
        this.f29767a = classLoader;
        this.f29768b = str;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        ClassLoader classLoader = this.f29767a;
        return classLoader == null ? ClassLoader.getSystemResourceAsStream(this.f29768b) : classLoader.getResourceAsStream(this.f29768b);
    }
}
