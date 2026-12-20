package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC2395t;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes.dex */
public final class t extends w {

    /* JADX INFO: compiled from: Futures.java */
    public static final class a<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f21081a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AbstractC2395t<ListenableFuture<? extends V>> f21082b;

        private a(boolean z10, AbstractC2395t<ListenableFuture<? extends V>> abstractC2395t) {
            this.f21081a = z10;
            this.f21082b = abstractC2395t;
        }

        public /* synthetic */ a(boolean z10, AbstractC2395t abstractC2395t, s sVar) {
            this(z10, abstractC2395t);
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    public static final class b<V> extends AbstractC2403b.j<V> implements Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public ListenableFuture<V> f21083h;

        public b(ListenableFuture<V> listenableFuture) {
            this.f21083h = listenableFuture;
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b
        public final void d() {
            this.f21083h = null;
        }

        @Override // com.google.common.util.concurrent.AbstractC2403b
        public final String l() {
            ListenableFuture<V> listenableFuture = this.f21083h;
            if (listenableFuture == null) {
                return null;
            }
            String strValueOf = String.valueOf(listenableFuture);
            return androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 11, "delegate=[", strValueOf, "]");
        }

        @Override // java.lang.Runnable
        public final void run() {
            ListenableFuture<V> listenableFuture = this.f21083h;
            if (listenableFuture != null) {
                p(listenableFuture);
            }
        }
    }

    private t() {
    }

    public static AbstractRunnableC2402a.C0241a a(ListenableFuture listenableFuture, Class cls, j jVar, Executor executor) {
        int i10 = AbstractRunnableC2402a.f21018l;
        AbstractRunnableC2402a.C0241a c0241a = new AbstractRunnableC2402a.C0241a(listenableFuture, cls, jVar);
        listenableFuture.c(c0241a, C.b(executor, c0241a));
        return c0241a;
    }

    public static <V> V b(Future<V> future) {
        com.google.common.base.o.l(future, future.isDone(), "Future was expected to be done: %s");
        return (V) F.a(future);
    }

    public static x c(Object obj) {
        return obj == null ? x.f21085b : new x(obj);
    }

    public static <V> ListenableFuture<V> d(ListenableFuture<V> listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        b bVar = new b(listenableFuture);
        listenableFuture.c(bVar, DirectExecutor.INSTANCE);
        return bVar;
    }

    public static g.b e(ListenableFuture listenableFuture, com.google.common.base.g gVar, Executor executor) {
        int i10 = g.f21055k;
        gVar.getClass();
        g.b bVar = new g.b(listenableFuture, gVar);
        listenableFuture.c(bVar, C.b(executor, bVar));
        return bVar;
    }

    public static g.a f(ListenableFuture listenableFuture, j jVar, Executor executor) {
        int i10 = g.f21055k;
        executor.getClass();
        g.a aVar = new g.a(listenableFuture, jVar);
        listenableFuture.c(aVar, C.b(executor, aVar));
        return aVar;
    }
}
