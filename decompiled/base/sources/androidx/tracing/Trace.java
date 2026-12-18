package androidx.tracing;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Trace.android.kt */
/* loaded from: classes.dex */
public final class Trace {
    public static final Trace INSTANCE = new Trace();
    private static boolean hasAppTracingEnabled;

    private Trace() {
    }

    public static final boolean isEnabled() {
        return TraceApi29Impl.INSTANCE.isEnabled();
    }

    public static final void forceEnableAppTracing() {
        if (Build.VERSION.SDK_INT < 31) {
            try {
                if (hasAppTracingEnabled) {
                    return;
                }
                hasAppTracingEnabled = true;
                android.os.Trace.class.getMethod("setAppTracingAllowed", Boolean.TYPE).invoke(null, Boolean.TRUE);
            } catch (Exception e) {
                INSTANCE.handleException("setAppTracingAllowed", e);
            }
        }
    }

    public static final void beginSection(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        android.os.Trace.beginSection(INSTANCE.truncatedTraceSectionLabel(label));
    }

    public static final void endSection() {
        android.os.Trace.endSection();
    }

    public static final void beginAsyncSection(String methodName, int i) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        TraceApi29Impl.INSTANCE.beginAsyncSection(INSTANCE.truncatedTraceSectionLabel(methodName), i);
    }

    public static final void endAsyncSection(String methodName, int i) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        TraceApi29Impl.INSTANCE.endAsyncSection(INSTANCE.truncatedTraceSectionLabel(methodName), i);
    }

    public static final void setCounter(String counterName, int i) {
        Intrinsics.checkNotNullParameter(counterName, "counterName");
        TraceApi29Impl.INSTANCE.setCounter(INSTANCE.truncatedTraceSectionLabel(counterName), i);
    }

    private final void handleException(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = ((InvocationTargetException) exc).getCause();
            if (cause instanceof RuntimeException) {
                throw cause;
            }
            throw new RuntimeException(cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    private final String truncatedTraceSectionLabel(String str) {
        String str2 = str.length() <= 127 ? str : null;
        if (str2 != null) {
            return str2;
        }
        String substring = str.substring(0, 127);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }
}
