package okhttp3.internal.http2;

import g5.r;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.http2.Hpack;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class Http2Writer implements Closeable, Lockable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final Logger logger = Logger.getLogger(Http2.class.getName());
    private final boolean client;
    private boolean closed;

    @NotNull
    private final okio.e hpackBuffer;

    @NotNull
    private final Hpack.Writer hpackWriter;
    private int maxFrameSize;

    @NotNull
    private final BufferedSink sink;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(s5.f fVar) {
            this();
        }

        private Companion() {
        }
    }

    public Http2Writer(@NotNull BufferedSink bufferedSink, boolean z6) {
        s5.h.f(bufferedSink, "sink");
        this.sink = bufferedSink;
        this.client = z6;
        okio.e eVar = new okio.e();
        this.hpackBuffer = eVar;
        this.maxFrameSize = Http2.INITIAL_MAX_FRAME_SIZE;
        this.hpackWriter = new Hpack.Writer(0, false, eVar, 3, null);
    }

    private final void writeContinuationFrames(int i6, long j6) {
        int i7;
        while (j6 > 0) {
            long min = Math.min(this.maxFrameSize, j6);
            j6 -= min;
            int i8 = (int) min;
            if (j6 == 0) {
                i7 = 4;
            } else {
                i7 = 0;
            }
            frameHeader(i6, i8, 9, i7);
            this.sink.write(this.hpackBuffer, min);
        }
    }

    public final void applyAndAckSettings(@NotNull Settings settings) {
        s5.h.f(settings, "peerSettings");
        synchronized (this) {
            try {
                if (!this.closed) {
                    this.maxFrameSize = settings.getMaxFrameSize(this.maxFrameSize);
                    if (settings.getHeaderTableSize() != -1) {
                        this.hpackWriter.resizeHeaderTable(settings.getHeaderTableSize());
                    }
                    frameHeader(0, 0, 4, 1);
                    this.sink.flush();
                    r rVar = r.f11914a;
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            this.closed = true;
            this.sink.close();
            r rVar = r.f11914a;
        }
    }

    public final void connectionPreface() {
        synchronized (this) {
            try {
                if (!this.closed) {
                    if (!this.client) {
                        return;
                    }
                    Logger logger2 = logger;
                    if (logger2.isLoggable(Level.FINE)) {
                        logger2.fine(_UtilJvmKt.format(">> CONNECTION " + Http2.CONNECTION_PREFACE.j(), new Object[0]));
                    }
                    this.sink.e0(Http2.CONNECTION_PREFACE);
                    this.sink.flush();
                    r rVar = r.f11914a;
                    return;
                }
                throw new IOException("closed");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void data(boolean z6, int i6, @Nullable okio.e eVar, int i7) {
        synchronized (this) {
            if (!this.closed) {
                dataFrame(i6, z6 ? 1 : 0, eVar, i7);
                r rVar = r.f11914a;
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void dataFrame(int i6, int i7, @Nullable okio.e eVar, int i8) {
        frameHeader(i6, i8, 0, i7);
        if (i8 > 0) {
            BufferedSink bufferedSink = this.sink;
            s5.h.c(eVar);
            bufferedSink.write(eVar, i8);
        }
    }

    public final void flush() {
        synchronized (this) {
            if (!this.closed) {
                this.sink.flush();
                r rVar = r.f11914a;
            } else {
                throw new IOException("closed");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void frameHeader(int i6, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12;
        int i13;
        if (i8 != 8) {
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                i10 = i6;
                i11 = i7;
                i12 = i8;
                i13 = i9;
                logger2.fine(Http2.INSTANCE.frameLog(false, i10, i11, i12, i13));
                if (i11 > this.maxFrameSize) {
                    if ((Integer.MIN_VALUE & i10) == 0) {
                        _UtilCommonKt.writeMedium(this.sink, i11);
                        this.sink.writeByte(i12 & 255);
                        this.sink.writeByte(i13 & 255);
                        this.sink.writeInt(Integer.MAX_VALUE & i10);
                        return;
                    }
                    throw new IllegalArgumentException(("reserved bit set: " + i10).toString());
                }
                throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.maxFrameSize + ": " + i11).toString());
            }
        }
        i10 = i6;
        i11 = i7;
        i12 = i8;
        i13 = i9;
        if (i11 > this.maxFrameSize) {
        }
    }

    @NotNull
    public final Hpack.Writer getHpackWriter() {
        return this.hpackWriter;
    }

    public final void goAway(int i6, @NotNull ErrorCode errorCode, @NotNull byte[] bArr) {
        s5.h.f(errorCode, "errorCode");
        s5.h.f(bArr, "debugData");
        synchronized (this) {
            try {
                if (!this.closed) {
                    if (errorCode.getHttpCode() != -1) {
                        boolean z6 = false;
                        frameHeader(0, bArr.length + 8, 7, 0);
                        this.sink.writeInt(i6);
                        this.sink.writeInt(errorCode.getHttpCode());
                        if (bArr.length == 0) {
                            z6 = true;
                        }
                        if (!z6) {
                            this.sink.write(bArr);
                        }
                        this.sink.flush();
                        r rVar = r.f11914a;
                    } else {
                        throw new IllegalArgumentException("errorCode.httpCode == -1");
                    }
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void headers(boolean z6, int i6, @NotNull List<Header> list) {
        int i7;
        s5.h.f(list, "headerBlock");
        synchronized (this) {
            try {
                if (!this.closed) {
                    this.hpackWriter.writeHeaders(list);
                    long size = this.hpackBuffer.size();
                    long min = Math.min(this.maxFrameSize, size);
                    if (size == min) {
                        i7 = 4;
                    } else {
                        i7 = 0;
                    }
                    if (z6) {
                        i7 |= 1;
                    }
                    frameHeader(i6, (int) min, 1, i7);
                    this.sink.write(this.hpackBuffer, min);
                    if (size > min) {
                        writeContinuationFrames(i6, size - min);
                    }
                    r rVar = r.f11914a;
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int maxDataLength() {
        return this.maxFrameSize;
    }

    public final void ping(boolean z6, int i6, int i7) {
        synchronized (this) {
            if (!this.closed) {
                frameHeader(0, 8, 6, z6 ? 1 : 0);
                this.sink.writeInt(i6);
                this.sink.writeInt(i7);
                this.sink.flush();
                r rVar = r.f11914a;
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void pushPromise(int i6, int i7, @NotNull List<Header> list) {
        int i8;
        s5.h.f(list, "requestHeaders");
        synchronized (this) {
            try {
                if (!this.closed) {
                    this.hpackWriter.writeHeaders(list);
                    long size = this.hpackBuffer.size();
                    int min = (int) Math.min(this.maxFrameSize - 4, size);
                    int i9 = min + 4;
                    long j6 = min;
                    if (size == j6) {
                        i8 = 4;
                    } else {
                        i8 = 0;
                    }
                    frameHeader(i6, i9, 5, i8);
                    this.sink.writeInt(i7 & Integer.MAX_VALUE);
                    this.sink.write(this.hpackBuffer, j6);
                    if (size > j6) {
                        writeContinuationFrames(i6, size - j6);
                    }
                    r rVar = r.f11914a;
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void rstStream(int i6, @NotNull ErrorCode errorCode) {
        s5.h.f(errorCode, "errorCode");
        synchronized (this) {
            if (!this.closed) {
                if (errorCode.getHttpCode() != -1) {
                    frameHeader(i6, 4, 3, 0);
                    this.sink.writeInt(errorCode.getHttpCode());
                    this.sink.flush();
                    r rVar = r.f11914a;
                } else {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            } else {
                throw new IOException("closed");
            }
        }
    }

    public final void settings(@NotNull Settings settings) {
        s5.h.f(settings, "settings");
        synchronized (this) {
            try {
                if (!this.closed) {
                    frameHeader(0, settings.size() * 6, 4, 0);
                    for (int i6 = 0; i6 < 10; i6++) {
                        if (settings.isSet(i6)) {
                            this.sink.writeShort(i6);
                            this.sink.writeInt(settings.get(i6));
                        }
                    }
                    this.sink.flush();
                    r rVar = r.f11914a;
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void windowUpdate(int i6, long j6) {
        int i7;
        long j7;
        synchronized (this) {
            try {
                if (!this.closed) {
                    if (j6 != 0 && j6 <= 2147483647L) {
                        Logger logger2 = logger;
                        if (logger2.isLoggable(Level.FINE)) {
                            i7 = i6;
                            j7 = j6;
                            logger2.fine(Http2.INSTANCE.frameLogWindowUpdate(false, i7, 4, j7));
                        } else {
                            i7 = i6;
                            j7 = j6;
                        }
                        frameHeader(i7, 4, 8, 0);
                        this.sink.writeInt((int) j7);
                        this.sink.flush();
                        r rVar = r.f11914a;
                    } else {
                        throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j6).toString());
                    }
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
