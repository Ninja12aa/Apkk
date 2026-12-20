package p107gc;

import java.security.AccessController;
import java.security.PrivilegedAction;

/* JADX INFO: renamed from: gc.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2851z1 {

    /* JADX INFO: renamed from: gc.z1$a */
    public class a implements PrivilegedAction {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f28542a;

        public a(String str) {
            this.f28542a = str;
        }

        @Override // java.security.PrivilegedAction
        public final Object run() {
            try {
                return Class.forName(this.f28542a);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public static Class a(Class cls, String str) {
        try {
            ClassLoader classLoader = cls.getClassLoader();
            return classLoader != null ? classLoader.loadClass(str) : (Class) AccessController.doPrivileged(new a(str));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
