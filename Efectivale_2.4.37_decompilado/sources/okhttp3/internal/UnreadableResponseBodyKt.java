package okhttp3.internal;

import a6.a0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class UnreadableResponseBodyKt {
    @NotNull
    public static final a0 stripBody(@NotNull a0 a0Var) {
        h.f(a0Var, "<this>");
        return a0Var.t0().b(new UnreadableResponseBody(a0Var.c().contentType(), a0Var.c().contentLength())).c();
    }
}
