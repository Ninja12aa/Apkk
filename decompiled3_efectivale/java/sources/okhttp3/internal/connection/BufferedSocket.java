package okhttp3.internal.connection;

import kotlin.Metadata;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.Sink;
import okio.Socket;
import okio.Source;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
