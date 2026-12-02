package okhttp3.internal.http2;

import a6.t;
import g5.r;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.http2.flowcontrol.WindowCounter;
import okio.BufferedSource;
import okio.Sink;
import okio.Socket;
import okio.Source;
import okio.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class Http2Stream implements Lockable, Socket {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public static final long EMIT_BUFFER_SIZE = 16384;

    @NotNull
    private final Http2Connection connection;

    @Nullable
    private ErrorCode errorCode;

    @Nullable
    private IOException errorException;
    private boolean hasResponseHeaders;

    @NotNull
    private final ArrayDeque<t> headersQueue;
    private final int id;

    @NotNull
    private final WindowCounter readBytes;

    @NotNull
    private final StreamTimeout readTimeout;

    @NotNull
    private final FramingSink sink;

    @NotNull
    private final FramingSource source;
    private long writeBytesMaximum;
    private long writeBytesTotal;

    @NotNull
    private final StreamTimeout writeTimeout;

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

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class FramingSource implements Source {
        private boolean closed;
        private boolean finished;
        private final long maxByteCount;

        @Nullable
        private t trailers;

        @NotNull
        private final okio.e receiveBuffer = new okio.e();

        @NotNull
        private final okio.e readBuffer = new okio.e();

        public FramingSource(long j6, boolean z6) {
            this.maxByteCount = j6;
            this.finished = z6;
        }

        private final void updateConnectionFlowControl(long j6) {
            Http2Stream http2Stream = Http2Stream.this;
            if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(http2Stream)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + http2Stream);
            }
            Http2Stream.this.getConnection().updateConnectionFlowControl$okhttp(j6);
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long size;
            Http2Stream http2Stream = Http2Stream.this;
            synchronized (http2Stream) {
                this.closed = true;
                size = this.readBuffer.size();
                this.readBuffer.b();
                s5.h.d(http2Stream, "null cannot be cast to non-null type java.lang.Object");
                http2Stream.notifyAll();
                r rVar = r.f11914a;
            }
            if (size > 0) {
                updateConnectionFlowControl(size);
            }
            Http2Stream.this.cancelStreamIfNecessary$okhttp();
        }

        public final boolean getClosed$okhttp() {
            return this.closed;
        }

        public final boolean getFinished$okhttp() {
            return this.finished;
        }

        @NotNull
        public final okio.e getReadBuffer() {
            return this.readBuffer;
        }

        @NotNull
        public final okio.e getReceiveBuffer() {
            return this.receiveBuffer;
        }

        @Nullable
        public final t getTrailers() {
            return this.trailers;
        }

        /* JADX WARN: Code restructure failed: missing block: B:49:0x00f7, code lost:
        
            throw new java.io.IOException("stream closed");
         */
        @Override // okio.Source
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public long read(@NotNull okio.e eVar, long j6) {
            IOException iOException;
            boolean z6;
            long j7;
            s5.h.f(eVar, "sink");
            long j8 = 0;
            if (j6 < 0) {
                throw new IllegalArgumentException(("byteCount < 0: " + j6).toString());
            }
            while (true) {
                Http2Stream http2Stream = Http2Stream.this;
                synchronized (http2Stream) {
                    boolean doReadTimeout = http2Stream.doReadTimeout();
                    if (doReadTimeout) {
                        http2Stream.getReadTimeout$okhttp().enter();
                    }
                    try {
                        if (http2Stream.getErrorCode$okhttp() != null && !this.finished) {
                            iOException = http2Stream.getErrorException$okhttp();
                            if (iOException == null) {
                                ErrorCode errorCode$okhttp = http2Stream.getErrorCode$okhttp();
                                s5.h.c(errorCode$okhttp);
                                iOException = new StreamResetException(errorCode$okhttp);
                            }
                        } else {
                            iOException = null;
                        }
                        if (this.closed) {
                            break;
                        }
                        z6 = false;
                        if (this.readBuffer.size() > j8) {
                            okio.e eVar2 = this.readBuffer;
                            j7 = eVar2.read(eVar, Math.min(j6, eVar2.size()));
                            WindowCounter.update$default(http2Stream.getReadBytes(), j7, 0L, 2, null);
                            long unacknowledged = http2Stream.getReadBytes().getUnacknowledged();
                            if (iOException == null && unacknowledged >= http2Stream.getConnection().getOkHttpSettings().getInitialWindowSize() / 2) {
                                http2Stream.getConnection().writeWindowUpdateLater$okhttp(http2Stream.getId(), unacknowledged);
                                WindowCounter.update$default(http2Stream.getReadBytes(), 0L, unacknowledged, 1, null);
                            }
                        } else {
                            if (!this.finished && iOException == null) {
                                http2Stream.waitForIo$okhttp();
                                z6 = true;
                            }
                            j7 = -1;
                        }
                        if (doReadTimeout) {
                            http2Stream.getReadTimeout$okhttp().exitAndThrowIfTimedOut();
                        }
                        r rVar = r.f11914a;
                    } finally {
                    }
                }
                Http2Stream.this.getConnection().getFlowControlListener$okhttp().receivingStreamWindowChanged(Http2Stream.this.getId(), Http2Stream.this.getReadBytes(), this.readBuffer.size());
                if (z6) {
                    j8 = 0;
                } else {
                    if (j7 != -1) {
                        return j7;
                    }
                    if (iOException == null) {
                        return -1L;
                    }
                    throw iOException;
                }
            }
        }

        public final void receive$okhttp(@NotNull BufferedSource bufferedSource, long j6) {
            boolean z6;
            boolean z7;
            boolean z8;
            s5.h.f(bufferedSource, "source");
            Http2Stream http2Stream = Http2Stream.this;
            if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(http2Stream)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + http2Stream);
            }
            long j7 = j6;
            while (j7 > 0) {
                synchronized (Http2Stream.this) {
                    z6 = this.finished;
                    z7 = false;
                    if (this.readBuffer.size() + j7 > this.maxByteCount) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    r rVar = r.f11914a;
                }
                if (z8) {
                    bufferedSource.skip(j7);
                    Http2Stream.this.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z6) {
                    bufferedSource.skip(j7);
                    return;
                }
                long read = bufferedSource.read(this.receiveBuffer, j7);
                if (read != -1) {
                    j7 -= read;
                    Http2Stream http2Stream2 = Http2Stream.this;
                    synchronized (http2Stream2) {
                        try {
                            if (this.closed) {
                                this.receiveBuffer.b();
                            } else {
                                if (this.readBuffer.size() == 0) {
                                    z7 = true;
                                }
                                this.readBuffer.O(this.receiveBuffer);
                                if (z7) {
                                    s5.h.d(http2Stream2, "null cannot be cast to non-null type java.lang.Object");
                                    http2Stream2.notifyAll();
                                }
                            }
                        } finally {
                        }
                    }
                } else {
                    throw new EOFException();
                }
            }
            updateConnectionFlowControl(j6);
            Http2Stream.this.getConnection().getFlowControlListener$okhttp().receivingStreamWindowChanged(Http2Stream.this.getId(), Http2Stream.this.getReadBytes(), this.readBuffer.size());
        }

        public final void setClosed$okhttp(boolean z6) {
            this.closed = z6;
        }

        public final void setFinished$okhttp(boolean z6) {
            this.finished = z6;
        }

        public final void setTrailers(@Nullable t tVar) {
            this.trailers = tVar;
        }

        @Override // okio.Source
        @NotNull
        public w0 timeout() {
            return Http2Stream.this.getReadTimeout$okhttp();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public final class StreamTimeout extends okio.c {
        public StreamTimeout() {
        }

        public final void exitAndThrowIfTimedOut() {
            if (!exit()) {
            } else {
                throw newTimeoutException(null);
            }
        }

        @Override // okio.c
        @NotNull
        protected IOException newTimeoutException(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // okio.c
        protected void timedOut() {
            Http2Stream.this.closeLater(ErrorCode.CANCEL);
            Http2Stream.this.getConnection().sendDegradedPingLater$okhttp();
        }
    }

    public Http2Stream(int i6, @NotNull Http2Connection http2Connection, boolean z6, boolean z7, @Nullable t tVar) {
        s5.h.f(http2Connection, "connection");
        this.id = i6;
        this.connection = http2Connection;
        this.readBytes = new WindowCounter(i6);
        this.writeBytesMaximum = http2Connection.getPeerSettings().getInitialWindowSize();
        ArrayDeque<t> arrayDeque = new ArrayDeque<>();
        this.headersQueue = arrayDeque;
        this.source = new FramingSource(http2Connection.getOkHttpSettings().getInitialWindowSize(), z7);
        this.sink = new FramingSink(z6);
        this.readTimeout = new StreamTimeout();
        this.writeTimeout = new StreamTimeout();
        if (tVar != null) {
            if (!isLocallyInitiated()) {
                arrayDeque.add(tVar);
                return;
            }
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (isLocallyInitiated()) {
        } else {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    private final boolean closeInternal(ErrorCode errorCode, IOException iOException) {
        if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            if (getErrorCode$okhttp() != null) {
                return false;
            }
            this.errorCode = errorCode;
            this.errorException = iOException;
            s5.h.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
            if (getSource().getFinished$okhttp() && getSink().getFinished()) {
                return false;
            }
            r rVar = r.f11914a;
            this.connection.removeStream$okhttp(this.id);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean doReadTimeout() {
        if (this.connection.getClient$okhttp() && !getSink().getClosed() && !getSink().getFinished()) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ t takeHeaders$default(Http2Stream http2Stream, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        return http2Stream.takeHeaders(z6);
    }

    public final void addBytesToWriteWindow(long j6) {
        this.writeBytesMaximum += j6;
        if (j6 > 0) {
            s5.h.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    @Override // okio.Socket
    public void cancel() {
        closeLater(ErrorCode.CANCEL);
    }

    public final void cancelStreamIfNecessary$okhttp() {
        boolean z6;
        boolean isOpen;
        if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (getSource().getFinished$okhttp() || !getSource().getClosed$okhttp() || (!getSink().getFinished() && !getSink().getClosed())) {
                    z6 = false;
                    isOpen = isOpen();
                    r rVar = r.f11914a;
                }
                z6 = true;
                isOpen = isOpen();
                r rVar2 = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            close(ErrorCode.CANCEL, null);
        } else if (!isOpen) {
            this.connection.removeStream$okhttp(this.id);
        }
    }

    public final void checkOutNotClosed$okhttp() {
        if (!getSink().getClosed()) {
            if (!getSink().getFinished()) {
                if (getErrorCode$okhttp() != null) {
                    IOException iOException = this.errorException;
                    if (iOException == null) {
                        ErrorCode errorCode$okhttp = getErrorCode$okhttp();
                        s5.h.c(errorCode$okhttp);
                        throw new StreamResetException(errorCode$okhttp);
                    }
                    throw iOException;
                }
                return;
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    public final void close(@NotNull ErrorCode errorCode, @Nullable IOException iOException) {
        s5.h.f(errorCode, "rstStatusCode");
        if (!closeInternal(errorCode, iOException)) {
            return;
        }
        this.connection.writeSynReset$okhttp(this.id, errorCode);
    }

    public final void closeLater(@NotNull ErrorCode errorCode) {
        s5.h.f(errorCode, "errorCode");
        if (!closeInternal(errorCode, null)) {
            return;
        }
        this.connection.writeSynResetLater$okhttp(this.id, errorCode);
    }

    public final void enqueueTrailers(@NotNull t tVar) {
        s5.h.f(tVar, "trailers");
        synchronized (this) {
            if (!getSink().getFinished()) {
                if (tVar.size() != 0) {
                    getSink().setTrailers(tVar);
                    r rVar = r.f11914a;
                } else {
                    throw new IllegalArgumentException("trailers.size() == 0");
                }
            } else {
                throw new IllegalStateException("already finished");
            }
        }
    }

    @NotNull
    public final Http2Connection getConnection() {
        return this.connection;
    }

    @Nullable
    public final ErrorCode getErrorCode$okhttp() {
        ErrorCode errorCode;
        synchronized (this) {
            errorCode = this.errorCode;
        }
        return errorCode;
    }

    @Nullable
    public final IOException getErrorException$okhttp() {
        return this.errorException;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final WindowCounter getReadBytes() {
        return this.readBytes;
    }

    @NotNull
    public final StreamTimeout getReadTimeout$okhttp() {
        return this.readTimeout;
    }

    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    @NotNull
    public final StreamTimeout getWriteTimeout$okhttp() {
        return this.writeTimeout;
    }

    public final boolean isLocallyInitiated() {
        boolean z6;
        if ((this.id & 1) == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (this.connection.getClient$okhttp() == z6) {
            return true;
        }
        return false;
    }

    public final boolean isOpen() {
        synchronized (this) {
            try {
                if (getErrorCode$okhttp() != null) {
                    return false;
                }
                if (!getSource().getFinished$okhttp()) {
                    if (getSource().getClosed$okhttp()) {
                    }
                    return true;
                }
                if (getSink().getFinished() || getSink().getClosed()) {
                    if (this.hasResponseHeaders) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isSourceComplete() {
        boolean z6;
        synchronized (this) {
            if (getSource().getFinished$okhttp()) {
                if (getSource().getReadBuffer().u()) {
                    z6 = true;
                }
            }
            z6 = false;
        }
        return z6;
    }

    @Nullable
    public final t peekTrailers() {
        synchronized (this) {
            if (getSource().getFinished$okhttp() && getSource().getReceiveBuffer().u() && getSource().getReadBuffer().u()) {
                t trailers = getSource().getTrailers();
                if (trailers == null) {
                    trailers = t.f338f;
                }
                return trailers;
            }
            if (getErrorCode$okhttp() != null) {
                IOException iOException = this.errorException;
                if (iOException == null) {
                    ErrorCode errorCode$okhttp = getErrorCode$okhttp();
                    s5.h.c(errorCode$okhttp);
                    throw new StreamResetException(errorCode$okhttp);
                }
                throw iOException;
            }
            return null;
        }
    }

    @NotNull
    public final w0 readTimeout() {
        return this.readTimeout;
    }

    public final void receiveData(@NotNull BufferedSource bufferedSource, int i6) {
        s5.h.f(bufferedSource, "source");
        if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        getSource().receive$okhttp(bufferedSource, i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061 A[Catch: all -> 0x0056, TryCatch #0 {all -> 0x0056, blocks: (B:10:0x0038, B:12:0x003d, B:14:0x0045, B:17:0x004e, B:19:0x0061, B:20:0x0068, B:27:0x0058), top: B:9:0x0038 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void receiveHeaders(@NotNull t tVar, boolean z6) {
        boolean isOpen;
        s5.h.f(tVar, "headers");
        if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                if (this.hasResponseHeaders && tVar.a(Header.RESPONSE_STATUS_UTF8) == null && tVar.a(Header.TARGET_METHOD_UTF8) == null) {
                    getSource().setTrailers(tVar);
                    if (z6) {
                        getSource().setFinished$okhttp(true);
                    }
                    isOpen = isOpen();
                    s5.h.d(this, "null cannot be cast to non-null type java.lang.Object");
                    notifyAll();
                    r rVar = r.f11914a;
                }
                this.hasResponseHeaders = true;
                this.headersQueue.add(tVar);
                if (z6) {
                }
                isOpen = isOpen();
                s5.h.d(this, "null cannot be cast to non-null type java.lang.Object");
                notifyAll();
                r rVar2 = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!isOpen) {
            this.connection.removeStream$okhttp(this.id);
        }
    }

    public final void receiveRstStream(@NotNull ErrorCode errorCode) {
        s5.h.f(errorCode, "errorCode");
        synchronized (this) {
            try {
                if (getErrorCode$okhttp() == null) {
                    this.errorCode = errorCode;
                    s5.h.d(this, "null cannot be cast to non-null type java.lang.Object");
                    notifyAll();
                }
                r rVar = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setErrorCode$okhttp(@Nullable ErrorCode errorCode) {
        this.errorCode = errorCode;
    }

    public final void setErrorException$okhttp(@Nullable IOException iOException) {
        this.errorException = iOException;
    }

    public final void setWriteBytesMaximum$okhttp(long j6) {
        this.writeBytesMaximum = j6;
    }

    public final void setWriteBytesTotal$okhttp(long j6) {
        this.writeBytesTotal = j6;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x0011, B:13:0x001f, B:18:0x0029, B:25:0x0032, B:26:0x0037, B:30:0x0038, B:32:0x0040, B:35:0x004f, B:40:0x0060, B:39:0x0054, B:15:0x0024), top: B:2:0x0001, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0001 A[SYNTHETIC] */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final t takeHeaders(boolean z6) {
        t tVar;
        boolean z7;
        synchronized (this) {
            while (this.headersQueue.isEmpty() && getErrorCode$okhttp() == null) {
                try {
                    try {
                        if (!z6 && !doReadTimeout()) {
                            z7 = false;
                            if (z7) {
                                this.readTimeout.enter();
                            }
                            waitForIo$okhttp();
                            if (!z7) {
                                this.readTimeout.exitAndThrowIfTimedOut();
                            }
                        }
                        waitForIo$okhttp();
                        if (!z7) {
                        }
                    } catch (Throwable th) {
                        if (z7) {
                            this.readTimeout.exitAndThrowIfTimedOut();
                        }
                        throw th;
                    }
                    z7 = true;
                    if (z7) {
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!this.headersQueue.isEmpty()) {
                t removeFirst = this.headersQueue.removeFirst();
                s5.h.e(removeFirst, "removeFirst(...)");
                tVar = removeFirst;
            } else {
                IOException iOException = this.errorException;
                if (iOException == null) {
                    ErrorCode errorCode$okhttp = getErrorCode$okhttp();
                    s5.h.c(errorCode$okhttp);
                    throw new StreamResetException(errorCode$okhttp);
                }
                throw iOException;
            }
        }
        return tVar;
    }

    public final void waitForIo$okhttp() {
        try {
            s5.h.d(this, "null cannot be cast to non-null type java.lang.Object");
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final void writeHeaders(@NotNull List<Header> list, boolean z6, boolean z7) {
        s5.h.f(list, "responseHeaders");
        if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        synchronized (this) {
            try {
                this.hasResponseHeaders = true;
                if (z6) {
                    getSink().setFinished(true);
                    s5.h.d(this, "null cannot be cast to non-null type java.lang.Object");
                    notifyAll();
                }
                r rVar = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z7) {
            synchronized (this) {
                if (this.connection.getWriteBytesTotal() >= this.connection.getWriteBytesMaximum()) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            }
        }
        this.connection.writeHeaders$okhttp(this.id, z6, list);
        if (z7) {
            this.connection.flush();
        }
    }

    @NotNull
    public final w0 writeTimeout() {
        return this.writeTimeout;
    }

    @Override // okio.Socket
    @NotNull
    public FramingSink getSink() {
        return this.sink;
    }

    @Override // okio.Socket
    @NotNull
    public FramingSource getSource() {
        return this.source;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class FramingSink implements Sink {
        private boolean closed;
        private boolean finished;

        @NotNull
        private final okio.e sendBuffer;

        @Nullable
        private t trailers;

        public FramingSink(boolean z6) {
            this.finished = z6;
            this.sendBuffer = new okio.e();
        }

        /* JADX WARN: Finally extract failed */
        private final void emitFrame(boolean z6) {
            long min;
            boolean z7;
            boolean z8;
            Http2Stream http2Stream = Http2Stream.this;
            synchronized (http2Stream) {
                try {
                    http2Stream.getWriteTimeout$okhttp().enter();
                    while (http2Stream.getWriteBytesTotal() >= http2Stream.getWriteBytesMaximum() && !this.finished && !this.closed && http2Stream.getErrorCode$okhttp() == null) {
                        try {
                            http2Stream.waitForIo$okhttp();
                        } catch (Throwable th) {
                            http2Stream.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
                            throw th;
                        }
                    }
                    http2Stream.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
                    http2Stream.checkOutNotClosed$okhttp();
                    min = Math.min(http2Stream.getWriteBytesMaximum() - http2Stream.getWriteBytesTotal(), this.sendBuffer.size());
                    http2Stream.setWriteBytesTotal$okhttp(http2Stream.getWriteBytesTotal() + min);
                    if (z6 && min == this.sendBuffer.size()) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7;
                    r rVar = r.f11914a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            Http2Stream.this.getWriteTimeout$okhttp().enter();
            try {
                Http2Stream.this.getConnection().writeData(Http2Stream.this.getId(), z8, this.sendBuffer, min);
            } finally {
                Http2Stream.this.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            boolean z6;
            boolean z7;
            Http2Stream http2Stream = Http2Stream.this;
            if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(http2Stream)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + http2Stream);
            }
            Http2Stream http2Stream2 = Http2Stream.this;
            synchronized (http2Stream2) {
                if (this.closed) {
                    return;
                }
                if (http2Stream2.getErrorCode$okhttp() == null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                r rVar = r.f11914a;
                if (!Http2Stream.this.getSink().finished) {
                    if (this.sendBuffer.size() > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (this.trailers != null) {
                        while (this.sendBuffer.size() > 0) {
                            emitFrame(false);
                        }
                        Http2Connection connection = Http2Stream.this.getConnection();
                        int id = Http2Stream.this.getId();
                        t tVar = this.trailers;
                        s5.h.c(tVar);
                        connection.writeHeaders$okhttp(id, z6, _UtilJvmKt.toHeaderList(tVar));
                    } else if (z7) {
                        while (this.sendBuffer.size() > 0) {
                            emitFrame(true);
                        }
                    } else if (z6) {
                        Http2Stream.this.getConnection().writeData(Http2Stream.this.getId(), true, null, 0L);
                    }
                }
                Http2Stream http2Stream3 = Http2Stream.this;
                synchronized (http2Stream3) {
                    this.closed = true;
                    s5.h.d(http2Stream3, "null cannot be cast to non-null type java.lang.Object");
                    http2Stream3.notifyAll();
                    r rVar2 = r.f11914a;
                }
                Http2Stream.this.getConnection().flush();
                Http2Stream.this.cancelStreamIfNecessary$okhttp();
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() {
            Http2Stream http2Stream = Http2Stream.this;
            if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(http2Stream)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + http2Stream);
            }
            Http2Stream http2Stream2 = Http2Stream.this;
            synchronized (http2Stream2) {
                http2Stream2.checkOutNotClosed$okhttp();
                r rVar = r.f11914a;
            }
            while (this.sendBuffer.size() > 0) {
                emitFrame(false);
                Http2Stream.this.getConnection().flush();
            }
        }

        public final boolean getClosed() {
            return this.closed;
        }

        public final boolean getFinished() {
            return this.finished;
        }

        @Nullable
        public final t getTrailers() {
            return this.trailers;
        }

        public final void setClosed(boolean z6) {
            this.closed = z6;
        }

        public final void setFinished(boolean z6) {
            this.finished = z6;
        }

        public final void setTrailers(@Nullable t tVar) {
            this.trailers = tVar;
        }

        @Override // okio.Sink
        @NotNull
        public w0 timeout() {
            return Http2Stream.this.getWriteTimeout$okhttp();
        }

        @Override // okio.Sink
        public void write(@NotNull okio.e eVar, long j6) {
            s5.h.f(eVar, "source");
            Http2Stream http2Stream = Http2Stream.this;
            if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(http2Stream)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + http2Stream);
            }
            this.sendBuffer.write(eVar, j6);
            while (this.sendBuffer.size() >= Http2Stream.EMIT_BUFFER_SIZE) {
                emitFrame(false);
            }
        }

        public /* synthetic */ FramingSink(Http2Stream http2Stream, boolean z6, int i6, s5.f fVar) {
            this((i6 & 1) != 0 ? false : z6);
        }
    }
}
