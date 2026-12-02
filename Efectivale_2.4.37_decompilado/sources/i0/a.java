package i0;

import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static long f11966a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f11967b;

    public static void a(String str) {
        b.a(str);
    }

    public static void b() {
        b.b();
    }

    private static void c(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static boolean d() {
        try {
            if (f11967b == null) {
                return Trace.isEnabled();
            }
        } catch (NoClassDefFoundError | NoSuchMethodError unused) {
        }
        return e();
    }

    private static boolean e() {
        try {
            if (f11967b == null) {
                f11966a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f11967b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f11967b.invoke(null, Long.valueOf(f11966a))).booleanValue();
        } catch (Exception e6) {
            c("isTagEnabled", e6);
            return false;
        }
    }
}
