package j9;

import java.io.File;
import java.security.PrivilegedAction;

/* loaded from: classes3.dex */
class l implements PrivilegedAction {

    /* renamed from: a, reason: collision with root package name */
    private final /* synthetic */ File f29769a;

    l(File file) {
        this.f29769a = file;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        return this.f29769a.exists() ? Boolean.TRUE : Boolean.FALSE;
    }
}
