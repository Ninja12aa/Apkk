package K;

import O2.O0;
import O2.RunnableC0225h0;
import d3.InterfaceFutureC0908a;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends d implements Runnable {

    /* renamed from: M, reason: collision with root package name */
    public a f1594M;

    /* renamed from: Q, reason: collision with root package name */
    public final LinkedBlockingQueue f1595Q = new LinkedBlockingQueue(1);

    /* renamed from: X, reason: collision with root package name */
    public final CountDownLatch f1596X = new CountDownLatch(1);

    /* renamed from: Y, reason: collision with root package name */
    public InterfaceFutureC0908a f1597Y;

    /* renamed from: Z, reason: collision with root package name */
    public volatile InterfaceFutureC0908a f1598Z;

    public b(a aVar, InterfaceFutureC0908a interfaceFutureC0908a) {
        this.f1594M = aVar;
        interfaceFutureC0908a.getClass();
        this.f1597Y = interfaceFutureC0908a;
    }

    public static Object c(LinkedBlockingQueue linkedBlockingQueue) {
        Object take;
        boolean z3 = false;
        while (true) {
            try {
                take = linkedBlockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return take;
    }

    @Override // K.d, java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        boolean z4 = false;
        if (!this.f1599H.cancel(z3)) {
            return false;
        }
        while (true) {
            try {
                this.f1595Q.put(Boolean.valueOf(z3));
                break;
            } catch (InterruptedException unused) {
                z4 = true;
            } catch (Throwable th) {
                if (z4) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z4) {
            Thread.currentThread().interrupt();
        }
        InterfaceFutureC0908a interfaceFutureC0908a = this.f1597Y;
        if (interfaceFutureC0908a != null) {
            interfaceFutureC0908a.cancel(z3);
        }
        InterfaceFutureC0908a interfaceFutureC0908a2 = this.f1598Z;
        if (interfaceFutureC0908a2 != null) {
            interfaceFutureC0908a2.cancel(z3);
        }
        return true;
    }

    @Override // K.d, java.util.concurrent.Future
    public final Object get() {
        if (!this.f1599H.isDone()) {
            InterfaceFutureC0908a interfaceFutureC0908a = this.f1597Y;
            if (interfaceFutureC0908a != null) {
                interfaceFutureC0908a.get();
            }
            this.f1596X.await();
            InterfaceFutureC0908a interfaceFutureC0908a2 = this.f1598Z;
            if (interfaceFutureC0908a2 != null) {
                interfaceFutureC0908a2.get();
            }
        }
        return this.f1599H.get();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d3.a, K.a] */
    /* JADX WARN: Type inference failed for: r0v1, types: [d3.a, K.a] */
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
    /* JADX WARN: Type inference failed for: r0v4, types: [d3.a, K.a] */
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
                            InterfaceFutureC0908a apply = this.f1594M.apply(i.b(this.f1597Y));
                            this.f1598Z = apply;
                            if (this.f1599H.isCancelled()) {
                                apply.cancel(((Boolean) c(this.f1595Q)).booleanValue());
                                this.f1598Z = null;
                            } else {
                                apply.a(new RunnableC0225h0(this, apply, 1, false), O0.a());
                            }
                        } catch (Exception e5) {
                            a0.i iVar = this.f1600L;
                            r02 = r03;
                            if (iVar != null) {
                                iVar.b(e5);
                                r02 = r03;
                            }
                        }
                    } catch (Error e6) {
                        a0.i iVar2 = this.f1600L;
                        r02 = r03;
                        if (iVar2 != null) {
                            iVar2.b(e6);
                            r02 = r03;
                        }
                    }
                } finally {
                    this.f1594M = r03;
                    this.f1597Y = r03;
                    this.f1596X.countDown();
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e7) {
                Throwable cause = e7.getCause();
                a0.i iVar3 = this.f1600L;
                if (iVar3 != null) {
                    iVar3.b(cause);
                }
            }
        } catch (UndeclaredThrowableException e8) {
            Throwable cause2 = e8.getCause();
            a0.i iVar4 = this.f1600L;
            r02 = r03;
            if (iVar4 != null) {
                iVar4.b(cause2);
                r02 = r03;
            }
        }
    }

    @Override // K.d, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        if (!this.f1599H.isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j = timeUnit2.convert(j, timeUnit);
                timeUnit = timeUnit2;
            }
            InterfaceFutureC0908a interfaceFutureC0908a = this.f1597Y;
            if (interfaceFutureC0908a != null) {
                long nanoTime = System.nanoTime();
                interfaceFutureC0908a.get(j, timeUnit);
                j -= Math.max(0L, System.nanoTime() - nanoTime);
            }
            long nanoTime2 = System.nanoTime();
            if (this.f1596X.await(j, timeUnit)) {
                j -= Math.max(0L, System.nanoTime() - nanoTime2);
                InterfaceFutureC0908a interfaceFutureC0908a2 = this.f1598Z;
                if (interfaceFutureC0908a2 != null) {
                    interfaceFutureC0908a2.get(j, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return this.f1599H.get(j, timeUnit);
    }
}
