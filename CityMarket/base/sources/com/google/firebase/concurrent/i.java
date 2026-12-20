package com.google.firebase.concurrent;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DelegatingScheduledExecutorService.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements ScheduledExecutorService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f21461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f21462b;

    public i(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.f21461a = executorService;
        this.f21462b = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return this.f21461a.awaitTermination(j10, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f21461a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
        return this.f21461a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return this.f21461a.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        return (T) this.f21461a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
        return (T) this.f21461a.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.f21461a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.f21461a.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> schedule(final Runnable runnable, final long j10, final TimeUnit timeUnit) {
        return new j(new j.b() { // from class: com.google.firebase.concurrent.b
            @Override // com.google.firebase.concurrent.j.b
            public final ScheduledFuture a(j.a aVar) {
                i iVar = this.f21433a;
                iVar.getClass();
                return iVar.f21462b.schedule(new Cc.g(4, iVar, runnable, aVar), j10, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final <V> ScheduledFuture<V> schedule(final Callable<V> callable, final long j10, final TimeUnit timeUnit) {
        return new j(new j.b() { // from class: com.google.firebase.concurrent.f
            @Override // com.google.firebase.concurrent.j.b
            public final ScheduledFuture a(final j.a aVar) {
                final i iVar = this.f21450a;
                iVar.getClass();
                final Callable callable2 = callable;
                return iVar.f21462b.schedule(new Callable() { // from class: com.google.firebase.concurrent.h
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        i iVar2 = iVar;
                        iVar2.getClass();
                        int i10 = 29;
                        return iVar2.f21461a.submit(new A3.c(i10, callable2, aVar));
                    }
                }, j10, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleAtFixedRate(final Runnable runnable, final long j10, final long j11, final TimeUnit timeUnit) {
        return new j(new j.b() { // from class: com.google.firebase.concurrent.d
            @Override // com.google.firebase.concurrent.j.b
            public final ScheduledFuture a(j.a aVar) {
                i iVar = this.f21440a;
                iVar.getClass();
                return iVar.f21462b.scheduleAtFixedRate(new g(iVar, runnable, aVar, 0), j10, j11, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final ScheduledFuture<?> scheduleWithFixedDelay(final Runnable runnable, final long j10, final long j11, final TimeUnit timeUnit) {
        return new j(new j.b() { // from class: com.google.firebase.concurrent.e
            @Override // com.google.firebase.concurrent.j.b
            public final ScheduledFuture a(j.a aVar) {
                i iVar = this.f21445a;
                iVar.getClass();
                return iVar.f21462b.scheduleWithFixedDelay(new g(iVar, runnable, aVar, 1), j10, j11, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable runnable) {
        return this.f21461a.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Runnable runnable, T t10) {
        return this.f21461a.submit(runnable, t10);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Callable<T> callable) {
        return this.f21461a.submit(callable);
    }
}
