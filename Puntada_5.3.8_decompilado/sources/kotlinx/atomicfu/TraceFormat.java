package kotlinx.atomicfu;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class TraceFormat {
    @NotNull
    public String format(int i, @NotNull Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return i + ": " + event;
    }
}
