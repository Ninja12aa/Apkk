package io.sentry;

import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class SentryExecutorService implements ISentryExecutorService {
    private static final int MAX_QUEUE_SIZE = 271;
    static final long TIMER_KEEP_ALIVE_SECONDS = 30;
    private final ScheduledThreadPoolExecutor executorService;
    private final AutoClosableReentrantLock lock;
    private final SentryOptions options;

    SentryExecutorService(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, SentryOptions sentryOptions) {
        this.lock = new AutoClosableReentrantLock();
        this.executorService = scheduledThreadPoolExecutor;
        this.options = sentryOptions;
    }

    public SentryExecutorService(SentryOptions sentryOptions) {
        this(new ScheduledThreadPoolExecutor(1, new SentryExecutorServiceThreadFactory()), sentryOptions);
    }

    SentryExecutorService(SentryOptions sentryOptions, boolean z, long j, TimeUnit timeUnit) {
        this(sentryOptions);
        this.executorService.setRemoveOnCancelPolicy(z);
        this.executorService.setKeepAliveTime(j, timeUnit);
        this.executorService.allowCoreThreadTimeOut(true);
        this.executorService.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
    }

    public SentryExecutorService() {
        this(new ScheduledThreadPoolExecutor(1, new SentryExecutorServiceThreadFactory()), null);
    }

    private boolean isQueueAvailable() {
        if (this.executorService.getQueue().size() >= MAX_QUEUE_SIZE) {
            this.executorService.purge();
        }
        return this.executorService.getQueue().size() < MAX_QUEUE_SIZE;
    }

    @Override // io.sentry.ISentryExecutorService
    public Future<?> submit(Runnable runnable) throws RejectedExecutionException {
        if (isQueueAvailable()) {
            return this.executorService.submit(runnable);
        }
        SentryOptions sentryOptions = this.options;
        if (sentryOptions != null) {
            sentryOptions.getLogger().log(SentryLevel.WARNING, "Task " + runnable + " rejected from " + this.executorService, new Object[0]);
        }
        return new CancelledFuture();
    }

    @Override // io.sentry.ISentryExecutorService
    public <T> Future<T> submit(Callable<T> callable) throws RejectedExecutionException {
        if (isQueueAvailable()) {
            return this.executorService.submit(callable);
        }
        SentryOptions sentryOptions = this.options;
        if (sentryOptions != null) {
            sentryOptions.getLogger().log(SentryLevel.WARNING, "Task " + callable + " rejected from " + this.executorService, new Object[0]);
        }
        return new CancelledFuture();
    }

    @Override // io.sentry.ISentryExecutorService
    public Future<?> schedule(Runnable runnable, long j) throws RejectedExecutionException {
        return this.executorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
    }

    @Override // io.sentry.ISentryExecutorService
    public void close(long j) {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            if (!this.executorService.isShutdown()) {
                this.executorService.shutdown();
                try {
                    if (!this.executorService.awaitTermination(j, TimeUnit.MILLISECONDS)) {
                        this.executorService.shutdownNow();
                    }
                } catch (InterruptedException unused) {
                    this.executorService.shutdownNow();
                    Thread.currentThread().interrupt();
                }
            }
            if (acquire != null) {
                acquire.close();
            }
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.ISentryExecutorService
    public boolean isClosed() {
        ISentryLifecycleToken acquire = this.lock.acquire();
        try {
            boolean isShutdown = this.executorService.isShutdown();
            if (acquire != null) {
                acquire.close();
            }
            return isShutdown;
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static boolean isSentryExecutorThread() {
        return Thread.currentThread() instanceof SentryExecutorServiceThread;
    }

    private static final class SentryExecutorServiceThreadFactory implements ThreadFactory {
        private int cnt;

        private SentryExecutorServiceThreadFactory() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb = new StringBuilder("SentryExecutorServiceThreadFactory-");
            int i = this.cnt;
            this.cnt = i + 1;
            SentryExecutorServiceThread sentryExecutorServiceThread = new SentryExecutorServiceThread(runnable, sb.append(i).toString());
            sentryExecutorServiceThread.setDaemon(true);
            return sentryExecutorServiceThread;
        }
    }

    private static final class SentryExecutorServiceThread extends Thread {
        SentryExecutorServiceThread(Runnable runnable, String str) {
            super(runnable, str);
        }
    }
}
