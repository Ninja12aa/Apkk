package okhttp3.internal.connection;

import java.net.Socket;
import kotlin.Metadata;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.j0;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class BufferedSocketKt {
    @NotNull
    public static final BufferedSocket asBufferedSocket(@NotNull Socket socket) {
        h.f(socket, "<this>");
        return asBufferedSocket(j0.g(socket));
    }

    @NotNull
    public static final BufferedSocket asBufferedSocket(@NotNull final okio.Socket socket) {
        h.f(socket, "<this>");
        return new BufferedSocket(socket) { // from class: okhttp3.internal.connection.BufferedSocketKt$asBufferedSocket$1
            private final okio.Socket delegate;
            private final BufferedSink sink;
            private final BufferedSource source;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.delegate = socket;
                this.source = j0.c(socket.getSource());
                this.sink = j0.b(socket.getSink());
            }

            @Override // okhttp3.internal.connection.BufferedSocket, okio.Socket
            public void cancel() {
                this.delegate.cancel();
            }

            @Override // okhttp3.internal.connection.BufferedSocket, okio.Socket
            public BufferedSink getSink() {
                return this.sink;
            }

            @Override // okhttp3.internal.connection.BufferedSocket, okio.Socket
            public BufferedSource getSource() {
                return this.source;
            }
        };
    }
}
