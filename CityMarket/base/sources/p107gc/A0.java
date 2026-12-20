package p107gc;

import java.security.AccessControlException;
import java.security.AccessController;

/* JADX INFO: loaded from: classes3.dex */
public final class A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f27615a = new ThreadLocal();

    public static boolean a() {
        try {
            String str = (String) AccessController.doPrivileged(new C2850z0("org.spongycastle.asn1.allow_unsafe_integer"));
            if (str != null) {
                return "true".equals(L.b(str));
            }
        } catch (AccessControlException unused) {
        }
        return false;
    }
}
