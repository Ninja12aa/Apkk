package p409zd;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    @NotNull
    public static final g a(@NotNull g first, @NotNull g second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first.isEmpty()) {
            return second;
        }
        return second.isEmpty() ? first : new n(first, second);
    }
}
