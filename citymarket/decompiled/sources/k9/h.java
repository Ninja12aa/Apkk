package k9;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.security.AccessController;
import java.security.PrivilegedActionException;

/* loaded from: classes3.dex */
abstract class h {
    static boolean a(File file) {
        return ((Boolean) AccessController.doPrivileged(new g(file))).booleanValue();
    }

    static ClassLoader b() {
        return (ClassLoader) AccessController.doPrivileged(new c());
    }

    static FileInputStream c(File file) {
        try {
            return (FileInputStream) AccessController.doPrivileged(new e(file));
        } catch (PrivilegedActionException e10) {
            throw ((FileNotFoundException) e10.getException());
        }
    }

    static InputStream d(ClassLoader classLoader, String str) {
        return (InputStream) AccessController.doPrivileged(new f(classLoader, str));
    }

    static String e(String str) {
        return (String) AccessController.doPrivileged(new d(str));
    }
}
