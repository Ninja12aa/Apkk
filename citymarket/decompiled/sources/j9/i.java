package j9;

import java.security.PrivilegedAction;

/* loaded from: classes3.dex */
class i implements PrivilegedAction {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ String f29765a;

    i(String str) {
        this.f29765a = str;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        return System.getProperty(this.f29765a);
    }
}
