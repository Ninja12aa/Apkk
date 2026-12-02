package E1;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static int f896a = 3;

    public static void a(String str, String str2) {
        String l4 = l(str);
        if (k(3, l4)) {
            Log.d(l4, str2);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        String l4 = l(str);
        if (k(3, l4)) {
            Log.d(l4, str2, th);
        }
    }

    public static void c(String str, String str2) {
        String l4 = l(str);
        if (k(6, l4)) {
            Log.e(l4, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        String l4 = l(str);
        if (k(6, l4)) {
            Log.e(l4, str2, th);
        }
    }

    public static final Class e(String str) {
        if (R1.a.b(x.class)) {
            return null;
        }
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (Throwable th) {
            R1.a.a(th, x.class);
            return null;
        }
    }

    public static final Method f(Class cls, String str, Class... clsArr) {
        if (!R1.a.b(x.class)) {
            try {
                G5.i.f("args", clsArr);
                try {
                    return cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                } catch (NoSuchMethodException unused) {
                }
            } catch (Throwable th) {
                R1.a.a(th, x.class);
                return null;
            }
        }
        return null;
    }

    public static final Method g(Class cls, String str, Class... clsArr) {
        if (!R1.a.b(x.class)) {
            try {
                return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (NoSuchMethodException unused) {
            } catch (Throwable th) {
                R1.a.a(th, x.class);
            }
        }
        return null;
    }

    public static void h(String str, String str2) {
        String l4 = l(str);
        if (k(4, l4)) {
            Log.i(l4, str2);
        }
    }

    public static final Object i(Class cls, Method method, Object obj, Object... objArr) {
        if (R1.a.b(x.class)) {
            return null;
        }
        try {
            G5.i.f("clazz", cls);
            G5.i.f("method", method);
            G5.i.f("args", objArr);
            if (obj != null) {
                obj = cls.cast(obj);
            }
            try {
                return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return null;
            }
        } catch (Throwable th) {
            R1.a.a(th, x.class);
            return null;
        }
    }

    public static boolean j(String str) {
        return k(3, l(str));
    }

    public static boolean k(int i6, String str) {
        if (f896a > i6 && !Log.isLoggable(str, i6)) {
            return false;
        }
        return true;
    }

    public static String l(String str) {
        if (Build.VERSION.SDK_INT <= 25 && 23 < str.length()) {
            return str.substring(0, 23);
        }
        return str;
    }

    public static void m(String str, String str2) {
        String l4 = l(str);
        if (k(5, l4)) {
            Log.w(l4, str2);
        }
    }

    public static void n(String str, String str2, Throwable th) {
        String l4 = l(str);
        if (k(5, l4)) {
            Log.w(l4, str2, th);
        }
    }
}
