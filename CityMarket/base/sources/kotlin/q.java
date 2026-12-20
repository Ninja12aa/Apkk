package kotlin;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Result.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    @NotNull
    public static final Result.b a(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new Result.b(exception);
    }

    public static final void b(@NotNull Object obj) {
        if (obj instanceof Result.b) {
            throw ((Result.b) obj).f10352a;
        }
    }
}
