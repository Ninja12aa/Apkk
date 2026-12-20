package k9;

import java.security.PrivilegedAction;

/* loaded from: classes3.dex */
class d implements PrivilegedAction {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ String f30196a;

    d(String str) {
        this.f30196a = str;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        return System.getProperty(this.f30196a);
    }
}
