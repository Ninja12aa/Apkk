package k9;

import java.io.File;
import java.security.PrivilegedAction;

/* loaded from: classes3.dex */
class g implements PrivilegedAction {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ File f30200a;

    g(File file) {
        this.f30200a = file;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        return this.f30200a.exists() ? Boolean.TRUE : Boolean.FALSE;
    }
}
