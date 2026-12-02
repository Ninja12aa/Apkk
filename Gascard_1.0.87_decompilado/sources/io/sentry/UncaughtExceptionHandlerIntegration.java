package io.sentry;

import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.Closeable;
import java.lang.Thread;
import java.util.HashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class UncaughtExceptionHandlerIntegration implements Integration, Thread.UncaughtExceptionHandler, Closeable {

    /* renamed from: X, reason: collision with root package name */
    public static final AutoClosableReentrantLock f8768X = new Object();

    /* renamed from: H, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f8769H;

    /* renamed from: L, reason: collision with root package name */
    public IScopes f8770L;

    /* renamed from: M, reason: collision with root package name */
    public SentryOptions f8771M;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f8772Q = false;

    public final void a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, HashSet hashSet) {
        if (uncaughtExceptionHandler == null) {
            SentryOptions sentryOptions = this.f8771M;
            if (sentryOptions != null) {
                sentryOptions.getLogger().r(SentryLevel.DEBUG, "Found no UncaughtExceptionHandler to remove.", new Object[0]);
                return;
            }
            return;
        }
        if (!hashSet.add(uncaughtExceptionHandler)) {
            SentryOptions sentryOptions2 = this.f8771M;
            if (sentryOptions2 != null) {
                sentryOptions2.getLogger().r(SentryLevel.WARNING, "Cycle detected in UncaughtExceptionHandler chain while removing handler.", new Object[0]);
                return;
            }
            return;
        }
        if (uncaughtExceptionHandler instanceof UncaughtExceptionHandlerIntegration) {
            UncaughtExceptionHandlerIntegration uncaughtExceptionHandlerIntegration = (UncaughtExceptionHandlerIntegration) uncaughtExceptionHandler;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandlerIntegration.f8769H;
            if (this == uncaughtExceptionHandler2) {
                uncaughtExceptionHandlerIntegration.f8769H = this.f8769H;
                SentryOptions sentryOptions3 = this.f8771M;
                if (sentryOptions3 != null) {
                    sentryOptions3.getLogger().r(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
                    return;
                }
                return;
            }
            a(uncaughtExceptionHandler2, hashSet);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AutoClosableReentrantLock autoClosableReentrantLock = f8768X;
        autoClosableReentrantLock.a();
        try {
            if (this == Thread.getDefaultUncaughtExceptionHandler()) {
                Thread.setDefaultUncaughtExceptionHandler(this.f8769H);
                SentryOptions sentryOptions = this.f8771M;
                if (sentryOptions != null) {
                    sentryOptions.getLogger().r(SentryLevel.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
                }
            } else {
                a(Thread.getDefaultUncaughtExceptionHandler(), new HashSet());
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

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        if (this.f8772Q) {
            sentryOptions.getLogger().r(SentryLevel.ERROR, "Attempt to register a UncaughtExceptionHandlerIntegration twice.", new Object[0]);
            return;
        }
        this.f8772Q = true;
        io.sentry.util.a.s("Scopes are required", iScopes);
        this.f8770L = iScopes;
        this.f8771M = sentryOptions;
        ILogger logger = sentryOptions.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.r(sentryLevel, "UncaughtExceptionHandlerIntegration enabled: %s", Boolean.valueOf(this.f8771M.isEnableUncaughtExceptionHandler()));
        if (this.f8771M.isEnableUncaughtExceptionHandler()) {
            AutoClosableReentrantLock autoClosableReentrantLock = f8768X;
            autoClosableReentrantLock.a();
            try {
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                if (defaultUncaughtExceptionHandler != null) {
                    this.f8771M.getLogger().r(sentryLevel, "default UncaughtExceptionHandler class='" + defaultUncaughtExceptionHandler.getClass().getName() + "'", new Object[0]);
                    if (defaultUncaughtExceptionHandler instanceof UncaughtExceptionHandlerIntegration) {
                        UncaughtExceptionHandlerIntegration uncaughtExceptionHandlerIntegration = (UncaughtExceptionHandlerIntegration) defaultUncaughtExceptionHandler;
                        if (uncaughtExceptionHandlerIntegration.f8770L != null && iScopes.getGlobalScope() == uncaughtExceptionHandlerIntegration.f8770L.getGlobalScope()) {
                            this.f8769H = uncaughtExceptionHandlerIntegration.f8769H;
                        } else {
                            this.f8769H = defaultUncaughtExceptionHandler;
                        }
                    } else {
                        this.f8769H = defaultUncaughtExceptionHandler;
                    }
                }
                Thread.setDefaultUncaughtExceptionHandler(this);
                autoClosableReentrantLock.close();
                this.f8771M.getLogger().r(sentryLevel, "UncaughtExceptionHandlerIntegration installed.", new Object[0]);
                io.sentry.util.a.a("UncaughtExceptionHandler");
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

    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, io.sentry.protocol.k] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        SentryOptions sentryOptions = this.f8771M;
        if (sentryOptions != null && this.f8770L != null) {
            sentryOptions.getLogger().r(SentryLevel.INFO, "Uncaught exception received.", new Object[0]);
            try {
                C1 c12 = new C1(this.f8771M.getFlushTimeoutMillis(), this.f8771M.getLogger());
                ?? obj = new Object();
                obj.f10131Q = Boolean.FALSE;
                obj.f10128H = "UncaughtExceptionHandler";
                SentryEvent sentryEvent = new SentryEvent(new io.sentry.exception.a(obj, th, thread, false));
                sentryEvent.setLevel(SentryLevel.FATAL);
                if (this.f8770L.getTransaction() == null && sentryEvent.getEventId() != null) {
                    c12.f(sentryEvent.getEventId());
                }
                Hint f2 = io.sentry.util.a.f(c12);
                boolean equals = this.f8770L.captureEvent(sentryEvent, f2).equals(SentryId.EMPTY_ID);
                io.sentry.hints.e eVar = (io.sentry.hints.e) f2.getAs("sentry:eventDropReason", io.sentry.hints.e.class);
                if ((!equals || io.sentry.hints.e.MULTITHREADED_DEDUPLICATION.equals(eVar)) && !c12.c()) {
                    this.f8771M.getLogger().r(SentryLevel.WARNING, "Timed out waiting to flush event to disk before crashing. Event: %s", sentryEvent.getEventId());
                }
            } catch (Throwable th2) {
                this.f8771M.getLogger().E(SentryLevel.ERROR, "Error sending uncaught exception to Sentry.", th2);
            }
            if (this.f8769H != null) {
                this.f8771M.getLogger().r(SentryLevel.INFO, "Invoking inner uncaught exception handler.", new Object[0]);
                this.f8769H.uncaughtException(thread, th);
            } else if (this.f8771M.isPrintUncaughtStackTrace()) {
                th.printStackTrace();
            }
        }
    }
}
