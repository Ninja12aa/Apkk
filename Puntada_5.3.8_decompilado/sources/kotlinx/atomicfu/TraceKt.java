package kotlinx.atomicfu;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.TraceBase;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public final class TraceKt {
    private static final TraceFormat traceFormatDefault;

    @NotNull
    public static final TraceBase Trace(int i, @NotNull TraceFormat format) {
        Intrinsics.checkNotNullParameter(format, "format");
        return new TraceImpl(i, format);
    }

    @NotNull
    public static final TraceBase named(@NotNull TraceBase traceBase, @NotNull String name) {
        Intrinsics.checkNotNullParameter(traceBase, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        return traceBase == TraceBase.None.INSTANCE ? traceBase : new NamedTrace(traceBase, name);
    }

    private static final String getSystemProperty(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }

    @NotNull
    public static final TraceFormat getTraceFormatDefault() {
        return traceFormatDefault;
    }

    static {
        traceFormatDefault = getSystemProperty("kotlinx.atomicfu.trace.thread") != null ? new TraceFormatThread() : new TraceFormat();
    }
}
