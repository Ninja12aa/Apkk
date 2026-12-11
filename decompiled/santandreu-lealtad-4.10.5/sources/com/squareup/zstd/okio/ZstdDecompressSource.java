package com.squareup.zstd.okio;

import com.squareup.zstd.ZstdDecompressor;
import io.sentry.ProfilingTraceData;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.BufferedSource;
import okio.Source;
import okio.Timeout;

/* compiled from: ZstdDecompressSource.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/squareup/zstd/okio/ZstdDecompressSource;", "Lokio/Source;", "source", "Lokio/BufferedSource;", "decompressor", "Lcom/squareup/zstd/ZstdDecompressor;", "<init>", "(Lokio/BufferedSource;Lcom/squareup/zstd/ZstdDecompressor;)V", "inputCursor", "Lokio/Buffer$UnsafeCursor;", "outputBuffer", "Lokio/Buffer;", "outputCursor", "lastDecompressResult", "", "closed", "", "read", "sink", "byteCount", "close", "", "refillIfNecessary", ProfilingTraceData.TRUNCATION_REASON_TIMEOUT, "Lokio/Timeout;", "zstd-kmp-okio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ZstdDecompressSource implements Source {
    public boolean closed;
    private final ZstdDecompressor decompressor;
    private final Buffer.UnsafeCursor inputCursor;
    private long lastDecompressResult;
    private final Buffer outputBuffer;
    private final Buffer.UnsafeCursor outputCursor;
    public final BufferedSource source;

    public ZstdDecompressSource(BufferedSource source, ZstdDecompressor decompressor) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(decompressor, "decompressor");
        this.source = source;
        this.decompressor = decompressor;
        this.inputCursor = new Buffer.UnsafeCursor();
        this.outputBuffer = new Buffer();
        this.outputCursor = new Buffer.UnsafeCursor();
    }

    @Override // okio.Source
    public long read(Buffer sink, long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed".toString());
        }
        if (byteCount == 0) {
            return 0L;
        }
        refillIfNecessary();
        return this.outputBuffer.read(sink, byteCount);
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Throwable th;
        ZstdDecompressor zstdDecompressor;
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.outputBuffer.clear();
        BufferedSource bufferedSource = this.source;
        try {
            BufferedSource bufferedSource2 = bufferedSource;
            zstdDecompressor = this.decompressor;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedSource != null) {
                try {
                    bufferedSource.close();
                } catch (Throwable th3) {
                    ExceptionsKt.addSuppressed(th, th3);
                }
            }
        }
        try {
            ZstdDecompressor zstdDecompressor2 = zstdDecompressor;
            Unit unit = Unit.INSTANCE;
            th = null;
            AutoCloseableKt.closeFinally(zstdDecompressor, null);
            Unit unit2 = Unit.INSTANCE;
            if (bufferedSource != null) {
                try {
                    bufferedSource.close();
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

    /* JADX WARN: Removed duplicated region for block: B:18:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00df A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void refillIfNecessary() {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.zstd.okio.ZstdDecompressSource.refillIfNecessary():void");
    }

    @Override // okio.Source
    /* renamed from: timeout */
    public Timeout getTimeout() {
        return this.source.getTimeout();
    }
}
