package androidx.core.os;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private static long f2905a;

    /* renamed from: b, reason: collision with root package name */
    private static Method f2906b;

    /* renamed from: c, reason: collision with root package name */
    private static Method f2907c;

    /* renamed from: d, reason: collision with root package name */
    private static Method f2908d;

    /* renamed from: e, reason: collision with root package name */
    private static Method f2909e;

    static class a {
        static void a(String str) {
            Trace.beginSection(str);
        }

        static void b() {
            Trace.endSection();
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f2905a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f2906b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f2907c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f2908d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f2909e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e10) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e10);
            }
        }
    }

    public static void a(String str) {
        a.a(str);
    }

    public static void b() {
        a.b();
    }
}
