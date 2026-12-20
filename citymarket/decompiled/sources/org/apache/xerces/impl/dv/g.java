package org.apache.xerces.impl.dv;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;

/* loaded from: classes3.dex */
abstract class g {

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
        final /* synthetic */ ClassLoader f32444a;

        c(ClassLoader classLoader) {
            this.f32444a = classLoader;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            ClassLoader classLoader;
            try {
                classLoader = this.f32444a.getParent();
            } catch (SecurityException unused) {
                classLoader = null;
            }
            if (classLoader == this.f32444a) {
                return null;
            }
            return classLoader;
        }
    }

    static class d implements PrivilegedAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f32445a;

        d(String str) {
            this.f32445a = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty(this.f32445a);
        }
    }

    static class e implements PrivilegedExceptionAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f32446a;

        e(File file) {
            this.f32446a = file;
        }

        @Override // java.security.PrivilegedExceptionAction
        public Object run() {
            return new FileInputStream(this.f32446a);
        }
    }

    static class f implements PrivilegedAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ClassLoader f32447a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f32448b;

        f(ClassLoader classLoader, String str) {
            this.f32447a = classLoader;
            this.f32448b = str;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            ClassLoader classLoader = this.f32447a;
            return classLoader == null ? ClassLoader.getSystemResourceAsStream(this.f32448b) : classLoader.getResourceAsStream(this.f32448b);
        }
    }

    /* renamed from: org.apache.xerces.impl.dv.g$g, reason: collision with other inner class name */
    static class C0272g implements PrivilegedAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f32449a;

        C0272g(File file) {
            this.f32449a = file;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return this.f32449a.exists() ? Boolean.TRUE : Boolean.FALSE;
        }
    }

    static class h implements PrivilegedAction {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f32450a;

        h(File file) {
            this.f32450a = file;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return new Long(this.f32450a.lastModified());
        }
    }

    static ClassLoader a() {
        return (ClassLoader) AccessController.doPrivileged(new a());
    }

    static boolean b(File file) {
        return ((Boolean) AccessController.doPrivileged(new C0272g(file))).booleanValue();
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
