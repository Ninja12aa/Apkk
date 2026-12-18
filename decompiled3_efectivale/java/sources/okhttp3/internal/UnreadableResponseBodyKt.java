package okhttp3.internal;

import a6.a0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public final class UnreadableResponseBodyKt {
    @NotNull
    public static final a0 stripBody(@NotNull a0 a0Var) {
        h.f(a0Var, "<this>");
        return a0Var.t0().b(new UnreadableResponseBody(a0Var.c().contentType(), a0Var.c().contentLength())).c();
    }
}
