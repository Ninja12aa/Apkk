package com.squareup.zstd.okio;

import com.squareup.zstd.ZstdCompressor;
import io.sentry.ProfilingTraceData;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSink;
import okio.Sink;
import okio.Timeout;

/* compiled from: ZstdCompressSink.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/squareup/zstd/okio/ZstdCompressSink;", "Lokio/Sink;", "sink", "Lokio/BufferedSink;", "compressor", "Lcom/squareup/zstd/ZstdCompressor;", "<init>", "(Lokio/BufferedSink;Lcom/squareup/zstd/ZstdCompressor;)V", "inputBuffer", "Lokio/Buffer;", "inputCursor", "Lokio/Buffer$UnsafeCursor;", "outputCursor", "closed", "", "write", "", "source", "byteCount", "", "flush", "close", "compress", "mode", "", ProfilingTraceData.TRUNCATION_REASON_TIMEOUT, "Lokio/Timeout;", "zstd-kmp-okio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ZstdCompressSink implements Sink {
    public boolean closed;
    private final ZstdCompressor compressor;
    private final Buffer inputBuffer;
    private final Buffer.UnsafeCursor inputCursor;
    private final Buffer.UnsafeCursor outputCursor;
    public final BufferedSink sink;

    public ZstdCompressSink(BufferedSink sink, ZstdCompressor compressor) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(compressor, "compressor");
        this.sink = sink;
        this.compressor = compressor;
        this.inputBuffer = new Buffer();
        this.inputCursor = new Buffer.UnsafeCursor();
        this.outputCursor = new Buffer.UnsafeCursor();
    }

    @Override // okio.Sink
    public void write(Buffer source, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.closed) {
            throw new IllegalStateException("closed".toString());
        }
        this.inputBuffer.write(source, byteCount);
        compress(0);
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed".toString());
        }
        compress(1);
        this.sink.flush();
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Throwable th;
        ZstdCompressor zstdCompressor;
        if (this.closed) {
            return;
        }
        this.closed = true;
        BufferedSink bufferedSink = this.sink;
        try {
            BufferedSink bufferedSink2 = bufferedSink;
            zstdCompressor = this.compressor;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedSink != null) {
                try {
                    bufferedSink.close();
                } catch (Throwable th3) {
                    ExceptionsKt.addSuppressed(th, th3);
                }
            }
        }
        try {
            ZstdCompressor zstdCompressor2 = zstdCompressor;
            compress(2);
            Unit unit = Unit.INSTANCE;
            th = null;
            AutoCloseableKt.closeFinally(zstdCompressor, null);
            Unit unit2 = Unit.INSTANCE;
            if (bufferedSink != null) {
                try {
                    bufferedSink.close();
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            if (th != null) {
                throw th;
            }
        } finally {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:8|9|10|(17:12|13|14|15|16|17|19|20|(2:73|74)|22|(2:60|61)(2:24|59)|26|27|28|(2:54|55)|30|(2:32|(2:(2:35|(2:37|38)(1:39))(2:41|(2:45|46))|40)(3:49|50|51))(2:52|53))(3:92|93|94)|62|63|64|(2:66|67)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00dd, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #4 {all -> 0x00a7, blocks: (B:61:0x0096, B:24:0x00aa), top: B:60:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void compress(int r23) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.zstd.okio.ZstdCompressSink.compress(int):void");
    }

    @Override // okio.Sink
    /* renamed from: timeout */
    public Timeout getTimeout() {
        return this.sink.getTimeout();
    }
}
