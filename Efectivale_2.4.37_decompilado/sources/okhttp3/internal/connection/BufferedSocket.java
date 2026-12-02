package okhttp3.internal.connection;

import kotlin.Metadata;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Sink;
import okio.Socket;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public interface BufferedSocket extends Socket {
    @Override // okio.Socket
    /* synthetic */ void cancel();

    @Override // okio.Socket
    @NotNull
    BufferedSink getSink();

    @Override // okio.Socket
    @NotNull
    /* synthetic */ Sink getSink();

    @Override // okio.Socket
    @NotNull
    BufferedSource getSource();

    @Override // okio.Socket
    @NotNull
    /* synthetic */ Source getSource();
}
