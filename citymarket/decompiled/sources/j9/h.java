package j9;

import java.security.PrivilegedAction;

/* loaded from: classes3.dex */
class h implements PrivilegedAction {
    h() {
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            return Thread.currentThread().getContextClassLoader();
        } catch (SecurityException unused) {
            return null;
        }
    }
}
