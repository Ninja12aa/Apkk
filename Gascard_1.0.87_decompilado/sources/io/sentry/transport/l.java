package io.sentry.transport;

import io.sentry.ILogger;
import io.sentry.P0;
import io.sentry.SentryDateProvider;
import io.sentry.SentryLevel;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends ThreadPoolExecutor implements AutoCloseable {

    /* renamed from: H, reason: collision with root package name */
    public final int f10371H;

    /* renamed from: L, reason: collision with root package name */
    public P0 f10372L;

    /* renamed from: M, reason: collision with root package name */
    public final ILogger f10373M;

    /* renamed from: Q, reason: collision with root package name */
    public final SentryDateProvider f10374Q;

    /* renamed from: X, reason: collision with root package name */
    public final io.flutter.plugin.editing.a f10375X;

    public l(int i6, U4.a aVar, a aVar2, ILogger iLogger, SentryDateProvider sentryDateProvider) {
        super(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), aVar, aVar2);
        this.f10372L = null;
        this.f10375X = new io.flutter.plugin.editing.a(6);
        this.f10371H = i6;
        this.f10373M = iLogger;
        this.f10374Q = sentryDateProvider;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        io.flutter.plugin.editing.a aVar = this.f10375X;
        try {
            super.afterExecute(runnable, th);
        } finally {
            n nVar = (n) aVar.f7823L;
            int i6 = n.f10376H;
            nVar.releaseShared(1);
        }
    }

    @Override // java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        boolean isTerminated;
        if (this != ForkJoinPool.commonPool() && !(isTerminated = isTerminated())) {
            shutdown();
            boolean z3 = false;
            while (!isTerminated) {
                try {
                    isTerminated = awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z3) {
                        shutdownNow();
                        z3 = true;
                    }
                }
            }
            if (z3) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.concurrent.Future, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.concurrent.Future, java.lang.Object] */
    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        io.flutter.plugin.editing.a aVar = this.f10375X;
        n nVar = (n) aVar.f7823L;
        n nVar2 = (n) aVar.f7823L;
        int a6 = n.a(nVar);
        int i6 = this.f10371H;
        ILogger iLogger = this.f10373M;
        SentryDateProvider sentryDateProvider = this.f10374Q;
        if (a6 < i6) {
            n.b(nVar2);
            try {
                return super.submit(runnable);
            } catch (RejectedExecutionException e5) {
                nVar2.releaseShared(1);
                this.f10372L = sentryDateProvider.a();
                iLogger.E(SentryLevel.WARNING, "Submit rejected by thread pool executor", e5);
                return new Object();
            }
        }
        this.f10372L = sentryDateProvider.a();
        iLogger.r(SentryLevel.WARNING, "Submit cancelled", new Object[0]);
        return new Object();
    }
}
