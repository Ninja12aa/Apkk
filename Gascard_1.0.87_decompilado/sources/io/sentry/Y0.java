package io.sentry;

import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Y0 implements ISentryExecutorService {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f8806a;

    /* renamed from: b, reason: collision with root package name */
    public final AutoClosableReentrantLock f8807b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryOptions f8808c;

    /* JADX WARN: Type inference failed for: r0v0, types: [io.sentry.util.AutoClosableReentrantLock, java.lang.Object] */
    public Y0(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, SentryOptions sentryOptions) {
        this.f8807b = new Object();
        this.f8806a = scheduledThreadPoolExecutor;
        this.f8808c = sentryOptions;
    }

    @Override // io.sentry.ISentryExecutorService
    public final void a(long j) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f8806a;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8807b;
        autoClosableReentrantLock.a();
        try {
            if (!scheduledThreadPoolExecutor.isShutdown()) {
                scheduledThreadPoolExecutor.shutdown();
                try {
                    if (!scheduledThreadPoolExecutor.awaitTermination(j, TimeUnit.MILLISECONDS)) {
                        scheduledThreadPoolExecutor.shutdownNow();
                    }
                } catch (InterruptedException unused) {
                    scheduledThreadPoolExecutor.shutdownNow();
                    Thread.currentThread().interrupt();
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

    @Override // io.sentry.ISentryExecutorService
    public final Future b(Runnable runnable, long j) {
        return this.f8806a.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    @Override // io.sentry.ISentryExecutorService
    public final boolean isClosed() {
        AutoClosableReentrantLock autoClosableReentrantLock = this.f8807b;
        autoClosableReentrantLock.a();
        try {
            boolean isShutdown = this.f8806a.isShutdown();
            autoClosableReentrantLock.close();
            return isShutdown;
        } catch (Throwable th) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // io.sentry.ISentryExecutorService
    public final Future submit(Runnable runnable) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f8806a;
        if (scheduledThreadPoolExecutor.getQueue().size() >= 271) {
            scheduledThreadPoolExecutor.purge();
        }
        if (scheduledThreadPoolExecutor.getQueue().size() < 271) {
            return scheduledThreadPoolExecutor.submit(runnable);
        }
        SentryOptions sentryOptions = this.f8808c;
        if (sentryOptions != null) {
            sentryOptions.getLogger().r(SentryLevel.WARNING, "Task " + runnable + " rejected from " + scheduledThreadPoolExecutor, new Object[0]);
        }
        return new Object();
    }

    public Y0(SentryOptions sentryOptions) {
        this(new ScheduledThreadPoolExecutor(1, new U4.a(2)), sentryOptions);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Y0(SentryOptions sentryOptions, int i6) {
        this(sentryOptions);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f8806a.setRemoveOnCancelPolicy(true);
        this.f8806a.setKeepAliveTime(30L, timeUnit);
        this.f8806a.allowCoreThreadTimeOut(true);
        this.f8806a.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
    }

    public Y0() {
        this(new ScheduledThreadPoolExecutor(1, new U4.a(2)), (SentryOptions) null);
    }
}
