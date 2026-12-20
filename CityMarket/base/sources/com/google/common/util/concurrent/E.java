package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: TrustedListenableFutureTask.java */
/* JADX INFO: loaded from: classes.dex */
public class E<V> extends o.a<V> implements RunnableFuture<V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile y<?> f20992i;

    /* JADX INFO: compiled from: TrustedListenableFutureTask.java */
    public final class a extends y<ListenableFuture<V>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final i<V> f20993c;

        public a(i<V> iVar) {
            iVar.getClass();
            this.f20993c = iVar;
        }

        @Override // com.google.common.util.concurrent.y
        public final void a(Throwable th) {
            E.this.o(th);
        }

        @Override // com.google.common.util.concurrent.y
        public final void b(Object obj) {
            E.this.p((ListenableFuture) obj);
        }

        @Override // com.google.common.util.concurrent.y
        public final boolean d() {
            return E.this.isDone();
        }

        @Override // com.google.common.util.concurrent.y
        public final Object e() {
            i<V> iVar = this.f20993c;
            ListenableFuture<V> listenableFutureCall = iVar.call();
            com.google.common.base.o.h(listenableFutureCall, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", iVar);
            return listenableFutureCall;
        }

        @Override // com.google.common.util.concurrent.y
        public final String f() {
            return this.f20993c.toString();
        }
    }

    /* JADX INFO: compiled from: TrustedListenableFutureTask.java */
    public final class b extends y<V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Callable<V> f20995c;

        public b(Callable<V> callable) {
            callable.getClass();
            this.f20995c = callable;
        }

        @Override // com.google.common.util.concurrent.y
        public final void a(Throwable th) {
            E.this.o(th);
        }

        @Override // com.google.common.util.concurrent.y
        public final void b(V v10) {
            E.this.n(v10);
        }

        @Override // com.google.common.util.concurrent.y
        public final boolean d() {
            return E.this.isDone();
        }

        @Override // com.google.common.util.concurrent.y
        public final V e() {
            return this.f20995c.call();
        }

        @Override // com.google.common.util.concurrent.y
        public final String f() {
            return this.f20995c.toString();
        }
    }

    public E(i<V> iVar) {
        this.f20992i = new a(iVar);
    }

    public E(Callable<V> callable) {
        this.f20992i = new b(callable);
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final void d() {
        y<?> yVar;
        if (q() && (yVar = this.f20992i) != null) {
            yVar.c();
        }
        this.f20992i = null;
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final String l() {
        y<?> yVar = this.f20992i;
        if (yVar == null) {
            return super.l();
        }
        String strValueOf = String.valueOf(yVar);
        return androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 7, "task=[", strValueOf, "]");
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        y<?> yVar = this.f20992i;
        if (yVar != null) {
            yVar.run();
        }
        this.f20992i = null;
    }
}
