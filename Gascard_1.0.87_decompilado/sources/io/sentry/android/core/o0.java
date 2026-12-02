package io.sentry.android.core;

import android.os.ProfilingResult;
import android.os.SystemClock;
import io.sentry.C1161j0;
import io.sentry.C1186w0;
import io.sentry.C1190y0;
import io.sentry.CompositePerformanceCollector;
import io.sentry.DataCategory;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IContinuousProfiler;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.P0;
import io.sentry.ProfileLifecycle;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.TracesSampler;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import io.sentry.n1;
import io.sentry.protocol.SentryId;
import io.sentry.transport.RateLimiter;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o0 implements IContinuousProfiler, io.sentry.transport.m {

    /* renamed from: H, reason: collision with root package name */
    public final ILogger f9334H;

    /* renamed from: L, reason: collision with root package name */
    public final C1129q f9335L;

    /* renamed from: M, reason: collision with root package name */
    public final r f9336M;

    /* renamed from: X, reason: collision with root package name */
    public final n0 f9338X;

    /* renamed from: Z, reason: collision with root package name */
    public IScopes f9340Z;

    /* renamed from: a0, reason: collision with root package name */
    public CompositePerformanceCollector f9341a0;

    /* renamed from: b0, reason: collision with root package name */
    public Future f9342b0;

    /* renamed from: c0, reason: collision with root package name */
    public SentryId f9343c0;

    /* renamed from: d0, reason: collision with root package name */
    public SentryId f9344d0;

    /* renamed from: e0, reason: collision with root package name */
    public final AtomicBoolean f9345e0;

    /* renamed from: f0, reason: collision with root package name */
    public P0 f9346f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f9347g0;
    public boolean h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f9348i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f9349j0;

    /* renamed from: k0, reason: collision with root package name */
    public final AutoClosableReentrantLock f9350k0;

    /* renamed from: l0, reason: collision with root package name */
    public final ArrayDeque f9351l0;

    /* renamed from: m0, reason: collision with root package name */
    public final AutoClosableReentrantLock f9352m0;

    /* renamed from: Q, reason: collision with root package name */
    public s0 f9337Q = null;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f9339Y = false;

    /* JADX WARN: Type inference failed for: r0v2, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public o0(ILogger iLogger, SentryFrameMetricsCollector sentryFrameMetricsCollector, C1129q c1129q, r rVar) {
        SentryId sentryId = SentryId.EMPTY_ID;
        this.f9343c0 = sentryId;
        this.f9344d0 = sentryId;
        this.f9345e0 = new AtomicBoolean(false);
        this.f9346f0 = new n1();
        this.f9347g0 = true;
        this.h0 = false;
        this.f9348i0 = false;
        this.f9349j0 = 0;
        this.f9350k0 = new Object();
        this.f9351l0 = new ArrayDeque(10);
        this.f9352m0 = new Object();
        this.f9334H = iLogger;
        this.f9338X = new n0(sentryFrameMetricsCollector);
        this.f9335L = c1129q;
        this.f9336M = rVar;
    }

    @Override // io.sentry.IContinuousProfiler
    public final void a(ProfileLifecycle profileLifecycle) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9350k0;
        autoClosableReentrantLock.a();
        try {
            int i6 = m0.f9325a[profileLifecycle.ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    this.h0 = true;
                }
            } else {
                int i7 = this.f9349j0 - 1;
                this.f9349j0 = i7;
                int max = Math.max(0, i7);
                this.f9349j0 = max;
                if (max > 0) {
                    autoClosableReentrantLock.close();
                    return;
                }
                this.h0 = true;
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.IContinuousProfiler
    public final void b(ProfileLifecycle profileLifecycle, TracesSampler tracesSampler) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9350k0;
        autoClosableReentrantLock.a();
        try {
            if (this.f9347g0) {
                this.f9348i0 = tracesSampler.b(io.sentry.util.n.a().c());
                this.f9347g0 = false;
            }
            boolean z3 = this.f9348i0;
            ILogger iLogger = this.f9334H;
            if (!z3) {
                iLogger.r(SentryLevel.DEBUG, "Profiler was not started due to sampling decision.", new Object[0]);
                autoClosableReentrantLock.close();
                return;
            }
            int i6 = m0.f9325a[profileLifecycle.ordinal()];
            if (i6 != 1) {
                if (i6 == 2 && f()) {
                    iLogger.r(SentryLevel.WARNING, "Unexpected call to startProfiler(MANUAL) while profiler already running. Skipping.", new Object[0]);
                    autoClosableReentrantLock.close();
                    return;
                }
            } else {
                this.f9349j0 = Math.max(0, this.f9349j0) + 1;
            }
            if (!f()) {
                iLogger.r(SentryLevel.DEBUG, "Started Profiler.", new Object[0]);
                this.h0 = false;
                h();
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.IContinuousProfiler
    public final void c() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9350k0;
        autoClosableReentrantLock.a();
        try {
            this.f9347g0 = true;
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.IContinuousProfiler
    public final void close(boolean z3) {
        io.sentry.profiling.c cVar;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9350k0;
        autoClosableReentrantLock.a();
        try {
            this.f9349j0 = 0;
            this.h0 = true;
            if (z3) {
                this.f9345e0.set(true);
                i(false);
                AutoClosableReentrantLock autoClosableReentrantLock2 = this.f9352m0;
                autoClosableReentrantLock2.a();
                try {
                    io.sentry.android.core.internal.profiling.a aVar = (io.sentry.android.core.internal.profiling.a) this.f9351l0.peekLast();
                    if (aVar != null) {
                        synchronized (aVar) {
                            cVar = aVar.f9192d;
                        }
                        if (cVar == io.sentry.profiling.c.UNKNOWN) {
                            aVar.a(io.sentry.profiling.c.NOT_RECORDED);
                        }
                    }
                    autoClosableReentrantLock2.close();
                } catch (Throwable th) {
                    try {
                        autoClosableReentrantLock2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    @Override // io.sentry.IContinuousProfiler
    public final io.sentry.profiling.c d(SentryId sentryId, P0 p02, P0 p03) {
        boolean z3;
        P0 p04;
        io.sentry.profiling.c cVar;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9352m0;
        autoClosableReentrantLock.a();
        try {
            Iterator it = this.f9351l0.iterator();
            boolean z4 = false;
            boolean z6 = false;
            while (it.hasNext()) {
                io.sentry.android.core.internal.profiling.a aVar = (io.sentry.android.core.internal.profiling.a) it.next();
                if (aVar.f9189a.equals(sentryId)) {
                    if (p03.b(aVar.f9190b) < 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && ((p04 = aVar.f9191c) == null || !p02.c(p04))) {
                        synchronized (aVar) {
                            cVar = aVar.f9192d;
                        }
                        io.sentry.profiling.c cVar2 = io.sentry.profiling.c.RECORDED;
                        if (cVar == cVar2) {
                            autoClosableReentrantLock.close();
                            return cVar2;
                        }
                        if (cVar == io.sentry.profiling.c.UNKNOWN) {
                            z4 = true;
                        } else {
                            z6 = true;
                        }
                    }
                }
            }
            if (z4) {
                io.sentry.profiling.c cVar3 = io.sentry.profiling.c.UNKNOWN;
                autoClosableReentrantLock.close();
                return cVar3;
            }
            if (z6) {
                io.sentry.profiling.c cVar4 = io.sentry.profiling.c.NOT_RECORDED;
                autoClosableReentrantLock.close();
                return cVar4;
            }
            io.sentry.profiling.c cVar5 = io.sentry.profiling.c.UNKNOWN;
            autoClosableReentrantLock.close();
            return cVar5;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.IContinuousProfiler
    public final SentryId e() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9350k0;
        autoClosableReentrantLock.a();
        try {
            SentryId sentryId = this.f9343c0;
            autoClosableReentrantLock.close();
            return sentryId;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean f() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9350k0;
        autoClosableReentrantLock.a();
        try {
            boolean z3 = this.f9339Y;
            autoClosableReentrantLock.close();
            return z3;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final IScopes g() {
        IScopes iScopes = this.f9340Z;
        if (iScopes != null && iScopes != C1161j0.f9956b) {
            return iScopes;
        }
        IScopes currentScopes = Sentry.getCurrentScopes();
        if (currentScopes == C1161j0.f9956b) {
            this.f9334H.r(SentryLevel.ERROR, "PerfettoContinuousProfiler: scopes not available. This is unexpected.", new Object[0]);
            return currentScopes;
        }
        this.f9340Z = currentScopes;
        this.f9341a0 = currentScopes.getOptions().getCompositePerformanceCollector();
        RateLimiter rateLimiter = currentScopes.getRateLimiter();
        if (rateLimiter != null) {
            rateLimiter.f10342Q.add(this);
        }
        return this.f9340Z;
    }

    public final void h() {
        ArrayDeque arrayDeque = this.f9351l0;
        IScopes g6 = g();
        RateLimiter rateLimiter = g6.getRateLimiter();
        ILogger iLogger = this.f9334H;
        if (rateLimiter != null && (rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.ProfileChunkUi))) {
            iLogger.r(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
            i(false);
            return;
        }
        if (g6.getOptions().getConnectionStatusProvider().i() == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
            iLogger.r(SentryLevel.WARNING, "Device is offline. Stopping profiler.", new Object[0]);
            i(false);
            return;
        }
        this.f9346f0 = g6.getOptions().getDateProvider().a();
        this.f9337Q = (s0) this.f9336M.get();
        SentryId sentryId = SentryId.EMPTY_ID;
        if (sentryId.equals(this.f9343c0)) {
            this.f9343c0 = new SentryId();
        }
        io.sentry.android.core.internal.profiling.a aVar = new io.sentry.android.core.internal.profiling.a(this.f9343c0, this.f9346f0);
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9352m0;
        autoClosableReentrantLock.a();
        try {
            if (arrayDeque.size() == 10) {
                arrayDeque.removeFirst();
            }
            arrayDeque.addLast(aVar);
            autoClosableReentrantLock.close();
            if (!this.f9337Q.c(aVar)) {
                autoClosableReentrantLock.a();
                try {
                    arrayDeque.remove(aVar);
                    autoClosableReentrantLock.close();
                    this.f9343c0 = sentryId;
                    this.f9344d0 = sentryId;
                    iLogger.r(SentryLevel.ERROR, "Failed to start Perfetto profiling.", new Object[0]);
                    return;
                } catch (Throwable th) {
                    try {
                        autoClosableReentrantLock.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            this.f9339Y = true;
            if (this.f9344d0.equals(sentryId)) {
                this.f9344d0 = new SentryId();
            }
            CompositePerformanceCollector compositePerformanceCollector = this.f9341a0;
            String sentryId2 = this.f9344d0.toString();
            n0 n0Var = this.f9338X;
            n0Var.f9328c = compositePerformanceCollector;
            n0Var.f9329d = sentryId2;
            n0Var.f9333h = SystemClock.elapsedRealtimeNanos();
            n0Var.f9330e.clear();
            n0Var.f9331f.clear();
            n0Var.f9332g.clear();
            n0Var.f9327b = n0Var.f9326a.c(new C1131t(1, n0Var));
            if (compositePerformanceCollector != null) {
                compositePerformanceCollector.c(sentryId2);
            }
            try {
                this.f9342b0 = this.f9335L.f9395L.getExecutorService().b(new androidx.lifecycle.G(14, this), 60000L);
            } catch (RejectedExecutionException e5) {
                iLogger.E(SentryLevel.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", e5);
                this.h0 = true;
            }
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e4  */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [io.sentry.CompositePerformanceCollector, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(boolean z3) {
        IScopes iScopes;
        ?? r22;
        final io.sentry.android.core.internal.profiling.a aVar;
        final boolean z4;
        String str;
        IScopes iScopes2;
        long j;
        s0 s0Var = this.f9337Q;
        Future future = this.f9342b0;
        if (future != null) {
            future.cancel(false);
        }
        if (s0Var != null && this.f9339Y) {
            IScopes g6 = g();
            final SentryOptions options = g6.getOptions();
            n0 n0Var = this.f9338X;
            n0Var.getClass();
            final HashMap hashMap = new HashMap();
            n0Var.f9326a.d(n0Var.f9327b);
            n0Var.f9327b = null;
            ConcurrentLinkedDeque concurrentLinkedDeque = n0Var.f9332g;
            ConcurrentLinkedDeque concurrentLinkedDeque2 = n0Var.f9331f;
            ConcurrentLinkedDeque concurrentLinkedDeque3 = n0Var.f9330e;
            if (!concurrentLinkedDeque3.isEmpty()) {
                hashMap.put("slow_frame_renders", new io.sentry.profilemeasurements.a("nanosecond", new ArrayList(concurrentLinkedDeque3)));
            }
            if (!concurrentLinkedDeque2.isEmpty()) {
                hashMap.put("frozen_frame_renders", new io.sentry.profilemeasurements.a("nanosecond", new ArrayList(concurrentLinkedDeque2)));
            }
            if (!concurrentLinkedDeque.isEmpty()) {
                hashMap.put("screen_frame_rates", new io.sentry.profilemeasurements.a("hz", new ArrayList(concurrentLinkedDeque)));
            }
            CompositePerformanceCollector compositePerformanceCollector = n0Var.f9328c;
            if (compositePerformanceCollector != null && (str = n0Var.f9329d) != null) {
                List f2 = compositePerformanceCollector.f(str);
                long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long j6 = n0Var.f9333h;
                if (f2 != null) {
                    ArrayList arrayList = (ArrayList) f2;
                    if (!arrayList.isEmpty()) {
                        ArrayDeque arrayDeque = new ArrayDeque(arrayList.size());
                        ArrayDeque arrayDeque2 = new ArrayDeque(arrayList.size());
                        ArrayDeque arrayDeque3 = new ArrayDeque(arrayList.size());
                        synchronized (f2) {
                            try {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    C1186w0 c1186w0 = (C1186w0) it.next();
                                    long j7 = elapsedRealtimeNanos;
                                    long j8 = c1186w0.f10460g;
                                    long j9 = (j7 - (nanos - j8)) - j6;
                                    Iterator it2 = it;
                                    if (c1186w0.f10455b) {
                                        iScopes2 = g6;
                                        j = j6;
                                        arrayDeque.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j9), Double.valueOf(c1186w0.f10454a), j8));
                                    } else {
                                        iScopes2 = g6;
                                        j = j6;
                                    }
                                    if (c1186w0.f10457d) {
                                        arrayDeque2.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j9), Long.valueOf(c1186w0.f10456c), j8));
                                    }
                                    if (c1186w0.f10459f) {
                                        arrayDeque3.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j9), Long.valueOf(c1186w0.f10458e), j8));
                                    }
                                    elapsedRealtimeNanos = j7;
                                    it = it2;
                                    g6 = iScopes2;
                                    j6 = j;
                                }
                                iScopes = g6;
                            } finally {
                            }
                        }
                        if (!arrayDeque.isEmpty()) {
                            hashMap.put("cpu_usage", new io.sentry.profilemeasurements.a("percent", arrayDeque));
                        }
                        if (!arrayDeque2.isEmpty()) {
                            hashMap.put("memory_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque2));
                        }
                        if (!arrayDeque3.isEmpty()) {
                            hashMap.put("memory_native_footprint", new io.sentry.profilemeasurements.a("byte", arrayDeque3));
                        }
                        r22 = 0;
                    }
                }
                iScopes = g6;
                r22 = 0;
            } else {
                iScopes = g6;
                r22 = 0;
            }
            n0Var.f9328c = r22;
            n0Var.f9329d = r22;
            final SentryId sentryId = this.f9343c0;
            final SentryId sentryId2 = this.f9344d0;
            final P0 p02 = this.f9346f0;
            P0 a6 = options.getDateProvider().a();
            AutoClosableReentrantLock autoClosableReentrantLock = this.f9352m0;
            autoClosableReentrantLock.a();
            try {
                io.sentry.android.core.internal.profiling.a aVar2 = (io.sentry.android.core.internal.profiling.a) this.f9351l0.peekLast();
                if (aVar2 != null && aVar2.f9191c == null) {
                    aVar2.f9191c = a6;
                    autoClosableReentrantLock.close();
                    aVar = aVar2;
                    this.f9339Y = false;
                    this.f9337Q = null;
                    SentryId sentryId3 = SentryId.EMPTY_ID;
                    this.f9344d0 = sentryId3;
                    if (z3 || this.h0) {
                        this.f9343c0 = sentryId3;
                    }
                    if (!z3 && !this.h0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    final IScopes iScopes3 = iScopes;
                    Consumer consumer = new Consumer() { // from class: io.sentry.android.core.l0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            io.sentry.profiling.c cVar;
                            File file = (File) obj;
                            o0 o0Var = o0.this;
                            AtomicBoolean atomicBoolean = o0Var.f9345e0;
                            ILogger iLogger = o0Var.f9334H;
                            io.sentry.android.core.internal.profiling.a aVar3 = aVar;
                            if (aVar3 != null) {
                                if (file != null && !atomicBoolean.get()) {
                                    cVar = io.sentry.profiling.c.RECORDED;
                                } else {
                                    cVar = io.sentry.profiling.c.NOT_RECORDED;
                                }
                                aVar3.a(cVar);
                            }
                            if (file == null) {
                                iLogger.r(SentryLevel.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", new Object[0]);
                            } else {
                                C1190y0 c1190y0 = new C1190y0(sentryId, sentryId2, hashMap, file, p02);
                                c1190y0.f10488g = "application/x-perfetto-trace";
                                IScopes iScopes4 = iScopes3;
                                SentryOptions sentryOptions = options;
                                E1.i iVar = new E1.i(o0Var, iScopes4, c1190y0, sentryOptions, 5);
                                try {
                                    if (Thread.currentThread().getName().startsWith("SentryExecutorServiceThreadFactory")) {
                                        iVar.run();
                                    } else {
                                        o0Var.f9335L.f9395L.getExecutorService().submit(iVar);
                                    }
                                } catch (Throwable th) {
                                    sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to send profile chunk.", th);
                                }
                            }
                            if (z4) {
                                AutoClosableReentrantLock autoClosableReentrantLock2 = o0Var.f9350k0;
                                autoClosableReentrantLock2.a();
                                try {
                                    if (!o0Var.f9339Y && !atomicBoolean.get() && !o0Var.h0) {
                                        iLogger.r(SentryLevel.DEBUG, "Profile chunk finished. Starting a new one.", new Object[0]);
                                        o0Var.h();
                                        autoClosableReentrantLock2.close();
                                    }
                                    iLogger.r(SentryLevel.DEBUG, "Profile chunk finished, but profiler was already restarted, closed or stopped. Skipping.", new Object[0]);
                                    autoClosableReentrantLock2.close();
                                } finally {
                                }
                            } else {
                                iLogger.r(SentryLevel.DEBUG, "Profile chunk finished.", new Object[0]);
                            }
                        }
                    };
                    if (s0Var.f9407h) {
                        s0Var.f9400a.r(SentryLevel.WARNING, "PerfettoProfiler was never started", new Object[0]);
                        consumer.accept(null);
                        return;
                    }
                    s0Var.f9403d.cancel();
                    synchronized (s0Var.f9404e) {
                        try {
                            ProfilingResult profilingResult = s0Var.f9405f;
                            if (profilingResult != null) {
                                consumer.accept(s0Var.b(profilingResult));
                                return;
                            }
                            s0Var.f9406g = consumer;
                            try {
                                s0Var.f9401b.b(new androidx.lifecycle.G(15, s0Var), 5000L);
                                return;
                            } catch (RejectedExecutionException e5) {
                                s0Var.f9400a.E(SentryLevel.DEBUG, "Failed to schedule profiling result timeout.", e5);
                                return;
                            }
                        } finally {
                        }
                    }
                }
                autoClosableReentrantLock.close();
                aVar = null;
                this.f9339Y = false;
                this.f9337Q = null;
                SentryId sentryId32 = SentryId.EMPTY_ID;
                this.f9344d0 = sentryId32;
                if (z3) {
                }
                this.f9343c0 = sentryId32;
                if (!z3) {
                }
                z4 = false;
                final IScopes iScopes32 = iScopes;
                Consumer consumer2 = new Consumer() { // from class: io.sentry.android.core.l0
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        io.sentry.profiling.c cVar;
                        File file = (File) obj;
                        o0 o0Var = o0.this;
                        AtomicBoolean atomicBoolean = o0Var.f9345e0;
                        ILogger iLogger = o0Var.f9334H;
                        io.sentry.android.core.internal.profiling.a aVar3 = aVar;
                        if (aVar3 != null) {
                            if (file != null && !atomicBoolean.get()) {
                                cVar = io.sentry.profiling.c.RECORDED;
                            } else {
                                cVar = io.sentry.profiling.c.NOT_RECORDED;
                            }
                            aVar3.a(cVar);
                        }
                        if (file == null) {
                            iLogger.r(SentryLevel.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", new Object[0]);
                        } else {
                            C1190y0 c1190y0 = new C1190y0(sentryId, sentryId2, hashMap, file, p02);
                            c1190y0.f10488g = "application/x-perfetto-trace";
                            IScopes iScopes4 = iScopes32;
                            SentryOptions sentryOptions = options;
                            E1.i iVar = new E1.i(o0Var, iScopes4, c1190y0, sentryOptions, 5);
                            try {
                                if (Thread.currentThread().getName().startsWith("SentryExecutorServiceThreadFactory")) {
                                    iVar.run();
                                } else {
                                    o0Var.f9335L.f9395L.getExecutorService().submit(iVar);
                                }
                            } catch (Throwable th) {
                                sentryOptions.getLogger().E(SentryLevel.DEBUG, "Failed to send profile chunk.", th);
                            }
                        }
                        if (z4) {
                            AutoClosableReentrantLock autoClosableReentrantLock2 = o0Var.f9350k0;
                            autoClosableReentrantLock2.a();
                            try {
                                if (!o0Var.f9339Y && !atomicBoolean.get() && !o0Var.h0) {
                                    iLogger.r(SentryLevel.DEBUG, "Profile chunk finished. Starting a new one.", new Object[0]);
                                    o0Var.h();
                                    autoClosableReentrantLock2.close();
                                }
                                iLogger.r(SentryLevel.DEBUG, "Profile chunk finished, but profiler was already restarted, closed or stopped. Skipping.", new Object[0]);
                                autoClosableReentrantLock2.close();
                            } finally {
                            }
                        } else {
                            iLogger.r(SentryLevel.DEBUG, "Profile chunk finished.", new Object[0]);
                        }
                    }
                };
                if (s0Var.f9407h) {
                }
            } finally {
            }
        } else {
            SentryId sentryId4 = SentryId.EMPTY_ID;
            this.f9343c0 = sentryId4;
            this.f9344d0 = sentryId4;
        }
    }

    @Override // io.sentry.transport.m
    public final void onRateLimitChanged(RateLimiter rateLimiter) {
        if (!rateLimiter.b(DataCategory.All) && !rateLimiter.b(DataCategory.ProfileChunkUi)) {
            return;
        }
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9350k0;
        autoClosableReentrantLock.a();
        try {
            this.f9334H.r(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
            i(false);
            autoClosableReentrantLock.close();
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
