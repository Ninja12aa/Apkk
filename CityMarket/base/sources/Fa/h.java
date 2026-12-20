package Fa;

import com.onesignal.logger.internal.ExportAttempt;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LogExportRetry.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Set<Integer> f2232a;

    static {
        Integer[] elements = {429, 502, 503, 504};
        Intrinsics.checkNotNullParameter(elements, "elements");
        f2232a = C2978n.I(elements);
    }

    @NotNull
    public static final ExportAttempt a(int i10, boolean z10) {
        if (z10) {
            return ExportAttempt.SUCCESS;
        }
        if (i10 == -1) {
            return ExportAttempt.RETRYABLE;
        }
        return f2232a.contains(Integer.valueOf(i10)) ? ExportAttempt.RETRYABLE : ExportAttempt.PERMANENT;
    }
}
