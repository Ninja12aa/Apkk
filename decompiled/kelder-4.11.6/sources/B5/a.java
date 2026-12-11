package B5;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static int f394a = 3;

    public static Object a(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static void b(String str, String str2) {
        String g2 = g(str);
        if (f(3, g2)) {
            Log.d(g2, str2);
        }
    }

    public static void c(String str, String str2) {
        String g2 = g(str);
        if (f(6, g2)) {
            Log.e(g2, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        String g2 = g(str);
        if (f(6, g2)) {
            Log.e(g2, str2, th);
        }
    }

    public static boolean e(String str) {
        return f(3, g(str));
    }

    public static boolean f(int i5, String str) {
        return f394a <= i5 || Log.isLoggable(str, i5);
    }

    public static String g(String str) {
        return (Build.VERSION.SDK_INT > 25 || 23 >= str.length()) ? str : str.substring(0, 23);
    }

    public static void h(String str, String str2) {
        String g2 = g(str);
        if (f(5, g2)) {
            Log.w(g2, str2);
        }
    }

    public static void i(String str, String str2, Throwable th) {
        String g2 = g(str);
        if (f(5, g2)) {
            Log.w(g2, str2, th);
        }
    }
}
