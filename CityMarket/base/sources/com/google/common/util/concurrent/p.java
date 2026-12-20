package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ForwardingFluentFuture.java */
/* JADX INFO: loaded from: classes.dex */
public final class p<V> extends o<V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ListenableFuture<V> f21078i;

    public p(ListenableFuture<V> listenableFuture) {
        listenableFuture.getClass();
        this.f21078i = listenableFuture;
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b, com.google.common.util.concurrent.ListenableFuture
    public final void c(Runnable runnable, Executor executor) {
        this.f21078i.c(runnable, executor);
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b, java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return this.f21078i.cancel(z10);
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b, java.util.concurrent.Future
    public final V get() {
        return this.f21078i.get();
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b, java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) {
        return this.f21078i.get(j10, timeUnit);
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f21078i.isCancelled();
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b, java.util.concurrent.Future
    public final boolean isDone() {
        return this.f21078i.isDone();
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final String toString() {
        return this.f21078i.toString();
    }
}
