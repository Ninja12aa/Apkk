package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC2394s;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: CombinedFuture.java */
/* JADX INFO: loaded from: classes.dex */
public final class l<V> extends AggregateFuture<Object, V> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public l<V>.c<?> f21064p;

    /* JADX INFO: compiled from: CombinedFuture.java */
    public final class a extends l<V>.c<ListenableFuture<V>> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final i<V> f21065e;

        public a(i<V> iVar, Executor executor) {
            super(executor);
            iVar.getClass();
            this.f21065e = iVar;
        }

        @Override // com.google.common.util.concurrent.y
        public final Object e() {
            i<V> iVar = this.f21065e;
            ListenableFuture<V> listenableFutureCall = iVar.call();
            com.google.common.base.o.h(listenableFutureCall, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", iVar);
            return listenableFutureCall;
        }

        @Override // com.google.common.util.concurrent.y
        public final String f() {
            return this.f21065e.toString();
        }

        @Override // com.google.common.util.concurrent.l.c
        public final void h(Object obj) {
            l.this.p((ListenableFuture) obj);
        }
    }

    /* JADX INFO: compiled from: CombinedFuture.java */
    public final class b extends l<V>.c<V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Callable<V> f21067e;

        public b(Callable<V> callable, Executor executor) {
            super(executor);
            callable.getClass();
            this.f21067e = callable;
        }

        @Override // com.google.common.util.concurrent.y
        public final V e() {
            return this.f21067e.call();
        }

        @Override // com.google.common.util.concurrent.y
        public final String f() {
            return this.f21067e.toString();
        }

        @Override // com.google.common.util.concurrent.l.c
        public final void h(V v10) {
            l.this.n(v10);
        }
    }

    /* JADX INFO: compiled from: CombinedFuture.java */
    public abstract class c<T> extends y<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Executor f21069c;

        public c(Executor executor) {
            executor.getClass();
            this.f21069c = executor;
        }

        @Override // com.google.common.util.concurrent.y
        public final void a(Throwable th) {
            l lVar = l.this;
            lVar.f21064p = null;
            if (th instanceof ExecutionException) {
                lVar.o(((ExecutionException) th).getCause());
            } else if (th instanceof CancellationException) {
                lVar.cancel(false);
            } else {
                lVar.o(th);
            }
        }

        @Override // com.google.common.util.concurrent.y
        public final void b(T t10) {
            l.this.f21064p = null;
            h(t10);
        }

        @Override // com.google.common.util.concurrent.y
        public final boolean d() {
            return l.this.isDone();
        }

        public abstract void h(T t10);
    }

    public l(AbstractC2394s<? extends ListenableFuture<?>> abstractC2394s, boolean z10, Executor executor, i<V> iVar) {
        super(abstractC2394s, z10, false);
        this.f21064p = new a(iVar, executor);
        u();
    }

    public l(AbstractC2394s<? extends ListenableFuture<?>> abstractC2394s, boolean z10, Executor executor, Callable<V> callable) {
        super(abstractC2394s, z10, false);
        this.f21064p = new b(callable, executor);
        u();
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final void k() {
        l<V>.c<?> cVar = this.f21064p;
        if (cVar != null) {
            cVar.c();
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    public final void s() {
        l<V>.c<?> cVar = this.f21064p;
        if (cVar != null) {
            try {
                cVar.f21069c.execute(cVar);
            } catch (RejectedExecutionException e10) {
                l.this.o(e10);
            }
        }
    }

    @Override // com.google.common.util.concurrent.AggregateFuture
    public final void v(AggregateFuture.ReleaseResourcesReason releaseResourcesReason) {
        super.v(releaseResourcesReason);
        if (releaseResourcesReason == AggregateFuture.ReleaseResourcesReason.OUTPUT_FUTURE_DONE) {
            this.f21064p = null;
        }
    }
}
