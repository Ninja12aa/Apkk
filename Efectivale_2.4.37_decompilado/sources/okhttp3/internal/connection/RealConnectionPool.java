package okhttp3.internal.connection;

import a6.c0;
import a6.h;
import androidx.activity.k;
import g5.r;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
@SourceDebugExtension
/* loaded from: classes.dex */
public final class RealConnectionPool {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private final TaskQueue cleanupQueue;

    @NotNull
    private final RealConnectionPool$cleanupTask$1 cleanupTask;

    @NotNull
    private final ConnectionListener connectionListener;

    @NotNull
    private final ConcurrentLinkedQueue<RealConnection> connections;
    private final long keepAliveDurationNs;
    private final int maxIdleConnections;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        @NotNull
        public final RealConnectionPool get(@NotNull h hVar) {
            s5.h.f(hVar, "connectionPool");
            return hVar.a();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [okhttp3.internal.connection.RealConnectionPool$cleanupTask$1] */
    public RealConnectionPool(@NotNull TaskRunner taskRunner, int i6, long j6, @NotNull TimeUnit timeUnit, @NotNull ConnectionListener connectionListener) {
        s5.h.f(taskRunner, "taskRunner");
        s5.h.f(timeUnit, "timeUnit");
        s5.h.f(connectionListener, "connectionListener");
        this.maxIdleConnections = i6;
        this.connectionListener = connectionListener;
        this.keepAliveDurationNs = timeUnit.toNanos(j6);
        this.cleanupQueue = taskRunner.newQueue();
        final String str = _UtilJvmKt.okHttpName + " ConnectionPool connection closer";
        this.cleanupTask = new Task(str) { // from class: okhttp3.internal.connection.RealConnectionPool$cleanupTask$1
            @Override // okhttp3.internal.concurrent.Task
            public long runOnce() {
                return RealConnectionPool.this.closeConnections(System.nanoTime());
            }
        };
        this.connections = new ConcurrentLinkedQueue<>();
        if (j6 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j6).toString());
    }

    private final int pruneAndGetAllocationCount(RealConnection realConnection, long j6) {
        if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + realConnection);
        }
        List<Reference<RealCall>> calls = realConnection.getCalls();
        int i6 = 0;
        while (i6 < calls.size()) {
            Reference<RealCall> reference = calls.get(i6);
            if (reference.get() != null) {
                i6++;
            } else {
                s5.h.d(reference, "null cannot be cast to non-null type okhttp3.internal.connection.RealCall.CallReference");
                Platform.Companion.get().logCloseableLeak("A connection to " + realConnection.route().a().l() + " was leaked. Did you forget to close a response body?", ((RealCall.CallReference) reference).getCallStackTrace());
                calls.remove(i6);
                if (calls.isEmpty()) {
                    realConnection.setIdleAtNs(j6 - this.keepAliveDurationNs);
                    return 0;
                }
            }
        }
        return calls.size();
    }

    @Nullable
    public final RealConnection callAcquirePooledConnection$okhttp(boolean z6, @NotNull a6.a aVar, @NotNull RealCall realCall, @Nullable List<c0> list, boolean z7) {
        boolean z8;
        boolean noNewExchanges;
        Socket releaseConnectionNoEvents$okhttp;
        s5.h.f(aVar, "address");
        s5.h.f(realCall, "call");
        Iterator<RealConnection> it = this.connections.iterator();
        s5.h.e(it, "iterator(...)");
        while (it.hasNext()) {
            RealConnection next = it.next();
            s5.h.c(next);
            synchronized (next) {
                z8 = false;
                if (z7) {
                    try {
                        if (!next.isMultiplexed$okhttp()) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (next.isEligible$okhttp(aVar, list)) {
                    realCall.acquireConnectionNoEvents(next);
                    z8 = true;
                }
            }
            if (z8) {
                if (next.isHealthy(z6)) {
                    return next;
                }
                synchronized (next) {
                    noNewExchanges = next.getNoNewExchanges();
                    next.setNoNewExchanges(true);
                    releaseConnectionNoEvents$okhttp = realCall.releaseConnectionNoEvents$okhttp();
                }
                if (releaseConnectionNoEvents$okhttp != null) {
                    _UtilJvmKt.closeQuietly(releaseConnectionNoEvents$okhttp);
                    this.connectionListener.connectionClosed(next);
                } else if (!noNewExchanges) {
                    this.connectionListener.noNewExchanges(next);
                }
            }
        }
        return null;
    }

    public final long closeConnections(long j6) {
        long j7 = (j6 - this.keepAliveDurationNs) + 1;
        Iterator<RealConnection> it = this.connections.iterator();
        s5.h.e(it, "iterator(...)");
        RealConnection realConnection = null;
        long j8 = Long.MAX_VALUE;
        int i6 = 0;
        RealConnection realConnection2 = null;
        RealConnection realConnection3 = null;
        int i7 = 0;
        while (it.hasNext()) {
            RealConnection next = it.next();
            s5.h.c(next);
            synchronized (next) {
                if (pruneAndGetAllocationCount(next, j6) > 0) {
                    i7++;
                } else {
                    long idleAtNs = next.getIdleAtNs();
                    if (idleAtNs < j7) {
                        realConnection2 = next;
                        j7 = idleAtNs;
                    }
                    i6++;
                    if (idleAtNs < j8) {
                        realConnection3 = next;
                        j8 = idleAtNs;
                    }
                }
                r rVar = r.f11914a;
            }
        }
        if (realConnection2 != null) {
            realConnection = realConnection2;
        } else if (i6 > this.maxIdleConnections) {
            j7 = j8;
            realConnection = realConnection3;
        } else {
            j7 = -1;
        }
        if (realConnection != null) {
            synchronized (realConnection) {
                if (!realConnection.getCalls().isEmpty()) {
                    return 0L;
                }
                if (realConnection.getIdleAtNs() != j7) {
                    return 0L;
                }
                realConnection.setNoNewExchanges(true);
                this.connections.remove(realConnection);
                _UtilJvmKt.closeQuietly(realConnection.socket());
                this.connectionListener.connectionClosed(realConnection);
                if (this.connections.isEmpty()) {
                    this.cleanupQueue.cancelAll();
                }
                return 0L;
            }
        }
        if (realConnection3 != null) {
            return (j8 + this.keepAliveDurationNs) - j6;
        }
        if (i7 <= 0) {
            return -1L;
        }
        return this.keepAliveDurationNs;
    }

    public final boolean connectionBecameIdle(@NotNull RealConnection realConnection) {
        s5.h.f(realConnection, "connection");
        if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + realConnection);
        }
        if (!realConnection.getNoNewExchanges() && this.maxIdleConnections != 0) {
            scheduleCloser();
            return false;
        }
        realConnection.setNoNewExchanges(true);
        this.connections.remove(realConnection);
        if (this.connections.isEmpty()) {
            this.cleanupQueue.cancelAll();
        }
        return true;
    }

    public final int connectionCount() {
        return this.connections.size();
    }

    public final void evictAll() {
        Socket socket;
        Iterator<RealConnection> it = this.connections.iterator();
        s5.h.e(it, "iterator(...)");
        while (it.hasNext()) {
            RealConnection next = it.next();
            s5.h.c(next);
            synchronized (next) {
                if (next.getCalls().isEmpty()) {
                    it.remove();
                    next.setNoNewExchanges(true);
                    socket = next.socket();
                } else {
                    socket = null;
                }
            }
            if (socket != null) {
                _UtilJvmKt.closeQuietly(socket);
                this.connectionListener.connectionClosed(next);
            }
        }
        if (this.connections.isEmpty()) {
            this.cleanupQueue.cancelAll();
        }
    }

    @NotNull
    public final ConnectionListener getConnectionListener$okhttp() {
        return this.connectionListener;
    }

    public final long getKeepAliveDurationNs$okhttp() {
        return this.keepAliveDurationNs;
    }

    public final int idleConnectionCount() {
        boolean isEmpty;
        ConcurrentLinkedQueue<RealConnection> concurrentLinkedQueue = this.connections;
        int i6 = 0;
        if (k.a(concurrentLinkedQueue) && concurrentLinkedQueue.isEmpty()) {
            return 0;
        }
        for (RealConnection realConnection : concurrentLinkedQueue) {
            s5.h.c(realConnection);
            synchronized (realConnection) {
                isEmpty = realConnection.getCalls().isEmpty();
            }
            if (isEmpty && (i6 = i6 + 1) < 0) {
                m.r();
            }
        }
        return i6;
    }

    public final void put(@NotNull RealConnection realConnection) {
        s5.h.f(realConnection, "connection");
        if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(realConnection)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + realConnection);
        }
        this.connections.add(realConnection);
        scheduleCloser();
    }

    public final void scheduleCloser() {
        TaskQueue.schedule$default(this.cleanupQueue, this.cleanupTask, 0L, 2, null);
    }
}
