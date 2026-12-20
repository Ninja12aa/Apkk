package p394yd;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: yd.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InvalidModuleException.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3380s extends IllegalStateException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3380s(@NotNull String message) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
