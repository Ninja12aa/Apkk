package aa;

import com.google.maps.android.BuildConfig;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class y {
    public static Iterable a(Object obj) {
        if ((obj instanceof ba.a) && !(obj instanceof ba.b)) {
            j(obj, "kotlin.collections.MutableIterable");
        }
        return d(obj);
    }

    public static List b(Object obj) {
        if ((obj instanceof ba.a) && !(obj instanceof ba.c)) {
            j(obj, "kotlin.collections.MutableList");
        }
        return e(obj);
    }

    public static Object c(Object obj, int i10) {
        if (obj != null && !g(obj, i10)) {
            j(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    public static Iterable d(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e10) {
            throw i(e10);
        }
    }

    public static List e(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            throw i(e10);
        }
    }

    public static int f(Object obj) {
        if (obj instanceof i) {
            return ((i) obj).c();
        }
        if (obj instanceof z9.a) {
            return 0;
        }
        if (obj instanceof z9.l) {
            return 1;
        }
        return obj instanceof z9.p ? 2 : -1;
    }

    public static boolean g(Object obj, int i10) {
        return (obj instanceof n9.c) && f(obj) == i10;
    }

    private static Throwable h(Throwable th) {
        return k.k(th, y.class.getName());
    }

    public static ClassCastException i(ClassCastException classCastException) {
        throw ((ClassCastException) h(classCastException));
    }

    public static void j(Object obj, String str) {
        k((obj == null ? BuildConfig.TRAVIS : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void k(String str) {
        throw i(new ClassCastException(str));
    }
}
