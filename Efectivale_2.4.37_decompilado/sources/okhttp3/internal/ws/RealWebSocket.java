package okhttp3.internal.ws;

import a6.a0;
import a6.e0;
import a6.x;
import a6.y;
import g5.r;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.l;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.EventListener;
import okhttp3.WebSocket;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.BufferedSocket;
import okhttp3.internal.connection.BufferedSocketKt;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.ws.WebSocketReader;
import okio.Sink;
import okio.Socket;
import okio.Source;
import okio.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;
import s5.p;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback, Lockable {
    public static final long CANCEL_AFTER_CLOSE_MILLIS = 60000;
    public static final long DEFAULT_MINIMUM_DEFLATE_SIZE = 1024;
    private static final long MAX_QUEUE_SIZE = 16777216;
    private boolean awaitingPong;

    @Nullable
    private Call call;
    private boolean enqueuedClose;

    @Nullable
    private WebSocketExtensions extensions;
    private boolean failed;

    @NotNull
    private final String key;

    @NotNull
    private final e0 listener;

    @NotNull
    private final ArrayDeque<Object> messageAndCloseQueue;
    private long minimumDeflateSize;

    @Nullable
    private String name;

    @NotNull
    private final y originalRequest;
    private final long pingIntervalMillis;

    @NotNull
    private final ArrayDeque<f> pongQueue;
    private long queueSize;

    @NotNull
    private final Random random;

    @Nullable
    private WebSocketReader reader;
    private int receivedCloseCode;

    @Nullable
    private String receivedCloseReason;
    private int receivedPingCount;
    private int receivedPongCount;
    private int sentPingCount;

    @Nullable
    private Socket socket;

    @NotNull
    private TaskQueue taskQueue;
    private final long webSocketCloseTimeout;

    @Nullable
    private WebSocketWriter writer;

    @Nullable
    private Task writerTask;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final List<x> ONLY_HTTP1 = m.d(x.f388g);

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Close {
        private final long cancelAfterCloseMillis;
        private final int code;

        @Nullable
        private final f reason;

        public Close(int i6, @Nullable f fVar, long j6) {
            this.code = i6;
            this.reason = fVar;
            this.cancelAfterCloseMillis = j6;
        }

        public final long getCancelAfterCloseMillis() {
            return this.cancelAfterCloseMillis;
        }

        public final int getCode() {
            return this.code;
        }

        @Nullable
        public final f getReason() {
            return this.reason;
        }
    }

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
    /* loaded from: classes.dex */
    public static final class Message {

        @NotNull
        private final f data;
        private final int formatOpcode;

        public Message(int i6, @NotNull f fVar) {
            h.f(fVar, "data");
            this.formatOpcode = i6;
            this.data = fVar;
        }

        @NotNull
        public final f getData() {
            return this.data;
        }

        public final int getFormatOpcode() {
            return this.formatOpcode;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    private final class WriterTask extends Task {
        public WriterTask() {
            super(RealWebSocket.this.name + " writer", false, 2, null);
        }

        @Override // okhttp3.internal.concurrent.Task
        public long runOnce() {
            try {
                if (RealWebSocket.this.writeOneFrame$okhttp()) {
                    return 0L;
                }
                return -1L;
            } catch (IOException e6) {
                RealWebSocket.failWebSocket$default(RealWebSocket.this, e6, null, true, 2, null);
                return -1L;
            }
        }
    }

    public RealWebSocket(@NotNull TaskRunner taskRunner, @NotNull y yVar, @NotNull e0 e0Var, @NotNull Random random, long j6, @Nullable WebSocketExtensions webSocketExtensions, long j7, long j8) {
        h.f(taskRunner, "taskRunner");
        h.f(yVar, "originalRequest");
        h.f(e0Var, "listener");
        h.f(random, "random");
        this.originalRequest = yVar;
        this.random = random;
        this.pingIntervalMillis = j6;
        this.extensions = webSocketExtensions;
        this.minimumDeflateSize = j7;
        this.webSocketCloseTimeout = j8;
        this.taskQueue = taskRunner.newQueue();
        this.pongQueue = new ArrayDeque<>();
        this.messageAndCloseQueue = new ArrayDeque<>();
        this.receivedCloseCode = -1;
        if (h.a("GET", yVar.i())) {
            f.a aVar = f.f14177g;
            byte[] bArr = new byte[16];
            random.nextBytes(bArr);
            r rVar = r.f11914a;
            this.key = f.a.g(aVar, bArr, 0, 0, 3, null).a();
            return;
        }
        throw new IllegalArgumentException(("Request must be GET: " + yVar.i()).toString());
    }

    public static /* synthetic */ void failWebSocket$default(RealWebSocket realWebSocket, Exception exc, a0 a0Var, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            a0Var = null;
        }
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        realWebSocket.failWebSocket(exc, a0Var, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r failWebSocket$lambda$0$0(p pVar) {
        _UtilCommonKt.closeQuietly((Closeable) pVar.f14610b);
        return r.f11914a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r finishReader$lambda$0$0(WebSocketWriter webSocketWriter) {
        _UtilCommonKt.closeQuietly(webSocketWriter);
        return r.f11914a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long initReaderAndWriter$lambda$0$0(RealWebSocket realWebSocket, long j6) {
        realWebSocket.writePingFrame$okhttp();
        return j6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValid(WebSocketExtensions webSocketExtensions) {
        if (webSocketExtensions.unknownValues || webSocketExtensions.clientMaxWindowBits != null) {
            return false;
        }
        Integer num = webSocketExtensions.serverMaxWindowBits;
        if (num != null) {
            int intValue = num.intValue();
            if (8 > intValue || intValue >= 16) {
                return false;
            }
            return true;
        }
        return true;
    }

    private final void runWriter() {
        if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
        }
        Task task = this.writerTask;
        if (task != null) {
            TaskQueue.schedule$default(this.taskQueue, task, 0L, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r writeOneFrame$lambda$0$0(RealWebSocket realWebSocket) {
        realWebSocket.cancel();
        return r.f11914a;
    }

    public void cancel() {
        Call call = this.call;
        h.c(call);
        call.cancel();
    }

    @NotNull
    public final Socket checkUpgradeSuccess$okhttp(@NotNull a0 a0Var) {
        h.f(a0Var, "response");
        if (a0Var.B() == 101) {
            String W = a0.W(a0Var, "Connection", null, 2, null);
            if (l.r("Upgrade", W, true)) {
                String W2 = a0.W(a0Var, "Upgrade", null, 2, null);
                if (l.r("websocket", W2, true)) {
                    String W3 = a0.W(a0Var, "Sec-WebSocket-Accept", null, 2, null);
                    String a7 = f.f14177g.d(this.key + WebSocketProtocol.ACCEPT_MAGIC).x().a();
                    if (h.a(a7, W3)) {
                        Socket z02 = a0Var.z0();
                        if (z02 != null) {
                            return z02;
                        }
                        throw new ProtocolException("Web Socket socket missing: bad interceptor?");
                    }
                    throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + a7 + "' but was '" + W3 + '\'');
                }
                throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + W2 + '\'');
            }
            throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + W + '\'');
        }
        throw new ProtocolException("Expected HTTP 101 response but was '" + a0Var.B() + ' ' + a0Var.f0() + '\'');
    }

    public boolean close(int i6, @Nullable String str) {
        return close(i6, str, this.webSocketCloseTimeout);
    }

    public final void connect(@NotNull okhttp3.a aVar) {
        h.f(aVar, "client");
        if (this.originalRequest.e("Sec-WebSocket-Extensions") != null) {
            failWebSocket$default(this, new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null, false, 6, null);
            return;
        }
        okhttp3.a b7 = aVar.A().e(EventListener.f14053b).M(ONLY_HTTP1).b();
        final y a7 = this.originalRequest.j().k("Upgrade", "websocket").k("Connection", "Upgrade").k("Sec-WebSocket-Key", this.key).k("Sec-WebSocket-Version", "13").k("Sec-WebSocket-Extensions", "permessage-deflate").a();
        RealCall realCall = new RealCall(b7, a7, true);
        this.call = realCall;
        h.c(realCall);
        realCall.enqueue(new Callback() { // from class: okhttp3.internal.ws.RealWebSocket$connect$1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                h.f(call, "call");
                h.f(iOException, "e");
                RealWebSocket.failWebSocket$default(RealWebSocket.this, iOException, null, false, 6, null);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, a0 a0Var) {
                Source source;
                Sink sink;
                boolean isValid;
                ArrayDeque arrayDeque;
                h.f(call, "call");
                h.f(a0Var, "response");
                try {
                    Socket checkUpgradeSuccess$okhttp = RealWebSocket.this.checkUpgradeSuccess$okhttp(a0Var);
                    WebSocketExtensions parse = WebSocketExtensions.Companion.parse(a0Var.b0());
                    RealWebSocket.this.extensions = parse;
                    isValid = RealWebSocket.this.isValid(parse);
                    if (!isValid) {
                        RealWebSocket realWebSocket = RealWebSocket.this;
                        synchronized (realWebSocket) {
                            arrayDeque = realWebSocket.messageAndCloseQueue;
                            arrayDeque.clear();
                            realWebSocket.close(1010, "unexpected Sec-WebSocket-Extensions in response header");
                        }
                    }
                    RealWebSocket.this.initReaderAndWriter(_UtilJvmKt.okHttpName + " WebSocket " + a7.m().o(), BufferedSocketKt.asBufferedSocket(checkUpgradeSuccess$okhttp), true);
                    RealWebSocket.this.loopReader(a0Var);
                } catch (IOException e6) {
                    RealWebSocket.failWebSocket$default(RealWebSocket.this, e6, a0Var, false, 4, null);
                    _UtilCommonKt.closeQuietly(a0Var);
                    Socket z02 = a0Var.z0();
                    if (z02 != null && (sink = z02.getSink()) != null) {
                        _UtilCommonKt.closeQuietly(sink);
                    }
                    Socket z03 = a0Var.z0();
                    if (z03 != null && (source = z03.getSource()) != null) {
                        _UtilCommonKt.closeQuietly(source);
                    }
                }
            }
        });
    }

    public final void failWebSocket(@NotNull Exception exc, @Nullable a0 a0Var, boolean z6) {
        WebSocketWriter webSocketWriter;
        h.f(exc, "e");
        final p pVar = new p();
        synchronized (this) {
            try {
                if (this.failed) {
                    return;
                }
                this.failed = true;
                Socket socket = this.socket;
                WebSocketWriter webSocketWriter2 = this.writer;
                pVar.f14610b = webSocketWriter2;
                this.writer = null;
                if (!z6 && webSocketWriter2 != null) {
                    TaskQueue.execute$default(this.taskQueue, this.name + " writer close", 0L, false, new Function0() { // from class: okhttp3.internal.ws.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            r failWebSocket$lambda$0$0;
                            failWebSocket$lambda$0$0 = RealWebSocket.failWebSocket$lambda$0$0(p.this);
                            return failWebSocket$lambda$0$0;
                        }
                    }, 2, null);
                }
                this.taskQueue.shutdown();
                r rVar = r.f11914a;
                try {
                    throw null;
                } catch (Throwable th) {
                    if (socket != null) {
                        socket.cancel();
                    }
                    if (z6 && (webSocketWriter = (WebSocketWriter) pVar.f14610b) != null) {
                        _UtilCommonKt.closeQuietly(webSocketWriter);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void finishReader() {
        String str;
        WebSocketReader webSocketReader;
        boolean z6;
        synchronized (this) {
            try {
                str = this.receivedCloseReason;
                webSocketReader = this.reader;
                this.reader = null;
                if (this.enqueuedClose && this.messageAndCloseQueue.isEmpty()) {
                    final WebSocketWriter webSocketWriter = this.writer;
                    if (webSocketWriter != null) {
                        this.writer = null;
                        TaskQueue.execute$default(this.taskQueue, this.name + " writer close", 0L, false, new Function0() { // from class: okhttp3.internal.ws.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                r finishReader$lambda$0$0;
                                finishReader$lambda$0$0 = RealWebSocket.finishReader$lambda$0$0(WebSocketWriter.this);
                                return finishReader$lambda$0$0;
                            }
                        }, 2, null);
                    }
                    this.taskQueue.shutdown();
                }
                if (!this.failed && this.writer == null && this.receivedCloseCode != -1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                r rVar = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z6) {
            if (webSocketReader != null) {
                _UtilCommonKt.closeQuietly(webSocketReader);
                return;
            }
            return;
        }
        h.c(str);
        throw null;
    }

    @Nullable
    public final Call getCall$okhttp() {
        return this.call;
    }

    @NotNull
    public final e0 getListener$okhttp() {
        return null;
    }

    public final void initReaderAndWriter(@NotNull String str, @NotNull BufferedSocket bufferedSocket, boolean z6) {
        h.f(str, "name");
        h.f(bufferedSocket, "socket");
        WebSocketExtensions webSocketExtensions = this.extensions;
        h.c(webSocketExtensions);
        synchronized (this) {
            try {
                this.name = str;
                this.socket = bufferedSocket;
                this.writer = new WebSocketWriter(z6, bufferedSocket.getSink(), this.random, webSocketExtensions.perMessageDeflate, webSocketExtensions.noContextTakeover(z6), this.minimumDeflateSize);
                this.writerTask = new WriterTask();
                long j6 = this.pingIntervalMillis;
                if (j6 != 0) {
                    final long nanos = TimeUnit.MILLISECONDS.toNanos(j6);
                    this.taskQueue.schedule(str + " ping", nanos, new Function0() { // from class: okhttp3.internal.ws.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            long initReaderAndWriter$lambda$0$0;
                            initReaderAndWriter$lambda$0$0 = RealWebSocket.initReaderAndWriter$lambda$0$0(RealWebSocket.this, nanos);
                            return Long.valueOf(initReaderAndWriter$lambda$0$0);
                        }
                    });
                }
                if (!this.messageAndCloseQueue.isEmpty()) {
                    runWriter();
                }
                r rVar = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.reader = new WebSocketReader(z6, bufferedSocket.getSource(), this, webSocketExtensions.perMessageDeflate, webSocketExtensions.noContextTakeover(!z6));
    }

    public final void loopReader(@NotNull a0 a0Var) {
        h.f(a0Var, "response");
        try {
            try {
                throw null;
            } catch (Exception e6) {
                failWebSocket$default(this, e6, null, false, 6, null);
                finishReader();
            }
        } catch (Throwable th) {
            finishReader();
            throw th;
        }
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public void onReadClose(int i6, @NotNull String str) {
        h.f(str, "reason");
        if (i6 != -1) {
            synchronized (this) {
                if (this.receivedCloseCode == -1) {
                    this.receivedCloseCode = i6;
                    this.receivedCloseReason = str;
                    r rVar = r.f11914a;
                } else {
                    throw new IllegalStateException("already closed");
                }
            }
            throw null;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public void onReadMessage(@NotNull String str) {
        h.f(str, "text");
        throw null;
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public synchronized void onReadPing(@NotNull f fVar) {
        try {
            h.f(fVar, "payload");
            if (!this.failed && (!this.enqueuedClose || !this.messageAndCloseQueue.isEmpty())) {
                this.pongQueue.add(fVar);
                runWriter();
                this.receivedPingCount++;
            }
        } finally {
        }
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public synchronized void onReadPong(@NotNull f fVar) {
        h.f(fVar, "payload");
        this.receivedPongCount++;
        this.awaitingPong = false;
    }

    public final synchronized boolean pong(@NotNull f fVar) {
        try {
            h.f(fVar, "payload");
            if (!this.failed && (!this.enqueuedClose || !this.messageAndCloseQueue.isEmpty())) {
                this.pongQueue.add(fVar);
                runWriter();
                return true;
            }
            return false;
        } finally {
        }
    }

    public final boolean processNextFrame() {
        try {
            WebSocketReader webSocketReader = this.reader;
            h.c(webSocketReader);
            webSocketReader.processNextFrame();
            if (this.receivedCloseCode != -1) {
                return false;
            }
            return true;
        } catch (Exception e6) {
            failWebSocket$default(this, e6, null, false, 6, null);
            return false;
        }
    }

    public synchronized long queueSize() {
        return this.queueSize;
    }

    public final synchronized int receivedPingCount() {
        return this.receivedPingCount;
    }

    public final synchronized int receivedPongCount() {
        return this.receivedPongCount;
    }

    @NotNull
    public y request() {
        return this.originalRequest;
    }

    public boolean send(@NotNull String str) {
        h.f(str, "text");
        return send(f.f14177g.d(str), 1);
    }

    public final synchronized int sentPingCount() {
        return this.sentPingCount;
    }

    public final void setCall$okhttp(@Nullable Call call) {
        this.call = call;
    }

    public final void tearDown() {
        this.taskQueue.shutdown();
        this.taskQueue.idleLatch().await(10L, TimeUnit.SECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e A[Catch: all -> 0x0087, TRY_ENTER, TryCatch #2 {all -> 0x0087, blocks: (B:26:0x007e, B:30:0x0089, B:32:0x008d, B:33:0x00a1, B:36:0x00b2, B:40:0x00b5, B:41:0x00b6, B:42:0x00b7, B:44:0x00bb, B:46:0x00d6, B:47:0x00d9, B:48:0x00da, B:49:0x00df, B:35:0x00a2), top: B:24:0x007c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d2 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089 A[Catch: all -> 0x0087, TryCatch #2 {all -> 0x0087, blocks: (B:26:0x007e, B:30:0x0089, B:32:0x008d, B:33:0x00a1, B:36:0x00b2, B:40:0x00b5, B:41:0x00b6, B:42:0x00b7, B:44:0x00bb, B:46:0x00d6, B:47:0x00d9, B:48:0x00da, B:49:0x00df, B:35:0x00a2), top: B:24:0x007c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean writeOneFrame$okhttp() {
        Object obj;
        WebSocketWriter webSocketWriter;
        Object obj2;
        synchronized (this) {
            try {
                boolean z6 = false;
                if (this.failed) {
                    return false;
                }
                WebSocketWriter webSocketWriter2 = this.writer;
                f poll = this.pongQueue.poll();
                try {
                    if (poll == null) {
                        obj = this.messageAndCloseQueue.poll();
                        if (obj instanceof Close) {
                            int i6 = this.receivedCloseCode;
                            obj2 = this.receivedCloseReason;
                            if (i6 != -1) {
                                webSocketWriter = this.writer;
                                this.writer = null;
                                if (webSocketWriter != null && this.reader == null) {
                                    z6 = true;
                                }
                                this.taskQueue.shutdown();
                            } else {
                                long cancelAfterCloseMillis = ((Close) obj).getCancelAfterCloseMillis();
                                TaskQueue.execute$default(this.taskQueue, this.name + " cancel", TimeUnit.MILLISECONDS.toNanos(cancelAfterCloseMillis), false, new Function0() { // from class: okhttp3.internal.ws.a
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        r writeOneFrame$lambda$0$0;
                                        writeOneFrame$lambda$0$0 = RealWebSocket.writeOneFrame$lambda$0$0(RealWebSocket.this);
                                        return writeOneFrame$lambda$0$0;
                                    }
                                }, 4, null);
                                webSocketWriter = null;
                            }
                            r rVar = r.f11914a;
                            if (poll == null) {
                                h.c(webSocketWriter2);
                                webSocketWriter2.writePong(poll);
                            } else if (obj instanceof Message) {
                                h.c(webSocketWriter2);
                                webSocketWriter2.writeMessageFrame(((Message) obj).getFormatOpcode(), ((Message) obj).getData());
                                synchronized (this) {
                                    this.queueSize -= ((Message) obj).getData().z();
                                }
                            } else if (obj instanceof Close) {
                                h.c(webSocketWriter2);
                                webSocketWriter2.writeClose(((Close) obj).getCode(), ((Close) obj).getReason());
                                if (z6) {
                                    h.c(obj2);
                                    throw null;
                                }
                            } else {
                                throw new AssertionError();
                            }
                            return true;
                        }
                        if (obj == null) {
                            return false;
                        }
                        webSocketWriter = null;
                    } else {
                        obj = null;
                        webSocketWriter = null;
                    }
                    if (poll == null) {
                    }
                    return true;
                } finally {
                    if (webSocketWriter != null) {
                        _UtilCommonKt.closeQuietly(webSocketWriter);
                    }
                }
                obj2 = webSocketWriter;
                r rVar2 = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void writePingFrame$okhttp() {
        int i6;
        synchronized (this) {
            try {
                if (this.failed) {
                    return;
                }
                WebSocketWriter webSocketWriter = this.writer;
                if (webSocketWriter == null) {
                    return;
                }
                if (this.awaitingPong) {
                    i6 = this.sentPingCount;
                } else {
                    i6 = -1;
                }
                this.sentPingCount++;
                this.awaitingPong = true;
                r rVar = r.f11914a;
                if (i6 != -1) {
                    failWebSocket$default(this, new SocketTimeoutException("sent ping but didn't receive pong within " + this.pingIntervalMillis + "ms (after " + (i6 - 1) + " successful ping/pongs)"), null, true, 2, null);
                    return;
                }
                try {
                    webSocketWriter.writePing(f.f14178h);
                } catch (IOException e6) {
                    failWebSocket$default(this, e6, null, true, 2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized boolean close(int i6, @Nullable String str, long j6) {
        f fVar;
        try {
            WebSocketProtocol.INSTANCE.validateCloseCode(i6);
            if (str != null) {
                fVar = f.f14177g.d(str);
                if (fVar.z() > 123) {
                    throw new IllegalArgumentException(("reason.size() > 123: " + str).toString());
                }
            } else {
                fVar = null;
            }
            if (!this.failed && !this.enqueuedClose) {
                this.enqueuedClose = true;
                this.messageAndCloseQueue.add(new Close(i6, fVar, j6));
                runWriter();
                return true;
            }
            return false;
        } finally {
        }
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public void onReadMessage(@NotNull f fVar) {
        h.f(fVar, "bytes");
        throw null;
    }

    public boolean send(@NotNull f fVar) {
        h.f(fVar, "bytes");
        return send(fVar, 2);
    }

    private final synchronized boolean send(f fVar, int i6) {
        if (!this.failed && !this.enqueuedClose) {
            if (this.queueSize + fVar.z() > MAX_QUEUE_SIZE) {
                close(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, null);
                return false;
            }
            this.queueSize += fVar.z();
            this.messageAndCloseQueue.add(new Message(i6, fVar));
            runWriter();
            return true;
        }
        return false;
    }
}
