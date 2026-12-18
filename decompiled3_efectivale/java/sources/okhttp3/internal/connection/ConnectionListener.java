package okhttp3.internal.connection;

import a6.c0;
import java.io.IOException;
import kotlin.Metadata;
import okhttp3.Call;
import okhttp3.Connection;
import org.jetbrains.annotations.NotNull;
import s5.f;
import s5.h;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public abstract class ConnectionListener {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final ConnectionListener NONE = new ConnectionListener() { // from class: okhttp3.internal.connection.ConnectionListener$Companion$NONE$1
    };

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @NotNull
        public final ConnectionListener getNONE() {
            return ConnectionListener.NONE;
        }

        private Companion() {
        }
    }

    public void connectEnd(@NotNull Connection connection, @NotNull c0 c0Var, @NotNull Call call) {
        h.f(connection, "connection");
        h.f(c0Var, "route");
        h.f(call, "call");
    }

    public void connectFailed(@NotNull c0 c0Var, @NotNull Call call, @NotNull IOException iOException) {
        h.f(c0Var, "route");
        h.f(call, "call");
        h.f(iOException, "failure");
    }

    public void connectStart(@NotNull c0 c0Var, @NotNull Call call) {
        h.f(c0Var, "route");
        h.f(call, "call");
    }

    public void connectionAcquired(@NotNull Connection connection, @NotNull Call call) {
        h.f(connection, "connection");
        h.f(call, "call");
    }

    public void connectionClosed(@NotNull Connection connection) {
        h.f(connection, "connection");
    }

    public void connectionReleased(@NotNull Connection connection, @NotNull Call call) {
        h.f(connection, "connection");
        h.f(call, "call");
    }

    public void noNewExchanges(@NotNull Connection connection) {
        h.f(connection, "connection");
    }
}
