package com.google.common.util.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: AbstractTransformFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class g<I, O, F, T> extends o.a<O> implements Runnable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f21055k = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ListenableFuture<? extends I> f21056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F f21057j;

    /* JADX INFO: compiled from: AbstractTransformFuture.java */
    public static final class a<I, O> extends g<I, O, j<? super I, ? extends O>, ListenableFuture<? extends O>> {
        public a(ListenableFuture<? extends I> listenableFuture, j<? super I, ? extends O> jVar) {
            super(listenableFuture, jVar);
        }

        @Override // com.google.common.util.concurrent.g
        public final Object r(Object obj, Object obj2) {
            j jVar = (j) obj;
            ListenableFuture<O> listenableFutureApply = jVar.apply(obj2);
            com.google.common.base.o.h(listenableFutureApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", jVar);
            return listenableFutureApply;
        }

        @Override // com.google.common.util.concurrent.g
        public final void s(Object obj) {
            p((ListenableFuture) obj);
        }
    }

    /* JADX INFO: compiled from: AbstractTransformFuture.java */
    public static final class b<I, O> extends g<I, O, com.google.common.base.g<? super I, ? extends O>, O> {
        public b(ListenableFuture<? extends I> listenableFuture, com.google.common.base.g<? super I, ? extends O> gVar) {
            super(listenableFuture, gVar);
        }

        @Override // com.google.common.util.concurrent.g
        public final Object r(Object obj, Object obj2) {
            return ((com.google.common.base.g) obj).apply(obj2);
        }

        @Override // com.google.common.util.concurrent.g
        public final void s(O o10) {
            n(o10);
        }
    }

    public g(ListenableFuture<? extends I> listenableFuture, F f10) {
        listenableFuture.getClass();
        this.f21056i = listenableFuture;
        f10.getClass();
        this.f21057j = f10;
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final void d() {
        ListenableFuture<? extends I> listenableFuture = this.f21056i;
        if ((listenableFuture != null) & isCancelled()) {
            listenableFuture.cancel(q());
        }
        this.f21056i = null;
        this.f21057j = null;
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final String l() {
        String strK;
        ListenableFuture<? extends I> listenableFuture = this.f21056i;
        F f10 = this.f21057j;
        String strL = super.l();
        if (listenableFuture != null) {
            String strValueOf = String.valueOf(listenableFuture);
            strK = androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 16, "inputFuture=[", strValueOf, "], ");
        } else {
            strK = "";
        }
        if (f10 == null) {
            if (strL == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(strK);
            return strL.length() != 0 ? strValueOf2.concat(strL) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(f10);
        StringBuilder sb2 = new StringBuilder(strValueOf3.length() + p183l7.i.e(11, strK));
        sb2.append(strK);
        sb2.append("function=[");
        sb2.append(strValueOf3);
        sb2.append("]");
        return sb2.toString();
    }

    public abstract T r(F f10, I i10);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture<? extends I> listenableFuture = this.f21056i;
        F f10 = this.f21057j;
        if (((this.f21026a instanceof AbstractC2403b.c) | (listenableFuture == null)) || (f10 == null)) {
            return;
        }
        this.f21056i = null;
        if (listenableFuture.isCancelled()) {
            p(listenableFuture);
            return;
        }
        try {
            try {
                Object objR = r(f10, t.b(listenableFuture));
                this.f21057j = null;
                s(objR);
            } catch (Throwable th) {
                try {
                    o(th);
                } finally {
                    this.f21057j = null;
                }
            }
        } catch (Error e10) {
            o(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e11) {
            o(e11);
        } catch (ExecutionException e12) {
            o(e12.getCause());
        }
    }

    public abstract void s(T t10);
}
