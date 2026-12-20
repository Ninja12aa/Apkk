package com.google.common.util.concurrent;

import java.lang.Throwable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: com.google.common.util.concurrent.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractCatchingFuture.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC2402a<V, X extends Throwable, F, T> extends o.a<V> implements Runnable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f21018l = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ListenableFuture<? extends V> f21019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Class<X> f21020j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public F f21021k;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractCatchingFuture.java */
    public static final class C0241a<V, X extends Throwable> extends AbstractRunnableC2402a<V, X, j<? super X, ? extends V>, ListenableFuture<? extends V>> {
        public C0241a(ListenableFuture<? extends V> listenableFuture, Class<X> cls, j<? super X, ? extends V> jVar) {
            super(listenableFuture, cls, jVar);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC2402a
        public final Object r(Object obj, Throwable th) {
            j jVar = (j) obj;
            ListenableFuture listenableFutureApply = jVar.apply(th);
            com.google.common.base.o.h(listenableFutureApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", jVar);
            return listenableFutureApply;
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC2402a
        public final void s(Object obj) {
            p((ListenableFuture) obj);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$b */
    /* JADX INFO: compiled from: AbstractCatchingFuture.java */
    public static final class b<V, X extends Throwable> extends AbstractRunnableC2402a<V, X, com.google.common.base.g<? super X, ? extends V>, V> {
        public b(ListenableFuture<? extends V> listenableFuture, Class<X> cls, com.google.common.base.g<? super X, ? extends V> gVar) {
            super(listenableFuture, cls, gVar);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC2402a
        public final Object r(Object obj, Throwable th) {
            return ((com.google.common.base.g) obj).apply(th);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC2402a
        public final void s(V v10) {
            n(v10);
        }
    }

    public AbstractRunnableC2402a(ListenableFuture<? extends V> listenableFuture, Class<X> cls, F f10) {
        listenableFuture.getClass();
        this.f21019i = listenableFuture;
        cls.getClass();
        this.f21020j = cls;
        f10.getClass();
        this.f21021k = f10;
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final void d() {
        ListenableFuture<? extends V> listenableFuture = this.f21019i;
        if ((listenableFuture != null) & isCancelled()) {
            listenableFuture.cancel(q());
        }
        this.f21019i = null;
        this.f21020j = null;
        this.f21021k = null;
    }

    @Override // com.google.common.util.concurrent.AbstractC2403b
    public final String l() {
        String strK;
        ListenableFuture<? extends V> listenableFuture = this.f21019i;
        Class<X> cls = this.f21020j;
        F f10 = this.f21021k;
        String strL = super.l();
        if (listenableFuture != null) {
            String strValueOf = String.valueOf(listenableFuture);
            strK = androidx.camera.camera2.pipe.internal.j.k(strValueOf.length() + 16, "inputFuture=[", strValueOf, "], ");
        } else {
            strK = "";
        }
        if (cls == null || f10 == null) {
            if (strL == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(strK);
            return strL.length() != 0 ? strValueOf2.concat(strL) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(cls);
        String strValueOf4 = String.valueOf(f10);
        StringBuilder sb2 = new StringBuilder(strValueOf4.length() + strValueOf3.length() + p183l7.i.e(29, strK));
        sb2.append(strK);
        sb2.append("exceptionType=[");
        sb2.append(strValueOf3);
        sb2.append("], fallback=[");
        return p246p8.a.h(strValueOf4, "]", sb2);
    }

    public abstract T r(F f10, X x10);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [F, java.lang.Class<X extends java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() {
        Object objB;
        ListenableFuture<? extends V> listenableFuture = this.f21019i;
        Class<X> cls = this.f21020j;
        F f10 = this.f21021k;
        if (((f10 == null) || ((listenableFuture == 0) | (cls == null))) || (this.f21026a instanceof AbstractC2403b.c)) {
            return;
        }
        ?? r10 = (Class<X>) null;
        this.f21019i = null;
        try {
            th = listenableFuture instanceof U6.a ? ((U6.a) listenableFuture).a() : null;
            objB = th == null ? t.b(listenableFuture) : null;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(listenableFuture.getClass());
                String strValueOf2 = String.valueOf(e10.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 35);
                sb2.append("Future type ");
                sb2.append(strValueOf);
                sb2.append(" threw ");
                sb2.append(strValueOf2);
                sb2.append(" without a cause");
                cause = new NullPointerException(sb2.toString());
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            n(objB);
            return;
        }
        if (!cls.isInstance(th)) {
            p(listenableFuture);
            return;
        }
        try {
            Object objR = r(f10, th);
            this.f21020j = null;
            this.f21021k = null;
            s(objR);
        } catch (Throwable th2) {
            try {
                o(th2);
            } finally {
                this.f21020j = null;
                this.f21021k = null;
            }
        }
    }

    public abstract void s(T t10);
}
