package X2;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.google.firebase.perf.metrics.resource.ResourceType;
import d1.AbstractC1272a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X2.e4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0239e4 {

    /* renamed from: a, reason: collision with root package name */
    public static long f3802a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f3803b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f3804c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f3805d;

    /* renamed from: e, reason: collision with root package name */
    public static Method f3806e;

    public static void a(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v(ResourceType.TRACE, "Unable to call " + str + " via reflection", exc);
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC1272a.c();
        }
        try {
            if (f3803b == null) {
                f3802a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f3803b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f3803b.invoke(null, Long.valueOf(f3802a))).booleanValue();
        } catch (Exception e6) {
            a("isTagEnabled", e6);
            return false;
        }
    }

    public static void c(int i5, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC1272a.d(i5, d(str));
            return;
        }
        String d4 = d(str);
        try {
            if (f3806e == null) {
                f3806e = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            f3806e.invoke(null, Long.valueOf(f3802a), d4, Integer.valueOf(i5));
        } catch (Exception e6) {
            a("traceCounter", e6);
        }
    }

    public static String d(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
