package okhttp3.internal.http2;

import a6.t;
import g5.r;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.BufferedSocket;
import okhttp3.internal.http2.FlowControlListener;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Reader;
import okhttp3.internal.http2.flowcontrol.WindowCounter;
import okhttp3.internal.platform.Platform;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.p;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class Http2Connection implements Closeable, Lockable {
    public static final int AWAIT_PING = 3;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final Settings DEFAULT_SETTINGS;
    public static final int DEGRADED_PING = 2;
    public static final int DEGRADED_PONG_TIMEOUT_NS = 1000000000;
    public static final int INTERVAL_PING = 1;
    public static final int OKHTTP_CLIENT_WINDOW_SIZE = 16777216;
    private long awaitPingsSent;
    private long awaitPongsReceived;
    private final boolean client;

    @NotNull
    private final String connectionName;

    @NotNull
    private final Set<Integer> currentPushRequests;
    private long degradedPingsSent;
    private long degradedPongDeadlineNs;
    private long degradedPongsReceived;

    @NotNull
    private final FlowControlListener flowControlListener;
    private long intervalPingsSent;
    private long intervalPongsReceived;
    private boolean isShutdown;
    private int lastGoodStreamId;

    @NotNull
    private final Listener listener;
    private int nextStreamId;

    @NotNull
    private final Settings okHttpSettings;

    @NotNull
    private Settings peerSettings;

    @NotNull
    private final PushObserver pushObserver;

    @NotNull
    private final TaskQueue pushQueue;

    @NotNull
    private final WindowCounter readBytes;

    @NotNull
    private final ReaderRunnable readerRunnable;

    @NotNull
    private final TaskQueue settingsListenerQueue;

    @NotNull
    private final BufferedSocket socket;

    @NotNull
    private final Map<Integer, Http2Stream> streams;

    @NotNull
    private final TaskRunner taskRunner;
    private long writeBytesMaximum;
    private long writeBytesTotal;

    @NotNull
    private final Http2Writer writer;

    @NotNull
    private final TaskQueue writerQueue;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Builder {
        private boolean client;
        public String connectionName;

        @NotNull
        private FlowControlListener flowControlListener;

        @NotNull
        private Listener listener;
        private int pingIntervalMillis;

        @NotNull
        private PushObserver pushObserver;
        public BufferedSocket socket;

        @NotNull
        private final TaskRunner taskRunner;

        public Builder(boolean z6, @NotNull TaskRunner taskRunner) {
            s5.h.f(taskRunner, "taskRunner");
            this.client = z6;
            this.taskRunner = taskRunner;
            this.listener = Listener.REFUSE_INCOMING_STREAMS;
            this.pushObserver = PushObserver.CANCEL;
            this.flowControlListener = FlowControlListener.None.INSTANCE;
        }

        @NotNull
        public final Http2Connection build() {
            return new Http2Connection(this);
        }

        @NotNull
        public final Builder flowControlListener(@NotNull FlowControlListener flowControlListener) {
            s5.h.f(flowControlListener, "flowControlListener");
            this.flowControlListener = flowControlListener;
            return this;
        }

        public final boolean getClient$okhttp() {
            return this.client;
        }

        @NotNull
        public final String getConnectionName$okhttp() {
            String str = this.connectionName;
            if (str != null) {
                return str;
            }
            s5.h.v("connectionName");
            return null;
        }

        @NotNull
        public final FlowControlListener getFlowControlListener$okhttp() {
            return this.flowControlListener;
        }

        @NotNull
        public final Listener getListener$okhttp() {
            return this.listener;
        }

        public final int getPingIntervalMillis$okhttp() {
            return this.pingIntervalMillis;
        }

        @NotNull
        public final PushObserver getPushObserver$okhttp() {
            return this.pushObserver;
        }

        @NotNull
        public final BufferedSocket getSocket$okhttp() {
            BufferedSocket bufferedSocket = this.socket;
            if (bufferedSocket != null) {
                return bufferedSocket;
            }
            s5.h.v("socket");
            return null;
        }

        @NotNull
        public final TaskRunner getTaskRunner$okhttp() {
            return this.taskRunner;
        }

        @NotNull
        public final Builder listener(@NotNull Listener listener) {
            s5.h.f(listener, "listener");
            this.listener = listener;
            return this;
        }

        @NotNull
        public final Builder pingIntervalMillis(int i6) {
            this.pingIntervalMillis = i6;
            return this;
        }

        @NotNull
        public final Builder pushObserver(@NotNull PushObserver pushObserver) {
            s5.h.f(pushObserver, "pushObserver");
            this.pushObserver = pushObserver;
            return this;
        }

        public final void setClient$okhttp(boolean z6) {
            this.client = z6;
        }

        public final void setConnectionName$okhttp(@NotNull String str) {
            s5.h.f(str, "<set-?>");
            this.connectionName = str;
        }

        public final void setFlowControlListener$okhttp(@NotNull FlowControlListener flowControlListener) {
            s5.h.f(flowControlListener, "<set-?>");
            this.flowControlListener = flowControlListener;
        }

        public final void setListener$okhttp(@NotNull Listener listener) {
            s5.h.f(listener, "<set-?>");
            this.listener = listener;
        }

        public final void setPingIntervalMillis$okhttp(int i6) {
            this.pingIntervalMillis = i6;
        }

        public final void setPushObserver$okhttp(@NotNull PushObserver pushObserver) {
            s5.h.f(pushObserver, "<set-?>");
            this.pushObserver = pushObserver;
        }

        public final void setSocket$okhttp(@NotNull BufferedSocket bufferedSocket) {
            s5.h.f(bufferedSocket, "<set-?>");
            this.socket = bufferedSocket;
        }

        @NotNull
        public final Builder socket(@NotNull BufferedSocket bufferedSocket, @NotNull String str) {
            String str2;
            s5.h.f(bufferedSocket, "socket");
            s5.h.f(str, "peerName");
            setSocket$okhttp(bufferedSocket);
            if (this.client) {
                str2 = _UtilJvmKt.okHttpName + ' ' + str;
            } else {
                str2 = "MockWebServer " + str;
            }
            setConnectionName$okhttp(str2);
            return this;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(s5.f fVar) {
            this();
        }

        @NotNull
        public final Settings getDEFAULT_SETTINGS() {
            return Http2Connection.DEFAULT_SETTINGS;
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static abstract class Listener {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @JvmField
        @NotNull
        public static final Listener REFUSE_INCOMING_STREAMS = new Listener() { // from class: okhttp3.internal.http2.Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1
            @Override // okhttp3.internal.http2.Http2Connection.Listener
            public void onStream(Http2Stream http2Stream) {
                s5.h.f(http2Stream, "stream");
                http2Stream.close(ErrorCode.REFUSED_STREAM, null);
            }
        };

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

        public void onSettings(@NotNull Http2Connection http2Connection, @NotNull Settings settings) {
            s5.h.f(http2Connection, "connection");
            s5.h.f(settings, "settings");
        }

        public abstract void onStream(@NotNull Http2Stream http2Stream);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class ReaderRunnable implements Http2Reader.Handler, Function0<r> {

        @NotNull
        private final Http2Reader reader;
        final /* synthetic */ Http2Connection this$0;

        public ReaderRunnable(@NotNull Http2Connection http2Connection, Http2Reader http2Reader) {
            s5.h.f(http2Reader, "reader");
            this.this$0 = http2Connection;
            this.reader = http2Reader;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r applyAndAckSettings$lambda$0$0$1(Http2Connection http2Connection, p pVar) {
            http2Connection.getListener$okhttp().onSettings(http2Connection, (Settings) pVar.f14610b);
            return r.f11914a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r headers$lambda$0$0(Http2Connection http2Connection, Http2Stream http2Stream) {
            try {
                http2Connection.getListener$okhttp().onStream(http2Stream);
            } catch (IOException e6) {
                Platform.Companion.get().log("Http2Connection.Listener failure for " + http2Connection.getConnectionName$okhttp(), 4, e6);
                try {
                    http2Stream.close(ErrorCode.PROTOCOL_ERROR, e6);
                } catch (IOException unused) {
                }
            }
            return r.f11914a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r ping$lambda$1(Http2Connection http2Connection, int i6, int i7) {
            http2Connection.writePing(true, i6, i7);
            return r.f11914a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final r settings$lambda$0(ReaderRunnable readerRunnable, boolean z6, Settings settings) {
            readerRunnable.applyAndAckSettings(z6, settings);
            return r.f11914a;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void alternateService(int i6, @NotNull String str, @NotNull okio.f fVar, @NotNull String str2, int i7, long j6) {
            s5.h.f(str, "origin");
            s5.h.f(fVar, "protocol");
            s5.h.f(str2, "host");
        }

        public final void applyAndAckSettings(boolean z6, @NotNull Settings settings) {
            long initialWindowSize;
            int i6;
            Http2Stream[] http2StreamArr;
            Http2Stream[] http2StreamArr2;
            Settings settings2 = settings;
            s5.h.f(settings2, "settings");
            final p pVar = new p();
            Http2Writer writer = this.this$0.getWriter();
            final Http2Connection http2Connection = this.this$0;
            synchronized (writer) {
                synchronized (http2Connection) {
                    try {
                        Settings peerSettings = http2Connection.getPeerSettings();
                        if (!z6) {
                            Settings settings3 = new Settings();
                            settings3.merge(peerSettings);
                            settings3.merge(settings2);
                            settings2 = settings3;
                        }
                        pVar.f14610b = settings2;
                        initialWindowSize = settings2.getInitialWindowSize() - peerSettings.getInitialWindowSize();
                        if (initialWindowSize != 0 && !http2Connection.getStreams$okhttp().isEmpty()) {
                            http2StreamArr = (Http2Stream[]) http2Connection.getStreams$okhttp().values().toArray(new Http2Stream[0]);
                            http2StreamArr2 = http2StreamArr;
                            http2Connection.setPeerSettings((Settings) pVar.f14610b);
                            TaskQueue.execute$default(http2Connection.settingsListenerQueue, http2Connection.getConnectionName$okhttp() + " onSettings", 0L, false, new Function0() { // from class: okhttp3.internal.http2.l
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    r applyAndAckSettings$lambda$0$0$1;
                                    applyAndAckSettings$lambda$0$0$1 = Http2Connection.ReaderRunnable.applyAndAckSettings$lambda$0$0$1(Http2Connection.this, pVar);
                                    return applyAndAckSettings$lambda$0$0$1;
                                }
                            }, 6, null);
                            r rVar = r.f11914a;
                        }
                        http2StreamArr = null;
                        http2StreamArr2 = http2StreamArr;
                        http2Connection.setPeerSettings((Settings) pVar.f14610b);
                        TaskQueue.execute$default(http2Connection.settingsListenerQueue, http2Connection.getConnectionName$okhttp() + " onSettings", 0L, false, new Function0() { // from class: okhttp3.internal.http2.l
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                r applyAndAckSettings$lambda$0$0$1;
                                applyAndAckSettings$lambda$0$0$1 = Http2Connection.ReaderRunnable.applyAndAckSettings$lambda$0$0$1(Http2Connection.this, pVar);
                                return applyAndAckSettings$lambda$0$0$1;
                            }
                        }, 6, null);
                        r rVar2 = r.f11914a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                try {
                    http2Connection.getWriter().applyAndAckSettings((Settings) pVar.f14610b);
                } catch (IOException e6) {
                    http2Connection.failConnection(e6);
                }
                r rVar3 = r.f11914a;
            }
            if (http2StreamArr2 != null) {
                for (Http2Stream http2Stream : http2StreamArr2) {
                    synchronized (http2Stream) {
                        http2Stream.addBytesToWriteWindow(initialWindowSize);
                        r rVar4 = r.f11914a;
                    }
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void data(boolean z6, int i6, @NotNull BufferedSource bufferedSource, int i7) {
            s5.h.f(bufferedSource, "source");
            if (this.this$0.pushedStream$okhttp(i6)) {
                this.this$0.pushDataLater$okhttp(i6, bufferedSource, i7, z6);
                return;
            }
            Http2Stream stream = this.this$0.getStream(i6);
            if (stream == null) {
                this.this$0.writeSynResetLater$okhttp(i6, ErrorCode.PROTOCOL_ERROR);
                long j6 = i7;
                this.this$0.updateConnectionFlowControl$okhttp(j6);
                bufferedSource.skip(j6);
                return;
            }
            stream.receiveData(bufferedSource, i7);
            if (z6) {
                stream.receiveHeaders(t.f338f, true);
            }
        }

        @NotNull
        public final Http2Reader getReader$okhttp() {
            return this.reader;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void goAway(int i6, @NotNull ErrorCode errorCode, @NotNull okio.f fVar) {
            int i7;
            Object[] array;
            s5.h.f(errorCode, "errorCode");
            s5.h.f(fVar, "debugData");
            fVar.z();
            Http2Connection http2Connection = this.this$0;
            synchronized (http2Connection) {
                array = http2Connection.getStreams$okhttp().values().toArray(new Http2Stream[0]);
                http2Connection.isShutdown = true;
                r rVar = r.f11914a;
            }
            for (Http2Stream http2Stream : (Http2Stream[]) array) {
                if (http2Stream.getId() > i6 && http2Stream.isLocallyInitiated()) {
                    http2Stream.receiveRstStream(ErrorCode.REFUSED_STREAM);
                    this.this$0.removeStream$okhttp(http2Stream.getId());
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void headers(boolean z6, int i6, int i7, @NotNull List<Header> list) {
            s5.h.f(list, "headerBlock");
            if (this.this$0.pushedStream$okhttp(i6)) {
                this.this$0.pushHeadersLater$okhttp(i6, list, z6);
                return;
            }
            final Http2Connection http2Connection = this.this$0;
            synchronized (http2Connection) {
                Http2Stream stream = http2Connection.getStream(i6);
                if (stream == null) {
                    if (http2Connection.isShutdown) {
                        return;
                    }
                    if (i6 <= http2Connection.getLastGoodStreamId$okhttp()) {
                        return;
                    }
                    if (i6 % 2 == http2Connection.getNextStreamId$okhttp() % 2) {
                        return;
                    }
                    final Http2Stream http2Stream = new Http2Stream(i6, http2Connection, false, z6, _UtilJvmKt.toHeaders(list));
                    http2Connection.setLastGoodStreamId$okhttp(i6);
                    http2Connection.getStreams$okhttp().put(Integer.valueOf(i6), http2Stream);
                    TaskQueue.execute$default(http2Connection.taskRunner.newQueue(), http2Connection.getConnectionName$okhttp() + '[' + i6 + "] onStream", 0L, false, new Function0() { // from class: okhttp3.internal.http2.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            r headers$lambda$0$0;
                            headers$lambda$0$0 = Http2Connection.ReaderRunnable.headers$lambda$0$0(Http2Connection.this, http2Stream);
                            return headers$lambda$0$0;
                        }
                    }, 6, null);
                    return;
                }
                r rVar = r.f11914a;
                stream.receiveHeaders(_UtilJvmKt.toHeaders(list), z6);
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m17invoke();
            return r.f11914a;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void ping(boolean z6, final int i6, final int i7) {
            if (!z6) {
                TaskQueue taskQueue = this.this$0.writerQueue;
                String str = this.this$0.getConnectionName$okhttp() + " ping";
                final Http2Connection http2Connection = this.this$0;
                TaskQueue.execute$default(taskQueue, str, 0L, false, new Function0() { // from class: okhttp3.internal.http2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        r ping$lambda$1;
                        ping$lambda$1 = Http2Connection.ReaderRunnable.ping$lambda$1(Http2Connection.this, i6, i7);
                        return ping$lambda$1;
                    }
                }, 6, null);
                return;
            }
            Http2Connection http2Connection2 = this.this$0;
            synchronized (http2Connection2) {
                try {
                    if (i6 == 1) {
                        http2Connection2.intervalPongsReceived++;
                    } else if (i6 == 2) {
                        http2Connection2.degradedPongsReceived++;
                    } else {
                        if (i6 == 3) {
                            http2Connection2.awaitPongsReceived++;
                            s5.h.d(http2Connection2, "null cannot be cast to non-null type java.lang.Object");
                            http2Connection2.notifyAll();
                        }
                        r rVar = r.f11914a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void pushPromise(int i6, int i7, @NotNull List<Header> list) {
            s5.h.f(list, "requestHeaders");
            this.this$0.pushRequestLater$okhttp(i7, list);
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void rstStream(int i6, @NotNull ErrorCode errorCode) {
            s5.h.f(errorCode, "errorCode");
            if (this.this$0.pushedStream$okhttp(i6)) {
                this.this$0.pushResetLater$okhttp(i6, errorCode);
                return;
            }
            Http2Stream removeStream$okhttp = this.this$0.removeStream$okhttp(i6);
            if (removeStream$okhttp != null) {
                removeStream$okhttp.receiveRstStream(errorCode);
            }
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void settings(final boolean z6, @NotNull final Settings settings) {
            s5.h.f(settings, "settings");
            TaskQueue.execute$default(this.this$0.writerQueue, this.this$0.getConnectionName$okhttp() + " applyAndAckSettings", 0L, false, new Function0() { // from class: okhttp3.internal.http2.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    r rVar;
                    rVar = Http2Connection.ReaderRunnable.settings$lambda$0(Http2Connection.ReaderRunnable.this, z6, settings);
                    return rVar;
                }
            }, 6, null);
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void windowUpdate(int i6, long j6) {
            if (i6 == 0) {
                Http2Connection http2Connection = this.this$0;
                synchronized (http2Connection) {
                    http2Connection.writeBytesMaximum = http2Connection.getWriteBytesMaximum() + j6;
                    s5.h.d(http2Connection, "null cannot be cast to non-null type java.lang.Object");
                    http2Connection.notifyAll();
                    r rVar = r.f11914a;
                }
                return;
            }
            Http2Stream stream = this.this$0.getStream(i6);
            if (stream != null) {
                synchronized (stream) {
                    stream.addBytesToWriteWindow(j6);
                    r rVar2 = r.f11914a;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.http2.ErrorCode] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, okhttp3.internal.http2.Http2Reader] */
        /* renamed from: invoke, reason: collision with other method in class */
        public void m17invoke() {
            ErrorCode errorCode;
            ErrorCode errorCode2 = ErrorCode.INTERNAL_ERROR;
            IOException e6 = null;
            try {
                try {
                    this.reader.readConnectionPreface(this);
                    do {
                    } while (this.reader.nextFrame(false, this));
                    ErrorCode errorCode3 = ErrorCode.NO_ERROR;
                    try {
                        this.this$0.close$okhttp(errorCode3, ErrorCode.CANCEL, null);
                        errorCode = errorCode3;
                    } catch (IOException e7) {
                        e6 = e7;
                        ErrorCode errorCode4 = ErrorCode.PROTOCOL_ERROR;
                        Http2Connection http2Connection = this.this$0;
                        http2Connection.close$okhttp(errorCode4, errorCode4, e6);
                        errorCode = http2Connection;
                        errorCode2 = this.reader;
                        _UtilCommonKt.closeQuietly(errorCode2);
                    }
                } catch (Throwable th) {
                    th = th;
                    this.this$0.close$okhttp(errorCode, errorCode2, e6);
                    _UtilCommonKt.closeQuietly(this.reader);
                    throw th;
                }
            } catch (IOException e8) {
                e6 = e8;
            } catch (Throwable th2) {
                th = th2;
                errorCode = errorCode2;
                this.this$0.close$okhttp(errorCode, errorCode2, e6);
                _UtilCommonKt.closeQuietly(this.reader);
                throw th;
            }
            errorCode2 = this.reader;
            _UtilCommonKt.closeQuietly(errorCode2);
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void ackSettings() {
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void priority(int i6, int i7, int i8, boolean z6) {
        }
    }

    static {
        Settings settings = new Settings();
        settings.set(4, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        settings.set(5, Http2.INITIAL_MAX_FRAME_SIZE);
        DEFAULT_SETTINGS = settings;
    }

    public Http2Connection(@NotNull Builder builder) {
        int i6;
        s5.h.f(builder, "builder");
        boolean client$okhttp = builder.getClient$okhttp();
        this.client = client$okhttp;
        this.listener = builder.getListener$okhttp();
        this.streams = new LinkedHashMap();
        String connectionName$okhttp = builder.getConnectionName$okhttp();
        this.connectionName = connectionName$okhttp;
        if (builder.getClient$okhttp()) {
            i6 = 3;
        } else {
            i6 = 2;
        }
        this.nextStreamId = i6;
        TaskRunner taskRunner$okhttp = builder.getTaskRunner$okhttp();
        this.taskRunner = taskRunner$okhttp;
        TaskQueue newQueue = taskRunner$okhttp.newQueue();
        this.writerQueue = newQueue;
        this.pushQueue = taskRunner$okhttp.newQueue();
        this.settingsListenerQueue = taskRunner$okhttp.newQueue();
        this.pushObserver = builder.getPushObserver$okhttp();
        this.flowControlListener = builder.getFlowControlListener$okhttp();
        Settings settings = new Settings();
        if (builder.getClient$okhttp()) {
            settings.set(4, OKHTTP_CLIENT_WINDOW_SIZE);
        }
        this.okHttpSettings = settings;
        this.peerSettings = DEFAULT_SETTINGS;
        this.readBytes = new WindowCounter(0);
        this.writeBytesMaximum = this.peerSettings.getInitialWindowSize();
        BufferedSocket socket$okhttp = builder.getSocket$okhttp();
        this.socket = socket$okhttp;
        this.writer = new Http2Writer(socket$okhttp.getSink(), client$okhttp);
        this.readerRunnable = new ReaderRunnable(this, new Http2Reader(socket$okhttp.getSource(), client$okhttp));
        this.currentPushRequests = new LinkedHashSet();
        if (builder.getPingIntervalMillis$okhttp() != 0) {
            final long nanos = TimeUnit.MILLISECONDS.toNanos(builder.getPingIntervalMillis$okhttp());
            newQueue.schedule(connectionName$okhttp + " ping", nanos, new Function0() { // from class: okhttp3.internal.http2.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    long _init_$lambda$0;
                    _init_$lambda$0 = Http2Connection._init_$lambda$0(Http2Connection.this, nanos);
                    return Long.valueOf(_init_$lambda$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$0(Http2Connection http2Connection, long j6) {
        boolean z6;
        synchronized (http2Connection) {
            long j7 = http2Connection.intervalPongsReceived;
            long j8 = http2Connection.intervalPingsSent;
            if (j7 < j8) {
                z6 = true;
            } else {
                http2Connection.intervalPingsSent = j8 + 1;
                z6 = false;
            }
        }
        if (z6) {
            http2Connection.failConnection(null);
            return -1L;
        }
        http2Connection.writePing(false, 1, 0);
        return j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void failConnection(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        close$okhttp(errorCode, errorCode, iOException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r pushDataLater$lambda$0(Http2Connection http2Connection, int i6, okio.e eVar, int i7, boolean z6) {
        try {
            boolean onData = http2Connection.pushObserver.onData(i6, eVar, i7, z6);
            if (onData) {
                http2Connection.writer.rstStream(i6, ErrorCode.CANCEL);
            }
            if (onData || z6) {
                synchronized (http2Connection) {
                    http2Connection.currentPushRequests.remove(Integer.valueOf(i6));
                    r rVar = r.f11914a;
                }
            }
        } catch (IOException unused) {
        }
        return r.f11914a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r pushHeadersLater$lambda$0(Http2Connection http2Connection, int i6, List list, boolean z6) {
        boolean onHeaders = http2Connection.pushObserver.onHeaders(i6, list, z6);
        if (onHeaders) {
            try {
                http2Connection.writer.rstStream(i6, ErrorCode.CANCEL);
            } catch (IOException unused) {
            }
        }
        if (onHeaders || z6) {
            synchronized (http2Connection) {
                http2Connection.currentPushRequests.remove(Integer.valueOf(i6));
                r rVar = r.f11914a;
            }
        }
        return r.f11914a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r pushRequestLater$lambda$1(Http2Connection http2Connection, int i6, List list) {
        if (http2Connection.pushObserver.onRequest(i6, list)) {
            try {
                http2Connection.writer.rstStream(i6, ErrorCode.CANCEL);
                synchronized (http2Connection) {
                    http2Connection.currentPushRequests.remove(Integer.valueOf(i6));
                    r rVar = r.f11914a;
                }
            } catch (IOException unused) {
            }
        }
        return r.f11914a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r pushResetLater$lambda$0(Http2Connection http2Connection, int i6, ErrorCode errorCode) {
        http2Connection.pushObserver.onReset(i6, errorCode);
        synchronized (http2Connection) {
            http2Connection.currentPushRequests.remove(Integer.valueOf(i6));
        }
        return r.f11914a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r sendDegradedPingLater$lambda$1(Http2Connection http2Connection) {
        http2Connection.writePing(false, 2, 0);
        return r.f11914a;
    }

    public static /* synthetic */ void start$default(Http2Connection http2Connection, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        http2Connection.start(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r writeSynResetLater$lambda$0(Http2Connection http2Connection, int i6, ErrorCode errorCode) {
        try {
            http2Connection.writeSynReset$okhttp(i6, errorCode);
        } catch (IOException e6) {
            http2Connection.failConnection(e6);
        }
        return r.f11914a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r writeWindowUpdateLater$lambda$0(Http2Connection http2Connection, int i6, long j6) {
        try {
            http2Connection.writer.windowUpdate(i6, j6);
        } catch (IOException e6) {
            http2Connection.failConnection(e6);
        }
        return r.f11914a;
    }

    public final void awaitPong() {
        synchronized (this) {
            while (this.awaitPongsReceived < this.awaitPingsSent) {
                try {
                    s5.h.d(this, "null cannot be cast to non-null type java.lang.Object");
                    wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            r rVar = r.f11914a;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        close$okhttp(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void close$okhttp(@NotNull ErrorCode errorCode, @NotNull ErrorCode errorCode2, @Nullable IOException iOException) {
        int i6;
        Object[] objArr;
        s5.h.f(errorCode, "connectionCode");
        s5.h.f(errorCode2, "streamCode");
        if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        try {
            shutdown(errorCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (!this.streams.isEmpty()) {
                    objArr = this.streams.values().toArray(new Http2Stream[0]);
                    this.streams.clear();
                } else {
                    objArr = null;
                }
                r rVar = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Http2Stream[] http2StreamArr = (Http2Stream[]) objArr;
        if (http2StreamArr != null) {
            for (Http2Stream http2Stream : http2StreamArr) {
                try {
                    http2Stream.close(errorCode2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.writer.close();
        } catch (IOException unused3) {
        }
        try {
            this.socket.cancel();
        } catch (IOException unused4) {
        }
        this.writerQueue.shutdown();
        this.pushQueue.shutdown();
        this.settingsListenerQueue.shutdown();
    }

    public final void flush() {
        this.writer.flush();
    }

    public final boolean getClient$okhttp() {
        return this.client;
    }

    @NotNull
    public final String getConnectionName$okhttp() {
        return this.connectionName;
    }

    @NotNull
    public final FlowControlListener getFlowControlListener$okhttp() {
        return this.flowControlListener;
    }

    public final int getLastGoodStreamId$okhttp() {
        return this.lastGoodStreamId;
    }

    @NotNull
    public final Listener getListener$okhttp() {
        return this.listener;
    }

    public final int getNextStreamId$okhttp() {
        return this.nextStreamId;
    }

    @NotNull
    public final Settings getOkHttpSettings() {
        return this.okHttpSettings;
    }

    @NotNull
    public final Settings getPeerSettings() {
        return this.peerSettings;
    }

    @NotNull
    public final WindowCounter getReadBytes() {
        return this.readBytes;
    }

    @NotNull
    public final ReaderRunnable getReaderRunnable() {
        return this.readerRunnable;
    }

    @NotNull
    public final BufferedSocket getSocket$okhttp() {
        return this.socket;
    }

    @Nullable
    public final Http2Stream getStream(int i6) {
        Http2Stream http2Stream;
        synchronized (this) {
            http2Stream = this.streams.get(Integer.valueOf(i6));
        }
        return http2Stream;
    }

    @NotNull
    public final Map<Integer, Http2Stream> getStreams$okhttp() {
        return this.streams;
    }

    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    @NotNull
    public final Http2Writer getWriter() {
        return this.writer;
    }

    public final boolean isHealthy(long j6) {
        synchronized (this) {
            if (this.isShutdown) {
                return false;
            }
            if (this.degradedPongsReceived < this.degradedPingsSent) {
                if (j6 >= this.degradedPongDeadlineNs) {
                    return false;
                }
            }
            return true;
        }
    }

    @NotNull
    public final Http2Stream newStream(@NotNull List<Header> list, boolean z6) {
        s5.h.f(list, "requestHeaders");
        return newStream(0, list, z6);
    }

    public final int openStreamCount() {
        int size;
        synchronized (this) {
            size = this.streams.size();
        }
        return size;
    }

    public final void pushDataLater$okhttp(final int i6, @NotNull BufferedSource bufferedSource, final int i7, final boolean z6) {
        s5.h.f(bufferedSource, "source");
        final okio.e eVar = new okio.e();
        long j6 = i7;
        bufferedSource.n0(j6);
        bufferedSource.read(eVar, j6);
        TaskQueue.execute$default(this.pushQueue, this.connectionName + '[' + i6 + "] onData", 0L, false, new Function0() { // from class: okhttp3.internal.http2.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                r pushDataLater$lambda$0;
                pushDataLater$lambda$0 = Http2Connection.pushDataLater$lambda$0(Http2Connection.this, i6, eVar, i7, z6);
                return pushDataLater$lambda$0;
            }
        }, 6, null);
    }

    public final void pushHeadersLater$okhttp(final int i6, @NotNull final List<Header> list, final boolean z6) {
        s5.h.f(list, "requestHeaders");
        TaskQueue.execute$default(this.pushQueue, this.connectionName + '[' + i6 + "] onHeaders", 0L, false, new Function0() { // from class: okhttp3.internal.http2.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                r pushHeadersLater$lambda$0;
                pushHeadersLater$lambda$0 = Http2Connection.pushHeadersLater$lambda$0(Http2Connection.this, i6, list, z6);
                return pushHeadersLater$lambda$0;
            }
        }, 6, null);
    }

    public final void pushRequestLater$okhttp(final int i6, @NotNull final List<Header> list) {
        s5.h.f(list, "requestHeaders");
        synchronized (this) {
            if (this.currentPushRequests.contains(Integer.valueOf(i6))) {
                writeSynResetLater$okhttp(i6, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.currentPushRequests.add(Integer.valueOf(i6));
            TaskQueue.execute$default(this.pushQueue, this.connectionName + '[' + i6 + "] onRequest", 0L, false, new Function0() { // from class: okhttp3.internal.http2.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    r pushRequestLater$lambda$1;
                    pushRequestLater$lambda$1 = Http2Connection.pushRequestLater$lambda$1(Http2Connection.this, i6, list);
                    return pushRequestLater$lambda$1;
                }
            }, 6, null);
        }
    }

    public final void pushResetLater$okhttp(final int i6, @NotNull final ErrorCode errorCode) {
        s5.h.f(errorCode, "errorCode");
        TaskQueue.execute$default(this.pushQueue, this.connectionName + '[' + i6 + "] onReset", 0L, false, new Function0() { // from class: okhttp3.internal.http2.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                r pushResetLater$lambda$0;
                pushResetLater$lambda$0 = Http2Connection.pushResetLater$lambda$0(Http2Connection.this, i6, errorCode);
                return pushResetLater$lambda$0;
            }
        }, 6, null);
    }

    @NotNull
    public final Http2Stream pushStream(int i6, @NotNull List<Header> list, boolean z6) {
        s5.h.f(list, "requestHeaders");
        if (!this.client) {
            return newStream(i6, list, z6);
        }
        throw new IllegalStateException("Client cannot push requests.");
    }

    public final boolean pushedStream$okhttp(int i6) {
        if (i6 != 0 && (i6 & 1) == 0) {
            return true;
        }
        return false;
    }

    @Nullable
    public final Http2Stream removeStream$okhttp(int i6) {
        Http2Stream remove;
        synchronized (this) {
            remove = this.streams.remove(Integer.valueOf(i6));
            s5.h.d(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
        return remove;
    }

    public final void sendDegradedPingLater$okhttp() {
        synchronized (this) {
            long j6 = this.degradedPongsReceived;
            long j7 = this.degradedPingsSent;
            if (j6 < j7) {
                return;
            }
            this.degradedPingsSent = j7 + 1;
            this.degradedPongDeadlineNs = System.nanoTime() + DEGRADED_PONG_TIMEOUT_NS;
            r rVar = r.f11914a;
            TaskQueue.execute$default(this.writerQueue, this.connectionName + " ping", 0L, false, new Function0() { // from class: okhttp3.internal.http2.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    r sendDegradedPingLater$lambda$1;
                    sendDegradedPingLater$lambda$1 = Http2Connection.sendDegradedPingLater$lambda$1(Http2Connection.this);
                    return sendDegradedPingLater$lambda$1;
                }
            }, 6, null);
        }
    }

    public final void setLastGoodStreamId$okhttp(int i6) {
        this.lastGoodStreamId = i6;
    }

    public final void setNextStreamId$okhttp(int i6) {
        this.nextStreamId = i6;
    }

    public final void setPeerSettings(@NotNull Settings settings) {
        s5.h.f(settings, "<set-?>");
        this.peerSettings = settings;
    }

    public final void setSettings(@NotNull Settings settings) {
        s5.h.f(settings, "settings");
        synchronized (this.writer) {
            synchronized (this) {
                if (!this.isShutdown) {
                    this.okHttpSettings.merge(settings);
                    r rVar = r.f11914a;
                } else {
                    throw new ConnectionShutdownException();
                }
            }
            this.writer.settings(settings);
        }
    }

    public final void shutdown(@NotNull ErrorCode errorCode) {
        s5.h.f(errorCode, "statusCode");
        synchronized (this.writer) {
            synchronized (this) {
                if (this.isShutdown) {
                    return;
                }
                this.isShutdown = true;
                int i6 = this.lastGoodStreamId;
                r rVar = r.f11914a;
                this.writer.goAway(i6, errorCode, _UtilCommonKt.EMPTY_BYTE_ARRAY);
            }
        }
    }

    @JvmOverloads
    public final void start() {
        start$default(this, false, 1, null);
    }

    public final void updateConnectionFlowControl$okhttp(long j6) {
        synchronized (this) {
            try {
                WindowCounter.update$default(this.readBytes, j6, 0L, 2, null);
                long unacknowledged = this.readBytes.getUnacknowledged();
                if (unacknowledged >= this.okHttpSettings.getInitialWindowSize() / 2) {
                    writeWindowUpdateLater$okhttp(0, unacknowledged);
                    WindowCounter.update$default(this.readBytes, 0L, unacknowledged, 1, null);
                }
                this.flowControlListener.receivingConnectionWindowChanged(this.readBytes);
                r rVar = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        throw new java.io.IOException("stream closed");
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.writer.maxDataLength());
        r6 = r2;
        r8.writeBytesTotal += r6;
        r4 = g5.r.f11914a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void writeData(int i6, boolean z6, @Nullable okio.e eVar, long j6) {
        int min;
        long j7;
        boolean z7;
        if (j6 == 0) {
            this.writer.data(z6, i6, eVar, 0);
            return;
        }
        loop0: while (j6 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j8 = this.writeBytesTotal;
                            long j9 = this.writeBytesMaximum;
                            if (j8 < j9) {
                                break;
                            }
                            if (!this.streams.containsKey(Integer.valueOf(i6))) {
                                break loop0;
                            }
                            s5.h.d(this, "null cannot be cast to non-null type java.lang.Object");
                            wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j6 -= j7;
            Http2Writer http2Writer = this.writer;
            if (z6 && j6 == 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            http2Writer.data(z7, i6, eVar, min);
        }
    }

    public final void writeHeaders$okhttp(int i6, boolean z6, @NotNull List<Header> list) {
        s5.h.f(list, "alternating");
        this.writer.headers(z6, i6, list);
    }

    public final void writePing(boolean z6, int i6, int i7) {
        try {
            this.writer.ping(z6, i6, i7);
        } catch (IOException e6) {
            failConnection(e6);
        }
    }

    public final void writePingAndAwaitPong() {
        writePing();
        awaitPong();
    }

    public final void writeSynReset$okhttp(int i6, @NotNull ErrorCode errorCode) {
        s5.h.f(errorCode, "statusCode");
        this.writer.rstStream(i6, errorCode);
    }

    public final void writeSynResetLater$okhttp(final int i6, @NotNull final ErrorCode errorCode) {
        s5.h.f(errorCode, "errorCode");
        TaskQueue.execute$default(this.writerQueue, this.connectionName + '[' + i6 + "] writeSynReset", 0L, false, new Function0() { // from class: okhttp3.internal.http2.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                r writeSynResetLater$lambda$0;
                writeSynResetLater$lambda$0 = Http2Connection.writeSynResetLater$lambda$0(Http2Connection.this, i6, errorCode);
                return writeSynResetLater$lambda$0;
            }
        }, 6, null);
    }

    public final void writeWindowUpdateLater$okhttp(final int i6, final long j6) {
        TaskQueue.execute$default(this.writerQueue, this.connectionName + '[' + i6 + "] windowUpdate", 0L, false, new Function0() { // from class: okhttp3.internal.http2.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                r writeWindowUpdateLater$lambda$0;
                writeWindowUpdateLater$lambda$0 = Http2Connection.writeWindowUpdateLater$lambda$0(Http2Connection.this, i6, j6);
                return writeWindowUpdateLater$lambda$0;
            }
        }, 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004d A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:15:0x0027, B:17:0x002c, B:19:0x0034, B:23:0x0047, B:25:0x004d, B:26:0x0056, B:43:0x0082, B:44:0x0087), top: B:11:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005b A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:27:0x0058, B:29:0x005b, B:35:0x0064, B:37:0x0068, B:38:0x0076, B:39:0x007d, B:47:0x0088, B:48:0x0089), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064 A[Catch: all -> 0x0061, TryCatch #0 {all -> 0x0061, blocks: (B:27:0x0058, B:29:0x005b, B:35:0x0064, B:37:0x0068, B:38:0x0076, B:39:0x007d, B:47:0x0088, B:48:0x0089), top: B:3:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Http2Stream newStream(int i6, List<Header> list, boolean z6) {
        Throwable th;
        boolean z7;
        boolean z8 = !z6;
        synchronized (this.writer) {
            try {
                try {
                    synchronized (this) {
                        try {
                            if (this.nextStreamId > 1073741823) {
                                try {
                                    shutdown(ErrorCode.REFUSED_STREAM);
                                } catch (Throwable th2) {
                                    th = th2;
                                    throw th;
                                }
                            }
                            try {
                                if (!this.isShutdown) {
                                    int i7 = this.nextStreamId;
                                    this.nextStreamId = i7 + 2;
                                    Http2Stream http2Stream = new Http2Stream(i7, this, z8, false, null);
                                    if (z6 && this.writeBytesTotal < this.writeBytesMaximum && http2Stream.getWriteBytesTotal() < http2Stream.getWriteBytesMaximum()) {
                                        z7 = false;
                                        if (http2Stream.isOpen()) {
                                            this.streams.put(Integer.valueOf(i7), http2Stream);
                                        }
                                        r rVar = r.f11914a;
                                        if (i6 != 0) {
                                            this.writer.headers(z8, i7, list);
                                        } else if (!this.client) {
                                            this.writer.pushPromise(i6, i7, list);
                                        } else {
                                            throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                                        }
                                        if (z7) {
                                            this.writer.flush();
                                        }
                                        return http2Stream;
                                    }
                                    z7 = true;
                                    if (http2Stream.isOpen()) {
                                    }
                                    r rVar2 = r.f11914a;
                                    if (i6 != 0) {
                                    }
                                    if (z7) {
                                    }
                                    return http2Stream;
                                }
                                throw new ConnectionShutdownException();
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                throw th;
            }
        }
    }

    @JvmOverloads
    public final void start(boolean z6) {
        if (z6) {
            this.writer.connectionPreface();
            this.writer.settings(this.okHttpSettings);
            if (this.okHttpSettings.getInitialWindowSize() != 65535) {
                this.writer.windowUpdate(0, r9 - Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            }
        }
        TaskQueue.execute$default(this.taskRunner.newQueue(), this.connectionName, 0L, false, this.readerRunnable, 6, null);
    }

    public final void writePing() {
        synchronized (this) {
            this.awaitPingsSent++;
        }
        writePing(false, 3, 1330343787);
    }
}
