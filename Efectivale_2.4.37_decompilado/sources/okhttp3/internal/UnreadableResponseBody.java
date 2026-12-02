package okhttp3.internal;

import a6.b0;
import a6.v;
import kotlin.Metadata;
import okio.BufferedSource;
import okio.Source;
import okio.e;
import okio.j0;
import okio.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class UnreadableResponseBody extends b0 implements Source {
    private final long contentLength;

    @Nullable
    private final v mediaType;

    public UnreadableResponseBody(@Nullable v vVar, long j6) {
        this.mediaType = vVar;
        this.contentLength = j6;
    }

    @Override // a6.b0
    public long contentLength() {
        return this.contentLength;
    }

    @Override // a6.b0
    @Nullable
    public v contentType() {
        return this.mediaType;
    }

    @Override // okio.Source
    public long read(@NotNull e eVar, long j6) {
        h.f(eVar, "sink");
        throw new IllegalStateException("Unreadable ResponseBody! These Response objects have bodies that are stripped:\n * Response.cacheResponse\n * Response.networkResponse\n * Response.priorResponse\n * EventSourceListener\n * WebSocketListener\n(It is safe to call contentType() and contentLength() on these response bodies.)");
    }

    @Override // a6.b0
    @NotNull
    public BufferedSource source() {
        return j0.c(this);
    }

    @Override // okio.Source
    @NotNull
    public w0 timeout() {
        return w0.NONE;
    }

    @Override // a6.b0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
