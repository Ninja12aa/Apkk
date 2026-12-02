package okhttp3.internal;

import a6.a0;
import a6.n;
import kotlin.Metadata;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okio.j;
import okio.o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class NativeImageTestsAccessorsKt {
    @NotNull
    public static final a6.b buildCache(@NotNull o0 o0Var, long j6, @NotNull j jVar) {
        h.f(o0Var, "file");
        h.f(jVar, "fileSystem");
        return new a6.b(jVar, o0Var, j6);
    }

    public static final void finishedAccessor(@NotNull n nVar, @NotNull RealCall.AsyncCall asyncCall) {
        h.f(nVar, "<this>");
        h.f(asyncCall, "call");
        nVar.e(asyncCall);
    }

    @NotNull
    public static final RealConnection getConnectionAccessor(@NotNull Exchange exchange) {
        h.f(exchange, "<this>");
        return exchange.getConnection$okhttp();
    }

    @Nullable
    public static final Exchange getExchangeAccessor(@NotNull a0 a0Var) {
        h.f(a0Var, "<this>");
        return a0Var.R();
    }

    public static final long getIdleAtNsAccessor(@NotNull RealConnection realConnection) {
        h.f(realConnection, "<this>");
        return realConnection.getIdleAtNs();
    }

    public static final void setIdleAtNsAccessor(@NotNull RealConnection realConnection, long j6) {
        h.f(realConnection, "<this>");
        realConnection.setIdleAtNs(j6);
    }
}
