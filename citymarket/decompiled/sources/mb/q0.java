package mb;

import java.util.Properties;

/* loaded from: classes3.dex */
abstract class q0 {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f31398a = c();

    /* renamed from: b, reason: collision with root package name */
    private static Properties f31399b = null;

    /* renamed from: c, reason: collision with root package name */
    private static long f31400c = -1;

    static ClassLoader a() {
        ClassLoader a10 = x0.a();
        ClassLoader c10 = x0.c();
        for (ClassLoader classLoader = c10; a10 != classLoader; classLoader = x0.b(classLoader)) {
            if (classLoader == null) {
                return a10;
            }
        }
        ClassLoader classLoader2 = q0.class.getClassLoader();
        for (ClassLoader classLoader3 = c10; classLoader2 != classLoader3; classLoader3 = x0.b(classLoader3)) {
            if (classLoader3 == null) {
                return classLoader2;
            }
        }
        return c10;
    }

    static Class b(String str, ClassLoader classLoader, boolean z10) {
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            int lastIndexOf = str.lastIndexOf(46);
            securityManager.checkPackageAccess(lastIndexOf != -1 ? str.substring(0, lastIndexOf) : str);
        }
        if (classLoader != null) {
            try {
                return classLoader.loadClass(str);
            } catch (ClassNotFoundException e10) {
                if (!z10) {
                    throw e10;
                }
                ClassLoader classLoader2 = q0.class.getClassLoader();
                if (classLoader2 != null) {
                    if (classLoader != classLoader2) {
                        return classLoader2.loadClass(str);
                    }
                    throw e10;
                }
            }
        }
        return Class.forName(str);
    }

    private static boolean c() {
        try {
            String d10 = x0.d("xerces.debug");
            if (d10 != null) {
                return !"false".equals(d10);
            }
            return false;
        } catch (SecurityException unused) {
            return false;
        }
    }
}
