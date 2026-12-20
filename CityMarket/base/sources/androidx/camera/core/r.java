package androidx.camera.core;

import O.InterfaceC0968t;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CameraExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class r implements Executor, ScheduledExecutorService {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13936c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13937a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ScheduledThreadPoolExecutor f13938b;

    /* JADX INFO: compiled from: CameraExecutor.java */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f13939a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(new RunnableC1430q(runnable, 0));
            thread.setPriority(7);
            Locale locale = Locale.US;
            thread.setName("CameraX-core_camera_" + this.f13939a.getAndIncrement());
            return thread;
        }
    }

    public r() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, f13936c);
        scheduledThreadPoolExecutor.setKeepAliveTime(0L, TimeUnit.MILLISECONDS);
        scheduledThreadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandlerC1429p());
        this.f13938b = scheduledThreadPoolExecutor;
    }

    public final void a(InterfaceC0968t interfaceC0968t) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        interfaceC0968t.getClass();
        synchronized (this.f13937a) {
            try {
                if (this.f13938b.isShutdown()) {
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, f13936c);
                    scheduledThreadPoolExecutor2.setKeepAliveTime(0L, TimeUnit.MILLISECONDS);
                    scheduledThreadPoolExecutor2.setRejectedExecutionHandler(new RejectedExecutionHandlerC1429p());
                    this.f13938b = scheduledThreadPoolExecutor2;
                }
                scheduledThreadPoolExecutor = this.f13938b;
            } catch (Throwable th) {
                throw th;
            }
        }
        scheduledThreadPoolExecutor.setCorePoolSize(Math.max(1, interfaceC0968t.b().size()));
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j10, TimeUnit timeUnit) {
        boolean zAwaitTermination;
        synchronized (this.f13937a) {
            zAwaitTermination = this.f13938b.awaitTermination(j10, timeUnit);
        }
        return zAwaitTermination;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f13937a) {
            this.f13938b.execute(runnable);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        List<Future<T>> listInvokeAll;
        synchronized (this.f13937a) {
            listInvokeAll = this.f13938b.invokeAll(collection);
        }
        return listInvokeAll;
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        List<Future<T>> listInvokeAll;
        synchronized (this.f13937a) {
            listInvokeAll = this.f13938b.invokeAll(collection, j10, timeUnit);
        }
        return listInvokeAll;
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        T t10;
        synchronized (this.f13937a) {
            t10 = (T) this.f13938b.invokeAny(collection);
        }
        return t10;
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        T t10;
        synchronized (this.f13937a) {
            t10 = (T) this.f13938b.invokeAny(collection, j10, timeUnit);
        }
        return t10;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        boolean zIsShutdown;
        synchronized (this.f13937a) {
            zIsShutdown = this.f13938b.isShutdown();
        }
        return zIsShutdown;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        boolean zIsTerminated;
        synchronized (this.f13937a) {
            zIsTerminated = this.f13938b.isTerminated();
        }
        return zIsTerminated;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        ScheduledFuture<?> scheduledFutureSchedule;
        synchronized (this.f13937a) {
            scheduledFutureSchedule = this.f13938b.schedule(runnable, j10, timeUnit);
        }
        return scheduledFutureSchedule;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final <V> ScheduledFuture<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
        ScheduledFuture<V> scheduledFutureSchedule;
        synchronized (this.f13937a) {
            scheduledFutureSchedule = this.f13938b.schedule(callable, j10, timeUnit);
        }
        return scheduledFutureSchedule;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        ScheduledFuture<?> scheduledFutureScheduleAtFixedRate;
        synchronized (this.f13937a) {
            scheduledFutureScheduleAtFixedRate = this.f13938b.scheduleAtFixedRate(runnable, j10, j11, timeUnit);
        }
        return scheduledFutureScheduleAtFixedRate;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
        synchronized (this.f13937a) {
            scheduledFutureScheduleWithFixedDelay = this.f13938b.scheduleWithFixedDelay(runnable, j10, j11, timeUnit);
        }
        return scheduledFutureScheduleWithFixedDelay;
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        synchronized (this.f13937a) {
            this.f13938b.shutdown();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        List<Runnable> listShutdownNow;
        synchronized (this.f13937a) {
            listShutdownNow = this.f13938b.shutdownNow();
        }
        return listShutdownNow;
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable runnable) {
        Future<?> futureSubmit;
        synchronized (this.f13937a) {
            futureSubmit = this.f13938b.submit(runnable);
        }
        return futureSubmit;
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Runnable runnable, T t10) {
        Future<T> futureSubmit;
        synchronized (this.f13937a) {
            futureSubmit = this.f13938b.submit(runnable, t10);
        }
        return futureSubmit;
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Callable<T> callable) {
        Future<T> futureSubmit;
        synchronized (this.f13937a) {
            futureSubmit = this.f13938b.submit(callable);
        }
        return futureSubmit;
    }
}
