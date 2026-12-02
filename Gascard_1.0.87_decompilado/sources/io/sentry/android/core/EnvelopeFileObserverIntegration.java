package io.sentry.android.core;

import io.sentry.C1184v0;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.io.File;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class EnvelopeFileObserverIntegration implements Integration, Closeable {

    /* renamed from: H, reason: collision with root package name */
    public Y f8891H;

    /* renamed from: L, reason: collision with root package name */
    public ILogger f8892L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f8893M = false;

    /* renamed from: Q, reason: collision with root package name */
    public final AutoClosableReentrantLock f8894Q = new Object();

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class OutboxEnvelopeFileObserverIntegration extends EnvelopeFileObserverIntegration {
        private OutboxEnvelopeFileObserverIntegration() {
        }

        public /* synthetic */ OutboxEnvelopeFileObserverIntegration(int i6) {
            this();
        }
    }

    public final void a(IScopes iScopes, SentryOptions sentryOptions, String str) {
        if (!io.sentry.util.a.e(new File(str))) {
            sentryOptions.getLogger().r(SentryLevel.ERROR, "Failed to create outbox dir %s", str);
        }
        Y y2 = new Y(str, new C1184v0(iScopes, sentryOptions.getEnvelopeReader(), sentryOptions.getSerializer(), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis(), sentryOptions.getMaxQueueSize()), sentryOptions.getLogger(), sentryOptions.getFlushTimeoutMillis());
        this.f8891H = y2;
        try {
            y2.startWatching();
            sentryOptions.getLogger().r(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration installed.", new Object[0]);
            io.sentry.util.a.a("EnvelopeFileObserver");
        } catch (Throwable th) {
            sentryOptions.getLogger().E(SentryLevel.ERROR, "Failed to initialize EnvelopeFileObserverIntegration.", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8894Q;
        autoClosableReentrantLock.a();
        try {
            this.f8893M = true;
            autoClosableReentrantLock.close();
            Y y2 = this.f8891H;
            if (y2 != null) {
                y2.stopWatching();
                ILogger iLogger = this.f8892L;
                if (iLogger != null) {
                    iLogger.r(SentryLevel.DEBUG, "EnvelopeFileObserverIntegration removed.", new Object[0]);
                }
            }
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        EnvelopeFileObserverIntegration envelopeFileObserverIntegration;
        io.sentry.util.a.s("Scopes are required", iScopes);
        this.f8892L = sentryOptions.getLogger();
        String outboxPath = sentryOptions.getOutboxPath();
        if (outboxPath == null) {
            this.f8892L.r(SentryLevel.WARNING, "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.", new Object[0]);
            return;
        }
        this.f8892L.r(SentryLevel.DEBUG, "Registering EnvelopeFileObserverIntegration for path: %s", outboxPath);
        try {
            envelopeFileObserverIntegration = this;
            try {
                sentryOptions.getExecutorService().submit(new E1.i(envelopeFileObserverIntegration, iScopes, sentryOptions, outboxPath, 4));
            } catch (Throwable th) {
                th = th;
                envelopeFileObserverIntegration.f8892L.E(SentryLevel.DEBUG, "Failed to start EnvelopeFileObserverIntegration on executor thread.", th);
            }
        } catch (Throwable th2) {
            th = th2;
            envelopeFileObserverIntegration = this;
        }
    }
}
