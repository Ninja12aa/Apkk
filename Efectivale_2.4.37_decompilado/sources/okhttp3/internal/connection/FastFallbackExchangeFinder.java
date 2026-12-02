package okhttp3.internal.connection;

import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import okhttp3.internal._UtilJvmKt;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.RoutePlanner;
import org.jetbrains.annotations.NotNull;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class FastFallbackExchangeFinder implements ExchangeFinder {
    private final long connectDelayNanos;

    @NotNull
    private final BlockingQueue<RoutePlanner.ConnectResult> connectResults;
    private long nextTcpConnectAtNanos;

    @NotNull
    private final RoutePlanner routePlanner;

    @NotNull
    private final TaskRunner taskRunner;

    @NotNull
    private final CopyOnWriteArrayList<RoutePlanner.Plan> tcpConnectsInFlight;

    public FastFallbackExchangeFinder(@NotNull RoutePlanner routePlanner, @NotNull TaskRunner taskRunner) {
        h.f(routePlanner, "routePlanner");
        h.f(taskRunner, "taskRunner");
        this.routePlanner = routePlanner;
        this.taskRunner = taskRunner;
        this.connectDelayNanos = TimeUnit.MILLISECONDS.toNanos(250L);
        this.nextTcpConnectAtNanos = Long.MIN_VALUE;
        this.tcpConnectsInFlight = new CopyOnWriteArrayList<>();
        this.connectResults = taskRunner.getBackend().decorate(new LinkedBlockingDeque());
    }

    private final RoutePlanner.ConnectResult awaitTcpConnect(long j6, TimeUnit timeUnit) {
        RoutePlanner.ConnectResult poll;
        if (this.tcpConnectsInFlight.isEmpty() || (poll = this.connectResults.poll(j6, timeUnit)) == null) {
            return null;
        }
        this.tcpConnectsInFlight.remove(poll.getPlan());
        return poll;
    }

    private final void cancelInFlightConnects() {
        Iterator<RoutePlanner.Plan> it = this.tcpConnectsInFlight.iterator();
        h.e(it, "iterator(...)");
        while (it.hasNext()) {
            RoutePlanner.Plan next = it.next();
            next.mo11cancel();
            RoutePlanner.Plan mo13retry = next.mo13retry();
            if (mo13retry != null) {
                getRoutePlanner().getDeferredPlans().addLast(mo13retry);
            }
        }
        this.tcpConnectsInFlight.clear();
    }

    private final RoutePlanner.ConnectResult launchTcpConnect() {
        final RoutePlanner.Plan failedPlan;
        if (c.a(getRoutePlanner(), null, 1, null)) {
            try {
                failedPlan = getRoutePlanner().plan();
            } catch (Throwable th) {
                failedPlan = new FailedPlan(th);
            }
            if (failedPlan.isReady()) {
                return new RoutePlanner.ConnectResult(failedPlan, null, null, 6, null);
            }
            if (failedPlan instanceof FailedPlan) {
                return ((FailedPlan) failedPlan).getResult();
            }
            this.tcpConnectsInFlight.add(failedPlan);
            final String str = _UtilJvmKt.okHttpName + " connect " + getRoutePlanner().getAddress().l().o();
            TaskQueue.schedule$default(this.taskRunner.newQueue(), new Task(str) { // from class: okhttp3.internal.connection.FastFallbackExchangeFinder$launchTcpConnect$1
                @Override // okhttp3.internal.concurrent.Task
                public long runOnce() {
                    RoutePlanner.ConnectResult connectResult;
                    CopyOnWriteArrayList copyOnWriteArrayList;
                    BlockingQueue blockingQueue;
                    try {
                        connectResult = failedPlan.mo15connectTcp();
                    } catch (Throwable th2) {
                        connectResult = new RoutePlanner.ConnectResult(failedPlan, null, th2, 2, null);
                    }
                    copyOnWriteArrayList = this.tcpConnectsInFlight;
                    if (copyOnWriteArrayList.contains(failedPlan)) {
                        blockingQueue = this.connectResults;
                        blockingQueue.put(connectResult);
                        return -1L;
                    }
                    return -1L;
                }
            }, 0L, 2, null);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0002, B:5:0x000a, B:11:0x0020, B:13:0x002a, B:20:0x0054, B:23:0x005d, B:25:0x0063, B:27:0x0070, B:28:0x0078, B:31:0x007e, B:34:0x008a, B:36:0x0090, B:39:0x0096, B:40:0x009a, B:42:0x009e, B:43:0x009f, B:46:0x00a5, B:54:0x0049, B:56:0x00b2, B:57:0x00b9), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0002, B:5:0x000a, B:11:0x0020, B:13:0x002a, B:20:0x0054, B:23:0x005d, B:25:0x0063, B:27:0x0070, B:28:0x0078, B:31:0x007e, B:34:0x008a, B:36:0x0090, B:39:0x0096, B:40:0x009a, B:42:0x009e, B:43:0x009f, B:46:0x00a5, B:54:0x0049, B:56:0x00b2, B:57:0x00b9), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0002 A[SYNTHETIC] */
    @Override // okhttp3.internal.connection.ExchangeFinder
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RealConnection find() {
        RoutePlanner.ConnectResult launchTcpConnect;
        long j6;
        Throwable throwable;
        RoutePlanner.Plan nextPlan;
        IOException iOException = null;
        while (true) {
            try {
                if (this.tcpConnectsInFlight.isEmpty() && !c.a(getRoutePlanner(), null, 1, null)) {
                    cancelInFlightConnects();
                    h.c(iOException);
                    throw iOException;
                }
                if (!getRoutePlanner().isCanceled()) {
                    long nanoTime = this.taskRunner.getBackend().nanoTime();
                    long j7 = this.nextTcpConnectAtNanos - nanoTime;
                    if (!this.tcpConnectsInFlight.isEmpty() && j7 > 0) {
                        j6 = j7;
                        launchTcpConnect = null;
                        if (launchTcpConnect == null || (launchTcpConnect = awaitTcpConnect(j6, TimeUnit.NANOSECONDS)) != null) {
                            if (launchTcpConnect.isSuccess()) {
                                cancelInFlightConnects();
                                if (!launchTcpConnect.getPlan().isReady()) {
                                    launchTcpConnect = launchTcpConnect.getPlan().mo16connectTlsEtc();
                                }
                                if (launchTcpConnect.isSuccess()) {
                                    return launchTcpConnect.getPlan().mo12handleSuccess();
                                }
                            }
                            throwable = launchTcpConnect.getThrowable();
                            if (throwable != null) {
                                if (throwable instanceof IOException) {
                                    if (iOException == null) {
                                        iOException = (IOException) throwable;
                                    } else {
                                        g5.b.a(iOException, throwable);
                                    }
                                } else {
                                    throw throwable;
                                }
                            }
                            nextPlan = launchTcpConnect.getNextPlan();
                            if (nextPlan == null) {
                                getRoutePlanner().getDeferredPlans().addFirst(nextPlan);
                            }
                        }
                    }
                    launchTcpConnect = launchTcpConnect();
                    j6 = this.connectDelayNanos;
                    this.nextTcpConnectAtNanos = nanoTime + j6;
                    if (launchTcpConnect == null) {
                    }
                    if (launchTcpConnect.isSuccess()) {
                    }
                    throwable = launchTcpConnect.getThrowable();
                    if (throwable != null) {
                    }
                    nextPlan = launchTcpConnect.getNextPlan();
                    if (nextPlan == null) {
                    }
                } else {
                    throw new IOException("Canceled");
                }
            } finally {
                cancelInFlightConnects();
            }
        }
    }

    @Override // okhttp3.internal.connection.ExchangeFinder
    @NotNull
    public RoutePlanner getRoutePlanner() {
        return this.routePlanner;
    }
}
