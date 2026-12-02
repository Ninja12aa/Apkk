package O2;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.w5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0379w5 {

    /* renamed from: a, reason: collision with root package name */
    public static long f3119a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f3120b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f3121c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f3122d;

    /* renamed from: e, reason: collision with root package name */
    public static Method f3123e;

    public static void a(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT >= 29) {
            return P0.a.c();
        }
        try {
            if (f3120b == null) {
                f3119a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f3120b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f3120b.invoke(null, Long.valueOf(f3119a))).booleanValue();
        } catch (Exception e5) {
            a("isTagEnabled", e5);
            return false;
        }
    }

    public static void c(int i6, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            P0.a.d(i6, d(str));
            return;
        }
        String d6 = d(str);
        try {
            if (f3123e == null) {
                f3123e = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            f3123e.invoke(null, Long.valueOf(f3119a), d6, Integer.valueOf(i6));
        } catch (Exception e5) {
            a("traceCounter", e5);
        }
    }

    public static String d(String str) {
        if (str.length() <= 127) {
            return str;
        }
        return str.substring(0, 127);
    }
}
