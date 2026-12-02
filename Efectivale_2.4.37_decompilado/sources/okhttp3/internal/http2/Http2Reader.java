package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.http2.Hpack;
import okio.BufferedSource;
import okio.Source;
import okio.w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class Http2Reader implements Closeable {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final Logger logger;
    private final boolean client;

    @NotNull
    private final ContinuationSource continuation;

    @NotNull
    private final Hpack.Reader hpackReader;

    @NotNull
    private final BufferedSource source;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(s5.f fVar) {
            this();
        }

        @NotNull
        public final Logger getLogger() {
            return Http2Reader.logger;
        }

        public final int lengthWithoutPadding(int i6, int i7, int i8) {
            if ((i7 & 8) != 0) {
                i6--;
            }
            if (i8 <= i6) {
                return i6 - i8;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i8 + " > remaining length " + i6);
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public interface Handler {
        void ackSettings();

        void alternateService(int i6, @NotNull String str, @NotNull okio.f fVar, @NotNull String str2, int i7, long j6);

        void data(boolean z6, int i6, @NotNull BufferedSource bufferedSource, int i7);

        void goAway(int i6, @NotNull ErrorCode errorCode, @NotNull okio.f fVar);

        void headers(boolean z6, int i6, int i7, @NotNull List<Header> list);

        void ping(boolean z6, int i6, int i7);

        void priority(int i6, int i7, int i8, boolean z6);

        void pushPromise(int i6, int i7, @NotNull List<Header> list);

        void rstStream(int i6, @NotNull ErrorCode errorCode);

        void settings(boolean z6, @NotNull Settings settings);

        void windowUpdate(int i6, long j6);
    }

    static {
        Logger logger2 = Logger.getLogger(Http2.class.getName());
        s5.h.e(logger2, "getLogger(...)");
        logger = logger2;
    }

    public Http2Reader(@NotNull BufferedSource bufferedSource, boolean z6) {
        s5.h.f(bufferedSource, "source");
        this.source = bufferedSource;
        this.client = z6;
        ContinuationSource continuationSource = new ContinuationSource(bufferedSource);
        this.continuation = continuationSource;
        this.hpackReader = new Hpack.Reader(continuationSource, 4096, 0, 4, null);
    }

    private final void readData(Handler handler, int i6, int i7, int i8) {
        boolean z6;
        if (i8 != 0) {
            int i9 = 0;
            if ((i7 & 1) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if ((i7 & 32) == 0) {
                if ((i7 & 8) != 0) {
                    i9 = _UtilCommonKt.and(this.source.readByte(), 255);
                }
                handler.data(z6, i8, this.source, Companion.lengthWithoutPadding(i6, i7, i9));
                this.source.skip(i9);
                return;
            }
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
    }

    private final void readGoAway(Handler handler, int i6, int i7, int i8) {
        if (i6 >= 8) {
            if (i8 == 0) {
                int readInt = this.source.readInt();
                int readInt2 = this.source.readInt();
                int i9 = i6 - 8;
                ErrorCode fromHttp2 = ErrorCode.Companion.fromHttp2(readInt2);
                if (fromHttp2 != null) {
                    okio.f fVar = okio.f.f14178h;
                    if (i9 > 0) {
                        fVar = this.source.i(i9);
                    }
                    handler.goAway(readInt, fromHttp2, fVar);
                    return;
                }
                throw new IOException("TYPE_GOAWAY unexpected error code: " + readInt2);
            }
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        throw new IOException("TYPE_GOAWAY length < 8: " + i6);
    }

    private final List<Header> readHeaderBlock(int i6, int i7, int i8, int i9) {
        this.continuation.setLeft(i6);
        ContinuationSource continuationSource = this.continuation;
        continuationSource.setLength(continuationSource.getLeft());
        this.continuation.setPadding(i7);
        this.continuation.setFlags(i8);
        this.continuation.setStreamId(i9);
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private final void readHeaders(Handler handler, int i6, int i7, int i8) {
        boolean z6;
        if (i8 != 0) {
            int i9 = 0;
            if ((i7 & 1) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            if ((i7 & 8) != 0) {
                i9 = _UtilCommonKt.and(this.source.readByte(), 255);
            }
            if ((i7 & 32) != 0) {
                readPriority(handler, i8);
                i6 -= 5;
            }
            handler.headers(z6, i8, -1, readHeaderBlock(Companion.lengthWithoutPadding(i6, i7, i9), i9, i7, i8));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
    }

    private final void readPing(Handler handler, int i6, int i7, int i8) {
        if (i6 == 8) {
            if (i8 == 0) {
                int readInt = this.source.readInt();
                int readInt2 = this.source.readInt();
                boolean z6 = true;
                if ((i7 & 1) == 0) {
                    z6 = false;
                }
                handler.ping(z6, readInt, readInt2);
                return;
            }
            throw new IOException("TYPE_PING streamId != 0");
        }
        throw new IOException("TYPE_PING length != 8: " + i6);
    }

    private final void readPriority(Handler handler, int i6, int i7, int i8) {
        if (i6 == 5) {
            if (i8 != 0) {
                readPriority(handler, i8);
                return;
            }
            throw new IOException("TYPE_PRIORITY streamId == 0");
        }
        throw new IOException("TYPE_PRIORITY length: " + i6 + " != 5");
    }

    private final void readPushPromise(Handler handler, int i6, int i7, int i8) {
        int i9;
        if (i8 != 0) {
            if ((i7 & 8) != 0) {
                i9 = _UtilCommonKt.and(this.source.readByte(), 255);
            } else {
                i9 = 0;
            }
            handler.pushPromise(i8, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock(Companion.lengthWithoutPadding(i6 - 4, i7, i9), i9, i7, i8));
            return;
        }
        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
    }

    private final void readRstStream(Handler handler, int i6, int i7, int i8) {
        if (i6 == 4) {
            if (i8 != 0) {
                int readInt = this.source.readInt();
                ErrorCode fromHttp2 = ErrorCode.Companion.fromHttp2(readInt);
                if (fromHttp2 != null) {
                    handler.rstStream(i8, fromHttp2);
                    return;
                }
                throw new IOException("TYPE_RST_STREAM unexpected error code: " + readInt);
            }
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        throw new IOException("TYPE_RST_STREAM length: " + i6 + " != 4");
    }

    private final void readSettings(Handler handler, int i6, int i7, int i8) {
        int readInt;
        if (i8 == 0) {
            if ((i7 & 1) != 0) {
                if (i6 == 0) {
                    handler.ackSettings();
                    return;
                }
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            if (i6 % 6 == 0) {
                Settings settings = new Settings();
                v5.a h6 = v5.d.h(v5.d.i(0, i6), 6);
                int a7 = h6.a();
                int b7 = h6.b();
                int c7 = h6.c();
                if ((c7 > 0 && a7 <= b7) || (c7 < 0 && b7 <= a7)) {
                    while (true) {
                        int and = _UtilCommonKt.and(this.source.readShort(), Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        readInt = this.source.readInt();
                        if (and != 2) {
                            if (and != 4) {
                                if (and == 5 && (readInt < 16384 || readInt > 16777215)) {
                                    break;
                                }
                            } else if (readInt < 0) {
                                throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                            }
                        } else if (readInt != 0 && readInt != 1) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                        }
                        settings.set(and, readInt);
                        if (a7 == b7) {
                            break;
                        } else {
                            a7 += c7;
                        }
                    }
                    throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + readInt);
                }
                handler.settings(false, settings);
                return;
            }
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i6);
        }
        throw new IOException("TYPE_SETTINGS streamId != 0");
    }

    private final void readWindowUpdate(Handler handler, int i6, int i7, int i8) {
        int i9;
        try {
            if (i6 == 4) {
                try {
                    long and = _UtilCommonKt.and(this.source.readInt(), 2147483647L);
                    if (and != 0) {
                        Logger logger2 = logger;
                        if (logger2.isLoggable(Level.FINE)) {
                            i9 = i8;
                            logger2.fine(Http2.INSTANCE.frameLogWindowUpdate(true, i8, i6, and));
                        } else {
                            i9 = i8;
                        }
                        handler.windowUpdate(i9, and);
                        return;
                    }
                    throw new IOException("windowSizeIncrement was 0");
                } catch (Exception e6) {
                    e = e6;
                    Exception exc = e;
                    logger.fine(Http2.INSTANCE.frameLog(true, i8, i6, 8, i7));
                    throw exc;
                }
            }
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i6);
        } catch (Exception e7) {
            e = e7;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.source.close();
    }

    public final boolean nextFrame(boolean z6, @NotNull Handler handler) {
        s5.h.f(handler, "handler");
        try {
            this.source.n0(9L);
            int readMedium = _UtilCommonKt.readMedium(this.source);
            if (readMedium <= 16384) {
                int and = _UtilCommonKt.and(this.source.readByte(), 255);
                int and2 = _UtilCommonKt.and(this.source.readByte(), 255);
                int readInt = this.source.readInt() & Integer.MAX_VALUE;
                if (and != 8) {
                    Logger logger2 = logger;
                    if (logger2.isLoggable(Level.FINE)) {
                        logger2.fine(Http2.INSTANCE.frameLog(true, readInt, readMedium, and, and2));
                    }
                }
                if (z6 && and != 4) {
                    throw new IOException("Expected a SETTINGS frame but was " + Http2.INSTANCE.formattedType$okhttp(and));
                }
                switch (and) {
                    case 0:
                        readData(handler, readMedium, and2, readInt);
                        return true;
                    case 1:
                        readHeaders(handler, readMedium, and2, readInt);
                        return true;
                    case 2:
                        readPriority(handler, readMedium, and2, readInt);
                        return true;
                    case 3:
                        readRstStream(handler, readMedium, and2, readInt);
                        return true;
                    case 4:
                        readSettings(handler, readMedium, and2, readInt);
                        return true;
                    case 5:
                        readPushPromise(handler, readMedium, and2, readInt);
                        return true;
                    case 6:
                        readPing(handler, readMedium, and2, readInt);
                        return true;
                    case 7:
                        readGoAway(handler, readMedium, and2, readInt);
                        return true;
                    case 8:
                        readWindowUpdate(handler, readMedium, and2, readInt);
                        return true;
                    default:
                        this.source.skip(readMedium);
                        return true;
                }
            }
            throw new IOException("FRAME_SIZE_ERROR: " + readMedium);
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void readConnectionPreface(@NotNull Handler handler) {
        s5.h.f(handler, "handler");
        if (this.client) {
            if (!nextFrame(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        BufferedSource bufferedSource = this.source;
        okio.f fVar = Http2.CONNECTION_PREFACE;
        okio.f i6 = bufferedSource.i(fVar.z());
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(_UtilJvmKt.format("<< CONNECTION " + i6.j(), new Object[0]));
        }
        if (s5.h.a(fVar, i6)) {
            return;
        }
        throw new IOException("Expected a connection header but was " + i6.F());
    }

    private final void readPriority(Handler handler, int i6) {
        int readInt = this.source.readInt();
        handler.priority(i6, readInt & Integer.MAX_VALUE, _UtilCommonKt.and(this.source.readByte(), 255) + 1, (Integer.MIN_VALUE & readInt) != 0);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class ContinuationSource implements Source {
        private int flags;
        private int left;
        private int length;
        private int padding;

        @NotNull
        private final BufferedSource source;
        private int streamId;

        public ContinuationSource(@NotNull BufferedSource bufferedSource) {
            s5.h.f(bufferedSource, "source");
            this.source = bufferedSource;
        }

        private final void readContinuationHeader() {
            int i6 = this.streamId;
            int readMedium = _UtilCommonKt.readMedium(this.source);
            this.left = readMedium;
            this.length = readMedium;
            int and = _UtilCommonKt.and(this.source.readByte(), 255);
            this.flags = _UtilCommonKt.and(this.source.readByte(), 255);
            Companion companion = Http2Reader.Companion;
            if (companion.getLogger().isLoggable(Level.FINE)) {
                companion.getLogger().fine(Http2.INSTANCE.frameLog(true, this.streamId, this.length, and, this.flags));
            }
            int readInt = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = readInt;
            if (and == 9) {
                if (readInt == i6) {
                } else {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(and + " != TYPE_CONTINUATION");
            }
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getLength() {
            return this.length;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final int getStreamId() {
            return this.streamId;
        }

        @Override // okio.Source
        public long read(@NotNull okio.e eVar, long j6) {
            s5.h.f(eVar, "sink");
            while (true) {
                int i6 = this.left;
                if (i6 == 0) {
                    this.source.skip(this.padding);
                    this.padding = 0;
                    if ((this.flags & 4) != 0) {
                        return -1L;
                    }
                    readContinuationHeader();
                } else {
                    long read = this.source.read(eVar, Math.min(j6, i6));
                    if (read == -1) {
                        return -1L;
                    }
                    this.left -= (int) read;
                    return read;
                }
            }
        }

        public final void setFlags(int i6) {
            this.flags = i6;
        }

        public final void setLeft(int i6) {
            this.left = i6;
        }

        public final void setLength(int i6) {
            this.length = i6;
        }

        public final void setPadding(int i6) {
            this.padding = i6;
        }

        public final void setStreamId(int i6) {
            this.streamId = i6;
        }

        @Override // okio.Source
        @NotNull
        public w0 timeout() {
            return this.source.timeout();
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
