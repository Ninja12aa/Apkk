package okhttp3.internal.connection;

import a6.a0;
import a6.y;
import g5.r;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.EventListener;
import okhttp3.internal.Tags;
import okhttp3.internal.TagsKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.cache.CacheInterceptor;
import okhttp3.internal.concurrent.Lockable;
import okhttp3.internal.connection.RoutePlanner;
import okhttp3.internal.http.BridgeInterceptor;
import okhttp3.internal.http.CallServerInterceptor;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RetryAndFollowUpInterceptor;
import okhttp3.internal.platform.Platform;
import okio.w0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class RealCall implements Call, Cloneable, Lockable {

    @Nullable
    private Object callStackTrace;
    private volatile boolean canceled;

    @NotNull
    private final okhttp3.a client;

    @Nullable
    private RealConnection connection;

    @NotNull
    private final RealConnectionPool connectionPool;

    @NotNull
    private final EventListener eventListener;

    @Nullable
    private volatile Exchange exchange;

    @Nullable
    private ExchangeFinder exchangeFinder;

    @NotNull
    private final AtomicBoolean executed;
    private boolean expectMoreExchanges;
    private final boolean forWebSocket;

    @Nullable
    private Exchange interceptorScopedExchange;

    @NotNull
    private final y originalRequest;

    @NotNull
    private final CopyOnWriteArrayList<RoutePlanner.Plan> plansToCancel;
    private boolean requestBodyOpen;
    private boolean responseBodyOpen;
    private boolean socketSinkOpen;
    private boolean socketSourceOpen;

    @NotNull
    private final AtomicReference<Tags> tags;

    @NotNull
    private final RealCall$timeout$1 timeout;
    private boolean timeoutEarlyExit;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    @SourceDebugExtension
    /* loaded from: classes.dex */
    public final class AsyncCall implements Runnable {

        @NotNull
        private volatile AtomicInteger callsPerHost;

        @NotNull
        private final Callback responseCallback;
        final /* synthetic */ RealCall this$0;

        public AsyncCall(@NotNull RealCall realCall, Callback callback) {
            h.f(callback, "responseCallback");
            this.this$0 = realCall;
            this.responseCallback = callback;
            this.callsPerHost = new AtomicInteger(0);
        }

        public static /* synthetic */ void failRejected$okhttp$default(AsyncCall asyncCall, RejectedExecutionException rejectedExecutionException, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                rejectedExecutionException = null;
            }
            asyncCall.failRejected$okhttp(rejectedExecutionException);
        }

        public final void executeOn(@NotNull ExecutorService executorService) {
            h.f(executorService, "executorService");
            _UtilJvmKt.assertLockNotHeld(this.this$0.getClient().o());
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e6) {
                    failRejected$okhttp(e6);
                    this.this$0.getClient().o().e(this);
                }
            } catch (Throwable th) {
                this.this$0.getClient().o().e(this);
                throw th;
            }
        }

        public final void failRejected$okhttp(@Nullable RejectedExecutionException rejectedExecutionException) {
            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
            interruptedIOException.initCause(rejectedExecutionException);
            this.this$0.noMoreExchanges$okhttp(interruptedIOException);
            this.responseCallback.onFailure(this.this$0, interruptedIOException);
        }

        @NotNull
        public final RealCall getCall() {
            return this.this$0;
        }

        @NotNull
        public final AtomicInteger getCallsPerHost() {
            return this.callsPerHost;
        }

        @NotNull
        public final String getHost() {
            return this.this$0.getOriginalRequest().m().h();
        }

        @NotNull
        public final y getRequest() {
            return this.this$0.getOriginalRequest();
        }

        public final void reuseCallsPerHostFrom(@NotNull AsyncCall asyncCall) {
            h.f(asyncCall, "other");
            this.callsPerHost = asyncCall.callsPerHost;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z6;
            Throwable th;
            IOException e6;
            okhttp3.a client;
            String str = "OkHttp " + this.this$0.redactedUrl$okhttp();
            RealCall realCall = this.this$0;
            Thread currentThread = Thread.currentThread();
            String name = currentThread.getName();
            currentThread.setName(str);
            try {
                realCall.timeout.enter();
                try {
                    try {
                        z6 = true;
                        try {
                            this.responseCallback.onResponse(realCall, realCall.getResponseWithInterceptorChain$okhttp());
                            client = realCall.getClient();
                        } catch (IOException e7) {
                            e6 = e7;
                            if (z6) {
                                Platform.Companion.get().log("Callback failure for " + realCall.toLoggableString(), 4, e6);
                            } else {
                                this.responseCallback.onFailure(realCall, e6);
                            }
                            client = realCall.getClient();
                            client.o().e(this);
                        } catch (Throwable th2) {
                            th = th2;
                            realCall.cancel();
                            if (!z6) {
                                IOException iOException = new IOException("canceled due to " + th);
                                iOException.initCause(th);
                                this.responseCallback.onFailure(realCall, iOException);
                            }
                            if (th instanceof InterruptedException) {
                                Thread.currentThread().interrupt();
                                client = realCall.getClient();
                                client.o().e(this);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        realCall.getClient().o().e(this);
                        throw th3;
                    }
                } catch (IOException e8) {
                    z6 = false;
                    e6 = e8;
                } catch (Throwable th4) {
                    z6 = false;
                    th = th4;
                }
                client.o().e(this);
            } finally {
                currentThread.setName(name);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class CallReference extends WeakReference<RealCall> {

        @Nullable
        private final Object callStackTrace;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CallReference(@NotNull RealCall realCall, @Nullable Object obj) {
            super(realCall);
            h.f(realCall, "referent");
            this.callStackTrace = obj;
        }

        @Nullable
        public final Object getCallStackTrace() {
            return this.callStackTrace;
        }
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [okio.w0, okhttp3.internal.connection.RealCall$timeout$1] */
    public RealCall(@NotNull okhttp3.a aVar, @NotNull y yVar, boolean z6) {
        h.f(aVar, "client");
        h.f(yVar, "originalRequest");
        this.client = aVar;
        this.originalRequest = yVar;
        this.forWebSocket = z6;
        this.connectionPool = aVar.l().a();
        this.eventListener = aVar.q().a(this);
        ?? r52 = new okio.c() { // from class: okhttp3.internal.connection.RealCall$timeout$1
            @Override // okio.c
            protected void timedOut() {
                RealCall.this.cancel();
            }
        };
        r52.timeout(aVar.h(), TimeUnit.MILLISECONDS);
        this.timeout = r52;
        this.executed = new AtomicBoolean();
        this.expectMoreExchanges = true;
        this.plansToCancel = new CopyOnWriteArrayList<>();
        this.tags = new AtomicReference<>(yVar.d());
    }

    private final IOException callDone(IOException iOException) {
        Socket releaseConnectionNoEvents$okhttp;
        boolean z6 = _UtilJvmKt.assertionsEnabled;
        if (z6 && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
        }
        RealConnection realConnection = this.connection;
        if (realConnection != null) {
            if (z6 && Thread.holdsLock(realConnection)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + realConnection);
            }
            synchronized (realConnection) {
                releaseConnectionNoEvents$okhttp = releaseConnectionNoEvents$okhttp();
            }
            if (this.connection == null) {
                if (releaseConnectionNoEvents$okhttp != null) {
                    _UtilJvmKt.closeQuietly(releaseConnectionNoEvents$okhttp);
                }
                this.eventListener.l(this, realConnection);
                realConnection.getConnectionListener$okhttp().connectionReleased(realConnection, this);
                if (releaseConnectionNoEvents$okhttp != null) {
                    realConnection.getConnectionListener$okhttp().connectionClosed(realConnection);
                }
            } else if (releaseConnectionNoEvents$okhttp != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        IOException timeoutExit = timeoutExit(iOException);
        if (iOException != null) {
            EventListener eventListener = this.eventListener;
            h.c(timeoutExit);
            eventListener.e(this, timeoutExit);
            return timeoutExit;
        }
        this.eventListener.d(this);
        return timeoutExit;
    }

    private final void callStart() {
        this.callStackTrace = Platform.Companion.get().getStackTraceForCloseable("response.body().close()");
        this.eventListener.f(this);
    }

    public static /* synthetic */ IOException messageDone$okhttp$default(RealCall realCall, Exchange exchange, boolean z6, boolean z7, boolean z8, boolean z9, IOException iOException, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        if ((i6 & 4) != 0) {
            z7 = false;
        }
        if ((i6 & 8) != 0) {
            z8 = false;
        }
        if ((i6 & 16) != 0) {
            z9 = false;
        }
        return realCall.messageDone$okhttp(exchange, z6, z7, z8, z9, iOException);
    }

    private final IOException timeoutExit(IOException iOException) {
        if (this.timeoutEarlyExit || !exit()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final String toLoggableString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        if (isCanceled()) {
            str = "canceled ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.forWebSocket) {
            str2 = "web socket";
        } else {
            str2 = "call";
        }
        sb.append(str2);
        sb.append(" to ");
        sb.append(redactedUrl$okhttp());
        return sb.toString();
    }

    public final void acquireConnectionNoEvents(@NotNull RealConnection realConnection) {
        h.f(realConnection, "connection");
        if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + realConnection);
        }
        if (this.connection == null) {
            this.connection = realConnection;
            realConnection.getCalls().add(new CallReference(this, this.callStackTrace));
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // okhttp3.Call
    public void cancel() {
        if (this.canceled) {
            return;
        }
        this.canceled = true;
        Exchange exchange = this.exchange;
        if (exchange != null) {
            exchange.cancel();
        }
        Iterator<RoutePlanner.Plan> it = this.plansToCancel.iterator();
        h.e(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().mo11cancel();
        }
        this.eventListener.g(this);
    }

    @Override // okhttp3.Call
    public void enqueue(@NotNull Callback callback) {
        h.f(callback, "responseCallback");
        if (this.executed.compareAndSet(false, true)) {
            callStart();
            this.client.o().a(new AsyncCall(this, callback));
            return;
        }
        throw new IllegalStateException("Already Executed");
    }

    public final void enterNetworkInterceptorExchange(@NotNull y yVar, boolean z6, @NotNull RealInterceptorChain realInterceptorChain) {
        ExchangeFinder sequentialExchangeFinder;
        h.f(yVar, "request");
        h.f(realInterceptorChain, "chain");
        if (this.interceptorScopedExchange == null) {
            synchronized (this) {
                if (!this.responseBodyOpen) {
                    if (!this.requestBodyOpen && !this.socketSourceOpen && !this.socketSinkOpen) {
                        r rVar = r.f11914a;
                    } else {
                        throw new IllegalStateException("Check failed.");
                    }
                } else {
                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                }
            }
            if (z6) {
                RealRoutePlanner realRoutePlanner = new RealRoutePlanner(this.client.v(), this.connectionPool, this.client.G(), this.client.M(), realInterceptorChain.getConnectTimeoutMillis$okhttp(), realInterceptorChain.getReadTimeoutMillis$okhttp(), this.client.B(), this.client.H(), this.client.r(), this.client.e(yVar.m()), this.client.u(), this, yVar);
                if (this.client.r()) {
                    sequentialExchangeFinder = new FastFallbackExchangeFinder(realRoutePlanner, this.client.v());
                } else {
                    sequentialExchangeFinder = new SequentialExchangeFinder(realRoutePlanner);
                }
                this.exchangeFinder = sequentialExchangeFinder;
                return;
            }
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // okhttp3.Call
    @NotNull
    public a0 execute() {
        if (this.executed.compareAndSet(false, true)) {
            enter();
            callStart();
            try {
                this.client.o().b(this);
                return getResponseWithInterceptorChain$okhttp();
            } finally {
                this.client.o().f(this);
            }
        }
        throw new IllegalStateException("Already Executed");
    }

    public final void exitNetworkInterceptorExchange$okhttp(boolean z6) {
        Exchange exchange;
        synchronized (this) {
            if (this.expectMoreExchanges) {
                r rVar = r.f11914a;
            } else {
                throw new IllegalStateException("released");
            }
        }
        if (z6 && (exchange = this.exchange) != null) {
            exchange.detachWithViolence();
        }
        this.interceptorScopedExchange = null;
    }

    @NotNull
    public final okhttp3.a getClient() {
        return this.client;
    }

    @Nullable
    public final RealConnection getConnection() {
        return this.connection;
    }

    @NotNull
    public final EventListener getEventListener$okhttp() {
        return this.eventListener;
    }

    public final boolean getForWebSocket() {
        return this.forWebSocket;
    }

    @Nullable
    public final Exchange getInterceptorScopedExchange$okhttp() {
        return this.interceptorScopedExchange;
    }

    @NotNull
    public final y getOriginalRequest() {
        return this.originalRequest;
    }

    @NotNull
    public final CopyOnWriteArrayList<RoutePlanner.Plan> getPlansToCancel$okhttp() {
        return this.plansToCancel;
    }

    @NotNull
    public final a0 getResponseWithInterceptorChain$okhttp() {
        ArrayList arrayList = new ArrayList();
        m.w(arrayList, this.client.x());
        arrayList.add(new RetryAndFollowUpInterceptor(this.client));
        arrayList.add(new BridgeInterceptor(this.client.n()));
        arrayList.add(new CacheInterceptor(this.client.g()));
        arrayList.add(ConnectInterceptor.INSTANCE);
        if (!this.forWebSocket) {
            m.w(arrayList, this.client.z());
        }
        arrayList.add(CallServerInterceptor.INSTANCE);
        boolean z6 = false;
        try {
            try {
                a0 proceed = new RealInterceptorChain(this, arrayList, 0, null, this.originalRequest, this.client.k(), this.client.G(), this.client.M()).proceed(this.originalRequest);
                if (!isCanceled()) {
                    noMoreExchanges$okhttp(null);
                    return proceed;
                }
                _UtilCommonKt.closeQuietly(proceed);
                throw new IOException("Canceled");
            } catch (IOException e6) {
                z6 = true;
                IOException noMoreExchanges$okhttp = noMoreExchanges$okhttp(e6);
                h.d(noMoreExchanges$okhttp, "null cannot be cast to non-null type kotlin.Throwable");
                throw noMoreExchanges$okhttp;
            }
        } catch (Throwable th) {
            if (!z6) {
                noMoreExchanges$okhttp(null);
            }
            throw th;
        }
    }

    @NotNull
    public final Exchange initExchange$okhttp(@NotNull RealInterceptorChain realInterceptorChain) {
        h.f(realInterceptorChain, "chain");
        synchronized (this) {
            if (this.expectMoreExchanges) {
                if (!this.responseBodyOpen && !this.requestBodyOpen && !this.socketSourceOpen && !this.socketSinkOpen) {
                    r rVar = r.f11914a;
                } else {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                throw new IllegalStateException("released");
            }
        }
        ExchangeFinder exchangeFinder = this.exchangeFinder;
        h.c(exchangeFinder);
        Exchange exchange = new Exchange(this, this.eventListener, exchangeFinder, exchangeFinder.find().newCodec$okhttp(this.client, realInterceptorChain));
        this.interceptorScopedExchange = exchange;
        this.exchange = exchange;
        synchronized (this) {
            this.requestBodyOpen = true;
            this.responseBodyOpen = true;
        }
        if (!this.canceled) {
            return exchange;
        }
        throw new IOException("Canceled");
    }

    @Override // okhttp3.Call
    public boolean isCanceled() {
        return this.canceled;
    }

    public boolean isExecuted() {
        return this.executed.get();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:54:0x0013, B:10:0x002f, B:12:0x0033, B:14:0x0037, B:16:0x003b, B:17:0x003d, B:19:0x0042, B:21:0x0046, B:23:0x004a, B:27:0x0053, B:31:0x005d, B:7:0x001d, B:47:0x0023, B:50:0x0029), top: B:53:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0033 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:54:0x0013, B:10:0x002f, B:12:0x0033, B:14:0x0037, B:16:0x003b, B:17:0x003d, B:19:0x0042, B:21:0x0046, B:23:0x004a, B:27:0x0053, B:31:0x005d, B:7:0x001d, B:47:0x0023, B:50:0x0029), top: B:53:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:54:0x0013, B:10:0x002f, B:12:0x0033, B:14:0x0037, B:16:0x003b, B:17:0x003d, B:19:0x0042, B:21:0x0046, B:23:0x004a, B:27:0x0053, B:31:0x005d, B:7:0x001d, B:47:0x0023, B:50:0x0029), top: B:53:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b A[Catch: all -> 0x0018, TryCatch #0 {all -> 0x0018, blocks: (B:54:0x0013, B:10:0x002f, B:12:0x0033, B:14:0x0037, B:16:0x003b, B:17:0x003d, B:19:0x0042, B:21:0x0046, B:23:0x004a, B:27:0x0053, B:31:0x005d, B:7:0x001d, B:47:0x0023, B:50:0x0029), top: B:53:0x0013 }] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IOException messageDone$okhttp(@NotNull Exchange exchange, boolean z6, boolean z7, boolean z8, boolean z9, @Nullable IOException iOException) {
        boolean z10;
        boolean z11;
        boolean z12;
        h.f(exchange, "exchange");
        if (h.a(exchange, this.exchange)) {
            synchronized (this) {
                z10 = false;
                if (z6) {
                    try {
                        if (!this.requestBodyOpen) {
                        }
                        if (z6) {
                            this.requestBodyOpen = false;
                        }
                        if (z7) {
                            this.responseBodyOpen = false;
                        }
                        if (z9) {
                            this.socketSinkOpen = false;
                        }
                        if (z8) {
                            this.socketSourceOpen = false;
                        }
                        if (this.requestBodyOpen && !this.responseBodyOpen && !this.socketSinkOpen && !this.socketSourceOpen) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12 && !this.expectMoreExchanges) {
                            z10 = true;
                        }
                        boolean z13 = z12;
                        z11 = z10;
                        z10 = z13;
                        r rVar = r.f11914a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if ((!z7 || !this.responseBodyOpen) && ((!z9 || !this.socketSinkOpen) && (!z8 || !this.socketSourceOpen))) {
                    z11 = false;
                    r rVar2 = r.f11914a;
                }
                if (z6) {
                }
                if (z7) {
                }
                if (z9) {
                }
                if (z8) {
                }
                if (this.requestBodyOpen) {
                }
                z12 = false;
                if (z12) {
                    z10 = true;
                }
                boolean z132 = z12;
                z11 = z10;
                z10 = z132;
                r rVar22 = r.f11914a;
            }
            if (z10) {
                this.exchange = null;
                RealConnection realConnection = this.connection;
                if (realConnection != null) {
                    realConnection.incrementSuccessCount$okhttp();
                }
            }
            if (z11) {
                return callDone(iOException);
            }
        }
        return iOException;
    }

    @Nullable
    public final IOException noMoreExchanges$okhttp(@Nullable IOException iOException) {
        boolean z6;
        synchronized (this) {
            try {
                z6 = false;
                if (this.expectMoreExchanges) {
                    this.expectMoreExchanges = false;
                    if (!this.requestBodyOpen && !this.responseBodyOpen && !this.socketSinkOpen && !this.socketSourceOpen) {
                        z6 = true;
                    }
                }
                r rVar = r.f11914a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            return callDone(iOException);
        }
        return iOException;
    }

    @NotNull
    public final String redactedUrl$okhttp() {
        return this.originalRequest.m().o();
    }

    @Nullable
    public final Socket releaseConnectionNoEvents$okhttp() {
        RealConnection realConnection = this.connection;
        h.c(realConnection);
        if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + realConnection);
        }
        List<Reference<RealCall>> calls = realConnection.getCalls();
        Iterator<Reference<RealCall>> it = calls.iterator();
        int i6 = 0;
        while (true) {
            if (it.hasNext()) {
                if (h.a(it.next().get(), this)) {
                    break;
                }
                i6++;
            } else {
                i6 = -1;
                break;
            }
        }
        if (i6 != -1) {
            calls.remove(i6);
            this.connection = null;
            if (calls.isEmpty()) {
                realConnection.setIdleAtNs(System.nanoTime());
                if (this.connectionPool.connectionBecameIdle(realConnection)) {
                    return realConnection.socket();
                }
            }
            return null;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // okhttp3.Call
    @NotNull
    public y request() {
        return this.originalRequest;
    }

    public final boolean retryAfterFailure() {
        RealConnection realConnection;
        Exchange exchange = this.exchange;
        if (exchange != null && exchange.getHasFailure$okhttp()) {
            ExchangeFinder exchangeFinder = this.exchangeFinder;
            h.c(exchangeFinder);
            RoutePlanner routePlanner = exchangeFinder.getRoutePlanner();
            Exchange exchange2 = this.exchange;
            if (exchange2 != null) {
                realConnection = exchange2.getConnection$okhttp();
            } else {
                realConnection = null;
            }
            if (routePlanner.hasNext(realConnection)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Nullable
    public <T> T tag(@NotNull KClass<T> kClass) {
        h.f(kClass, "type");
        return (T) r5.a.a(kClass).cast(this.tags.get().get(kClass));
    }

    @Override // okhttp3.Call
    @NotNull
    public w0 timeout() {
        return this.timeout;
    }

    public final void timeoutEarlyExit() {
        if (!this.timeoutEarlyExit) {
            this.timeoutEarlyExit = true;
            exit();
            return;
        }
        throw new IllegalStateException("Check failed.");
    }

    public final void upgradeToSocket() {
        timeoutEarlyExit();
        synchronized (this) {
            if (this.exchange != null) {
                if (!this.socketSinkOpen && !this.socketSourceOpen) {
                    if (!this.requestBodyOpen) {
                        if (this.responseBodyOpen) {
                            this.responseBodyOpen = false;
                            this.socketSinkOpen = true;
                            this.socketSourceOpen = true;
                            r rVar = r.f11914a;
                        } else {
                            throw new IllegalStateException("Check failed.");
                        }
                    } else {
                        throw new IllegalStateException("Check failed.");
                    }
                } else {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
    }

    @NotNull
    public Call clone() {
        return new RealCall(this.client, this.originalRequest, this.forWebSocket);
    }

    @Nullable
    public <T> T tag(@NotNull Class<? extends T> cls) {
        h.f(cls, "type");
        return (T) tag(r5.a.c(cls));
    }

    @NotNull
    public <T> T tag(@NotNull KClass<T> kClass, @NotNull Function0<? extends T> function0) {
        h.f(kClass, "type");
        h.f(function0, "computeIfAbsent");
        return (T) TagsKt.computeIfAbsent(this.tags, kClass, function0);
    }

    @NotNull
    public <T> T tag(@NotNull Class<T> cls, @NotNull Function0<? extends T> function0) {
        h.f(cls, "type");
        h.f(function0, "computeIfAbsent");
        return (T) TagsKt.computeIfAbsent(this.tags, r5.a.c(cls), function0);
    }
}
