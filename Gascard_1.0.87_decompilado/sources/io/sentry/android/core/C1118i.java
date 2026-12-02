package io.sentry.android.core;

import io.sentry.C1161j0;
import io.sentry.C1190y0;
import io.sentry.CompositePerformanceCollector;
import io.sentry.DataCategory;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IContinuousProfiler;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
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
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1118i implements IContinuousProfiler, io.sentry.transport.m {

    /* renamed from: H, reason: collision with root package name */
    public final ILogger f9130H;

    /* renamed from: L, reason: collision with root package name */
    public final String f9131L;

    /* renamed from: M, reason: collision with root package name */
    public final int f9132M;

    /* renamed from: Q, reason: collision with root package name */
    public final io.sentry.util.f f9133Q;

    /* renamed from: X, reason: collision with root package name */
    public final Q f9134X;

    /* renamed from: Z, reason: collision with root package name */
    public final SentryFrameMetricsCollector f9136Z;

    /* renamed from: c0, reason: collision with root package name */
    public IScopes f9139c0;

    /* renamed from: d0, reason: collision with root package name */
    public Future f9140d0;

    /* renamed from: e0, reason: collision with root package name */
    public CompositePerformanceCollector f9141e0;

    /* renamed from: g0, reason: collision with root package name */
    public SentryId f9143g0;
    public SentryId h0;

    /* renamed from: i0, reason: collision with root package name */
    public final AtomicBoolean f9144i0;

    /* renamed from: j0, reason: collision with root package name */
    public P0 f9145j0;

    /* renamed from: k0, reason: collision with root package name */
    public volatile boolean f9146k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f9147l0;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f9148m0;

    /* renamed from: n0, reason: collision with root package name */
    public int f9149n0;

    /* renamed from: o0, reason: collision with root package name */
    public final AutoClosableReentrantLock f9150o0;

    /* renamed from: p0, reason: collision with root package name */
    public final AutoClosableReentrantLock f9151p0;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f9135Y = false;

    /* renamed from: a0, reason: collision with root package name */
    public C1134w f9137a0 = null;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f9138b0 = false;

    /* renamed from: f0, reason: collision with root package name */
    public final ArrayList f9142f0 = new ArrayList();

    /* JADX WARN: Type inference failed for: r0v1, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public C1118i(Q q6, SentryFrameMetricsCollector sentryFrameMetricsCollector, ILogger iLogger, String str, int i6, io.sentry.util.f fVar) {
        SentryId sentryId = SentryId.EMPTY_ID;
        this.f9143g0 = sentryId;
        this.h0 = sentryId;
        this.f9144i0 = new AtomicBoolean(false);
        this.f9145j0 = new n1();
        this.f9146k0 = true;
        this.f9147l0 = false;
        this.f9148m0 = false;
        this.f9149n0 = 0;
        this.f9150o0 = new Object();
        this.f9151p0 = new Object();
        this.f9130H = iLogger;
        this.f9136Z = sentryFrameMetricsCollector;
        this.f9134X = q6;
        this.f9131L = str;
        this.f9132M = i6;
        this.f9133Q = fVar;
    }

    @Override // io.sentry.IContinuousProfiler
    public final void a(ProfileLifecycle profileLifecycle) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9150o0;
        autoClosableReentrantLock.a();
        try {
            int i6 = AbstractC1116h.f9127a[profileLifecycle.ordinal()];
            if (i6 != 1) {
                if (i6 == 2) {
                    this.f9147l0 = true;
                }
            } else {
                int i7 = this.f9149n0 - 1;
                this.f9149n0 = i7;
                if (i7 > 0) {
                    autoClosableReentrantLock.close();
                    return;
                } else {
                    if (i7 < 0) {
                        this.f9149n0 = 0;
                    }
                    this.f9147l0 = true;
                }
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
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9150o0;
        autoClosableReentrantLock.a();
        try {
            if (this.f9146k0) {
                this.f9148m0 = tracesSampler.b(io.sentry.util.n.a().c());
                this.f9146k0 = false;
            }
            if (!this.f9148m0) {
                this.f9130H.r(SentryLevel.DEBUG, "Profiler was not started due to sampling decision.", new Object[0]);
                autoClosableReentrantLock.close();
                return;
            }
            int i6 = AbstractC1116h.f9127a[profileLifecycle.ordinal()];
            if (i6 != 1) {
                if (i6 == 2 && this.f9138b0) {
                    this.f9130H.r(SentryLevel.DEBUG, "Profiler is already running.", new Object[0]);
                    autoClosableReentrantLock.close();
                    return;
                }
            } else {
                if (this.f9149n0 < 0) {
                    this.f9149n0 = 0;
                }
                this.f9149n0++;
            }
            if (!this.f9138b0) {
                this.f9130H.r(SentryLevel.DEBUG, "Started Profiler.", new Object[0]);
                g();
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
        this.f9146k0 = true;
    }

    @Override // io.sentry.IContinuousProfiler
    public final void close(boolean z3) {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9150o0;
        autoClosableReentrantLock.a();
        try {
            this.f9149n0 = 0;
            this.f9147l0 = true;
            if (z3) {
                h(false);
                this.f9144i0.set(true);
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
    public final io.sentry.profiling.c d(SentryId sentryId, P0 p02, P0 p03) {
        return io.sentry.profiling.c.UNKNOWN;
    }

    @Override // io.sentry.IContinuousProfiler
    public final SentryId e() {
        return this.f9143g0;
    }

    public final void f() {
        IScopes iScopes = this.f9139c0;
        if ((iScopes == null || iScopes == C1161j0.f9956b) && Sentry.getCurrentScopes() != C1161j0.f9956b) {
            this.f9139c0 = Sentry.getCurrentScopes();
            this.f9141e0 = Sentry.getCurrentScopes().getOptions().getCompositePerformanceCollector();
            RateLimiter rateLimiter = this.f9139c0.getRateLimiter();
            if (rateLimiter != null) {
                rateLimiter.f10342Q.add(this);
            }
        }
    }

    public final void g() {
        f();
        this.f9134X.getClass();
        boolean z3 = this.f9135Y;
        ILogger iLogger = this.f9130H;
        if (!z3) {
            this.f9135Y = true;
            String str = this.f9131L;
            if (str == null) {
                iLogger.r(SentryLevel.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
            } else {
                int i6 = this.f9132M;
                if (i6 <= 0) {
                    iLogger.r(SentryLevel.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i6));
                } else {
                    this.f9137a0 = new C1134w(str, ((int) TimeUnit.SECONDS.toMicros(1L)) / i6, this.f9136Z, null, this.f9130H);
                }
            }
        }
        if (this.f9137a0 != null) {
            IScopes iScopes = this.f9139c0;
            if (iScopes != null) {
                RateLimiter rateLimiter = iScopes.getRateLimiter();
                if (rateLimiter != null && (rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.ProfileChunkUi))) {
                    iLogger.r(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
                    h(false);
                    return;
                } else {
                    if (this.f9139c0.getOptions().getConnectionStatusProvider().i() == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                        iLogger.r(SentryLevel.WARNING, "Device is offline. Stopping profiler.", new Object[0]);
                        h(false);
                        return;
                    }
                    this.f9145j0 = this.f9139c0.getOptions().getDateProvider().a();
                }
            } else {
                this.f9145j0 = new n1();
            }
            if (this.f9137a0.c() == null) {
                return;
            }
            this.f9138b0 = true;
            SentryId sentryId = this.f9143g0;
            SentryId sentryId2 = SentryId.EMPTY_ID;
            if (sentryId.equals(sentryId2)) {
                this.f9143g0 = new SentryId();
            }
            if (this.h0.equals(sentryId2)) {
                this.h0 = new SentryId();
            }
            CompositePerformanceCollector compositePerformanceCollector = this.f9141e0;
            if (compositePerformanceCollector != null) {
                compositePerformanceCollector.c(this.h0.toString());
            }
            try {
                this.f9140d0 = ((ISentryExecutorService) this.f9133Q.f()).b(new androidx.lifecycle.G(10, this), 60000L);
            } catch (RejectedExecutionException e5) {
                iLogger.E(SentryLevel.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", e5);
                this.f9147l0 = true;
            }
        }
    }

    public final void h(boolean z3) {
        List list;
        f();
        AutoClosableReentrantLock autoClosableReentrantLock = this.f9150o0;
        autoClosableReentrantLock.a();
        try {
            Future future = this.f9140d0;
            if (future != null) {
                future.cancel(true);
            }
            if (this.f9137a0 != null && this.f9138b0) {
                this.f9134X.getClass();
                CompositePerformanceCollector compositePerformanceCollector = this.f9141e0;
                if (compositePerformanceCollector != null) {
                    list = compositePerformanceCollector.f(this.h0.toString());
                } else {
                    list = null;
                }
                C1132u a6 = this.f9137a0.a(list, false);
                ILogger iLogger = this.f9130H;
                if (a6 == null) {
                    iLogger.r(SentryLevel.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", new Object[0]);
                } else {
                    AutoClosableReentrantLock autoClosableReentrantLock2 = this.f9151p0;
                    autoClosableReentrantLock2.a();
                    try {
                        this.f9142f0.add(new C1190y0(this.f9143g0, this.h0, a6.f9418d, a6.f9417c, this.f9145j0));
                        autoClosableReentrantLock2.close();
                    } finally {
                    }
                }
                this.f9138b0 = false;
                this.h0 = SentryId.EMPTY_ID;
                IScopes iScopes = this.f9139c0;
                if (iScopes != null) {
                    SentryOptions options = iScopes.getOptions();
                    try {
                        options.getExecutorService().submit(new v0(this, options, iScopes, 2));
                    } catch (Throwable th) {
                        options.getLogger().E(SentryLevel.DEBUG, "Failed to send profile chunks.", th);
                    }
                }
                if (z3 && !this.f9147l0) {
                    iLogger.r(SentryLevel.DEBUG, "Profile chunk finished. Starting a new one.", new Object[0]);
                    g();
                } else {
                    this.f9143g0 = SentryId.EMPTY_ID;
                    iLogger.r(SentryLevel.DEBUG, "Profile chunk finished.", new Object[0]);
                }
                autoClosableReentrantLock.close();
                return;
            }
            SentryId sentryId = SentryId.EMPTY_ID;
            this.f9143g0 = sentryId;
            this.h0 = sentryId;
            autoClosableReentrantLock.close();
        } finally {
        }
    }

    @Override // io.sentry.transport.m
    public final void onRateLimitChanged(RateLimiter rateLimiter) {
        if (!rateLimiter.b(DataCategory.All) && !rateLimiter.b(DataCategory.ProfileChunkUi)) {
            return;
        }
        this.f9130H.r(SentryLevel.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
        h(false);
    }
}
