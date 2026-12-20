package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ForwardingListenableFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class r<V> extends q<V> implements ListenableFuture<V> {

    /* JADX INFO: compiled from: ForwardingListenableFuture.java */
    public static abstract class a<V> extends r<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ListenableFuture<V> f21079a;

        public a(ListenableFuture<V> listenableFuture) {
            listenableFuture.getClass();
            this.f21079a = listenableFuture;
        }

        @Override // com.google.common.util.concurrent.r, com.google.common.util.concurrent.q, com.google.common.collect.AbstractC2392p
        public final Object d() {
            return this.f21079a;
        }

        @Override // com.google.common.util.concurrent.r, com.google.common.util.concurrent.q
        /* JADX INFO: renamed from: f */
        public final ListenableFuture d() {
            return this.f21079a;
        }

        @Override // com.google.common.util.concurrent.r
        /* JADX INFO: renamed from: q */
        public final ListenableFuture<V> d() {
            return this.f21079a;
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void c(Runnable runnable, Executor executor) {
        d().c(runnable, executor);
    }

    @Override // com.google.common.util.concurrent.q
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public abstract ListenableFuture<? extends V> d();
}
