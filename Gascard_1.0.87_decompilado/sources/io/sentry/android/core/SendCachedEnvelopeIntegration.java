package io.sentry.android.core;

import io.sentry.IConnectionStatusProvider;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.util.LazyEvaluator;
import java.io.Closeable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class SendCachedEnvelopeIntegration implements Integration, io.sentry.E, Closeable {

    /* renamed from: H, reason: collision with root package name */
    public final io.sentry.I0 f8973H;

    /* renamed from: L, reason: collision with root package name */
    public final LazyEvaluator f8974L;

    /* renamed from: Q, reason: collision with root package name */
    public IConnectionStatusProvider f8976Q;

    /* renamed from: X, reason: collision with root package name */
    public IScopes f8977X;

    /* renamed from: Y, reason: collision with root package name */
    public SentryAndroidOptions f8978Y;

    /* renamed from: Z, reason: collision with root package name */
    public U1.B f8979Z;

    /* renamed from: M, reason: collision with root package name */
    public final AtomicBoolean f8975M = new AtomicBoolean(false);

    /* renamed from: a0, reason: collision with root package name */
    public final AtomicBoolean f8980a0 = new AtomicBoolean(false);

    /* renamed from: b0, reason: collision with root package name */
    public final AtomicBoolean f8981b0 = new AtomicBoolean(false);

    /* renamed from: c0, reason: collision with root package name */
    public final AutoClosableReentrantLock f8982c0 = new Object();

    /* JADX WARN: Type inference failed for: r0v3, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public SendCachedEnvelopeIntegration(io.sentry.I0 i02, LazyEvaluator lazyEvaluator) {
        this.f8973H = i02;
        this.f8974L = lazyEvaluator;
    }

    public final void a(IScopes iScopes, SentryAndroidOptions sentryAndroidOptions) {
        try {
            AutoClosableReentrantLock autoClosableReentrantLock = this.f8982c0;
            autoClosableReentrantLock.a();
            try {
                Future submit = sentryAndroidOptions.getExecutorService().submit(new v0(this, sentryAndroidOptions, iScopes, 0));
                if (((Boolean) this.f8974L.a()).booleanValue() && this.f8975M.compareAndSet(false, true)) {
                    sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Startup Crash marker exists, blocking flush.", new Object[0]);
                    try {
                        submit.get(sentryAndroidOptions.getStartupCrashFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
                    } catch (TimeoutException unused) {
                        sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "Synchronous send timed out, continuing in the background.", new Object[0]);
                    }
                }
                sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "SendCachedEnvelopeIntegration installed.", new Object[0]);
                autoClosableReentrantLock.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (RejectedExecutionException e5) {
            sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?", e5);
        } catch (Throwable th3) {
            sentryAndroidOptions.getLogger().E(SentryLevel.ERROR, "Failed to call the executor. Cached events will not be sent", th3);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f8981b0.set(true);
        IConnectionStatusProvider iConnectionStatusProvider = this.f8976Q;
        if (iConnectionStatusProvider != null) {
            iConnectionStatusProvider.B(this);
        }
    }

    @Override // io.sentry.E
    public final void onConnectionStatusChanged(IConnectionStatusProvider.ConnectionStatus connectionStatus) {
        SentryAndroidOptions sentryAndroidOptions;
        IScopes iScopes = this.f8977X;
        if (iScopes != null && (sentryAndroidOptions = this.f8978Y) != null && connectionStatus != IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
            a(iScopes, sentryAndroidOptions);
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions;
        io.sentry.util.a.s("Scopes are required", iScopes);
        this.f8977X = iScopes;
        if (sentryOptions instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        } else {
            sentryAndroidOptions = null;
        }
        io.sentry.util.a.s("SentryAndroidOptions is required", sentryAndroidOptions);
        this.f8978Y = sentryAndroidOptions;
        String cacheDirPath = sentryOptions.getCacheDirPath();
        ILogger logger = sentryOptions.getLogger();
        this.f8973H.getClass();
        if (!io.sentry.I0.G(cacheDirPath, logger)) {
            sentryOptions.getLogger().r(SentryLevel.ERROR, "No cache dir path is defined in options.", new Object[0]);
        } else {
            io.sentry.util.a.a("SendCachedEnvelope");
            a(iScopes, this.f8978Y);
        }
    }
}
