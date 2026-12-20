package fc;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;

/* loaded from: classes3.dex */
abstract class i {

    static class a implements PrivilegedAction {
        a() {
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

    static class b implements PrivilegedAction {
        b() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            try {
                return ClassLoader.getSystemClassLoader();
            } catch (SecurityException unused) {
                return null;
            }
        }
    }

    static class c implements PrivilegedAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClassLoader f27952a;

        c(ClassLoader classLoader) {
            this.f27952a = classLoader;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            ClassLoader classLoader;
            try {
                classLoader = this.f27952a.getParent();
            } catch (SecurityException unused) {
                classLoader = null;
            }
            if (classLoader == this.f27952a) {
                return null;
            }
            return classLoader;
        }
    }

    static class d implements PrivilegedAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f27953a;

        d(String str) {
            this.f27953a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(this.f27953a);
        }
    }

    static class e implements PrivilegedExceptionAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f27954a;

        e(File file) {
            this.f27954a = file;
        }

        @Override // java.security.PrivilegedExceptionAction
        public Object run() {
            return new FileInputStream(this.f27954a);
        }
    }

    static class f implements PrivilegedAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClassLoader f27955a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f27956b;

        f(ClassLoader classLoader, String str) {
            this.f27955a = classLoader;
            this.f27956b = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            ClassLoader classLoader = this.f27955a;
            return classLoader == null ? ClassLoader.getSystemResourceAsStream(this.f27956b) : classLoader.getResourceAsStream(this.f27956b);
        }
    }

    static class g implements PrivilegedAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f27957a;

        g(File file) {
            this.f27957a = file;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return this.f27957a.exists() ? Boolean.TRUE : Boolean.FALSE;
        }
    }

    static class h implements PrivilegedAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f27958a;

        h(File file) {
            this.f27958a = file;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return new Long(this.f27958a.lastModified());
        }
    }

    static ClassLoader a() {
        return (ClassLoader) AccessController.doPrivileged(new a());
    }

    static boolean b(File file) {
        return ((Boolean) AccessController.doPrivileged(new g(file))).booleanValue();
    }

    static FileInputStream c(File file) {
        try {
            return (FileInputStream) AccessController.doPrivileged(new e(file));
        } catch (PrivilegedActionException e10) {
            throw ((FileNotFoundException) e10.getException());
        }
    }

    static long d(File file) {
        return ((Long) AccessController.doPrivileged(new h(file))).longValue();
    }

    static ClassLoader e(ClassLoader classLoader) {
        return (ClassLoader) AccessController.doPrivileged(new c(classLoader));
    }

    static InputStream f(ClassLoader classLoader, String str) {
        return (InputStream) AccessController.doPrivileged(new f(classLoader, str));
    }

    static ClassLoader g() {
        return (ClassLoader) AccessController.doPrivileged(new b());
    }

    static String h(String str) {
        return (String) AccessController.doPrivileged(new d(str));
    }
}
