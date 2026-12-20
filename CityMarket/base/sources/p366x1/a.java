package p366x1;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Trace.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lx1/a;", "", "<init>", "()V", "tracing"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f37315a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static long f37316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public static Method f37317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public static Method f37318d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public static Method f37319e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public static Method f37320f;

    private a() {
    }

    public static final void a(@NotNull String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        f37315a.getClass();
        Trace.beginSection(d(label));
    }

    public static void b(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = ((InvocationTargetException) exc).getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw cause;
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static final boolean c() {
        if (Build.VERSION.SDK_INT >= 29) {
            b.f37321a.getClass();
            return b.c();
        }
        f37315a.getClass();
        try {
            if (f37317c == null) {
                f37316b = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f37317c = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            Method method = f37317c;
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Object objInvoke = method.invoke(null, Long.valueOf(f37316b));
            Intrinsics.d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e10) {
            b("isTagEnabled", e10);
            return false;
        }
    }

    public static String d(String str) {
        String str2 = str.length() <= 127 ? str : null;
        if (str2 != null) {
            return str2;
        }
        String strSubstring = str.substring(0, 127);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
