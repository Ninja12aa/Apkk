package com.google.common.util.concurrent;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MoreExecutors.java */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: compiled from: MoreExecutors.java */
    public static class a extends AbstractC2407f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ExecutorService f20982a;

        public a(ExecutorService executorService) {
            executorService.getClass();
            this.f20982a = executorService;
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j10, TimeUnit timeUnit) {
            return this.f20982a.awaitTermination(j10, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f20982a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f20982a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f20982a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f20982a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            return this.f20982a.shutdownNow();
        }

        public final String toString() {
            String string = super.toString();
            String strValueOf = String.valueOf(this.f20982a);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + p183l7.i.e(2, string));
            sb2.append(string);
            sb2.append("[");
            sb2.append(strValueOf);
            sb2.append("]");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: MoreExecutors.java */
    public static final class b extends a implements A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ScheduledExecutorService f20983b;

        /* JADX INFO: compiled from: MoreExecutors.java */
        public static final class a<V> extends r.a<V> implements ScheduledFuture, ListenableFuture {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final ScheduledFuture<?> f20984b;

            public a(ListenableFuture<V> listenableFuture, ScheduledFuture<?> scheduledFuture) {
                super(listenableFuture);
                this.f20984b = scheduledFuture;
            }

            @Override // com.google.common.util.concurrent.q, java.util.concurrent.Future
            public final boolean cancel(boolean z10) {
                boolean zCancel = super.cancel(z10);
                if (zCancel) {
                    this.f20984b.cancel(z10);
                }
                return zCancel;
            }

            @Override // java.lang.Comparable
            public final int compareTo(Delayed delayed) {
                return this.f20984b.compareTo(delayed);
            }

            @Override // java.util.concurrent.Delayed
            public final long getDelay(TimeUnit timeUnit) {
                return this.f20984b.getDelay(timeUnit);
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.C$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MoreExecutors.java */
        public static final class RunnableC0240b extends AbstractC2403b.j<Void> implements Runnable {

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final Runnable f20985h;

            public RunnableC0240b(Runnable runnable) {
                runnable.getClass();
                this.f20985h = runnable;
            }

            @Override // com.google.common.util.concurrent.AbstractC2403b
            public final String l() {
                String strValueOf = String.valueOf(this.f20985h);
                return androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 7, "task=[", strValueOf, "]");
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    this.f20985h.run();
                } catch (Throwable th) {
                    o(th);
                    com.google.common.base.B.a(th);
                    throw new RuntimeException(th);
                }
            }
        }

        public b(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            scheduledExecutorService.getClass();
            this.f20983b = scheduledExecutorService;
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final a schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            E e10 = new E(Executors.callable(runnable, null));
            return new a(e10, this.f20983b.schedule(e10, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final a schedule(Callable callable, long j10, TimeUnit timeUnit) {
            E e10 = new E(callable);
            return new a(e10, this.f20983b.schedule(e10, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            RunnableC0240b runnableC0240b = new RunnableC0240b(runnable);
            return new a(runnableC0240b, this.f20983b.scheduleAtFixedRate(runnableC0240b, j10, j11, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            RunnableC0240b runnableC0240b = new RunnableC0240b(runnable);
            return new a(runnableC0240b, this.f20983b.scheduleWithFixedDelay(runnableC0240b, j10, j11, timeUnit));
        }
    }

    private C() {
    }

    public static Executor a() {
        return DirectExecutor.INSTANCE;
    }

    public static Executor b(Executor executor, o.a aVar) {
        executor.getClass();
        return executor == DirectExecutor.INSTANCE ? executor : new B(executor, aVar);
    }
}
