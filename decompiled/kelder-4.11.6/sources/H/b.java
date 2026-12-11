package H;

import X2.AbstractC0329u;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import r3.I;

/* loaded from: classes.dex */
public final class b extends d implements Runnable {

    /* renamed from: U, reason: collision with root package name */
    public a f1732U;

    /* renamed from: V, reason: collision with root package name */
    public final LinkedBlockingQueue f1733V = new LinkedBlockingQueue(1);

    /* renamed from: W, reason: collision with root package name */
    public final CountDownLatch f1734W = new CountDownLatch(1);

    /* renamed from: X, reason: collision with root package name */
    public ListenableFuture f1735X;

    /* renamed from: Y, reason: collision with root package name */
    public volatile ListenableFuture f1736Y;

    public b(a aVar, ListenableFuture listenableFuture) {
        this.f1732U = aVar;
        listenableFuture.getClass();
        this.f1735X = listenableFuture;
    }

    public static Object b(LinkedBlockingQueue linkedBlockingQueue) {
        Object take;
        boolean z2 = false;
        while (true) {
            try {
                take = linkedBlockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return take;
    }

    @Override // H.d, java.util.concurrent.Future
    public final boolean cancel(boolean z2) {
        boolean z6 = false;
        if (!this.f1737S.cancel(z2)) {
            return false;
        }
        while (true) {
            try {
                this.f1733V.put(Boolean.valueOf(z2));
                break;
            } catch (InterruptedException unused) {
                z6 = true;
            } catch (Throwable th) {
                if (z6) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z6) {
            Thread.currentThread().interrupt();
        }
        ListenableFuture listenableFuture = this.f1735X;
        if (listenableFuture != null) {
            listenableFuture.cancel(z2);
        }
        ListenableFuture listenableFuture2 = this.f1736Y;
        if (listenableFuture2 != null) {
            listenableFuture2.cancel(z2);
        }
        return true;
    }

    @Override // H.d, java.util.concurrent.Future
    public final Object get() {
        if (!this.f1737S.isDone()) {
            ListenableFuture listenableFuture = this.f1735X;
            if (listenableFuture != null) {
                listenableFuture.get();
            }
            this.f1734W.await();
            ListenableFuture listenableFuture2 = this.f1736Y;
            if (listenableFuture2 != null) {
                listenableFuture2.get();
            }
        }
        return this.f1737S.get();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [H.a, com.google.common.util.concurrent.ListenableFuture] */
    /* JADX WARN: Type inference failed for: r0v1, types: [H.a, com.google.common.util.concurrent.ListenableFuture] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [H.a, com.google.common.util.concurrent.ListenableFuture] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.CountDownLatch] */
    /* JADX WARN: Type inference failed for: r0v9 */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r02;
        ?? r03 = 0;
        r03 = 0;
        r03 = 0;
        r03 = 0;
        r03 = 0;
        try {
            try {
                try {
                    try {
                        try {
                            ListenableFuture apply = this.f1732U.apply(l.d(this.f1735X));
                            this.f1736Y = apply;
                            if (this.f1737S.isCancelled()) {
                                apply.cancel(((Boolean) b(this.f1733V)).booleanValue());
                                this.f1736Y = null;
                            } else {
                                apply.addListener(new I(4, this, apply, false), AbstractC0329u.a());
                            }
                        } catch (Exception e6) {
                            androidx.concurrent.futures.k kVar = this.f1738T;
                            r02 = r03;
                            if (kVar != null) {
                                kVar.d(e6);
                                r02 = r03;
                            }
                        }
                    } catch (Error e7) {
                        androidx.concurrent.futures.k kVar2 = this.f1738T;
                        r02 = r03;
                        if (kVar2 != null) {
                            kVar2.d(e7);
                            r02 = r03;
                        }
                    }
                } finally {
                    this.f1732U = r03;
                    this.f1735X = r03;
                    this.f1734W.countDown();
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e8) {
                Throwable cause = e8.getCause();
                androidx.concurrent.futures.k kVar3 = this.f1738T;
                if (kVar3 != null) {
                    kVar3.d(cause);
                }
            }
        } catch (UndeclaredThrowableException e9) {
            Throwable cause2 = e9.getCause();
            androidx.concurrent.futures.k kVar4 = this.f1738T;
            r02 = r03;
            if (kVar4 != null) {
                kVar4.d(cause2);
                r02 = r03;
            }
        }
    }

    @Override // H.d, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        if (!this.f1737S.isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j = timeUnit2.convert(j, timeUnit);
                timeUnit = timeUnit2;
            }
            ListenableFuture listenableFuture = this.f1735X;
            if (listenableFuture != null) {
                long nanoTime = System.nanoTime();
                listenableFuture.get(j, timeUnit);
                j -= Math.max(0L, System.nanoTime() - nanoTime);
            }
            long nanoTime2 = System.nanoTime();
            if (this.f1734W.await(j, timeUnit)) {
                j -= Math.max(0L, System.nanoTime() - nanoTime2);
                ListenableFuture listenableFuture2 = this.f1736Y;
                if (listenableFuture2 != null) {
                    listenableFuture2.get(j, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return this.f1737S.get(j, timeUnit);
    }
}
