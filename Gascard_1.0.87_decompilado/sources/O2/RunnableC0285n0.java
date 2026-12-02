package O2;

import B.AbstractC0025m0;
import H.C0065b;
import io.sentry.C1174q;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import q4.C1623b;
import q4.C1624c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.n0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0285n0 extends AtomicReference implements Runnable {

    /* renamed from: M, reason: collision with root package name */
    public static final RunnableC0255k0 f3011M = new Object();

    /* renamed from: Q, reason: collision with root package name */
    public static final RunnableC0255k0 f3012Q = new Object();

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ RunnableFutureC0295o0 f3013H;

    /* renamed from: L, reason: collision with root package name */
    public final K8 f3014L;

    public RunnableC0285n0(RunnableFutureC0295o0 runnableFutureC0295o0, K8 k8) {
        this.f3013H = runnableFutureC0295o0;
        this.f3014L = k8;
    }

    public final C0235i0 a() {
        double d6;
        V.b bVar;
        K8 k8 = this.f3014L;
        M8 m8 = k8.f2473a;
        float f2 = k8.f2474b;
        C1174q c1174q = m8.f2516r;
        float f6 = m8.f2509k;
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        float f7 = 0.0f;
        if (f6 <= 0.0f || f2 <= f6) {
            f6 = f2;
        }
        C1624c c1624c = (C1624c) c1174q.f10241H;
        C1623b c1623b = u4.c.f13592d0;
        try {
            R4.m mVar = ((R4.r) c1624c.f12480a.f341L).f3985c0;
            G5.i.c(mVar);
            d6 = f6;
            bVar = mVar.f3956h;
        } catch (R4.x unused) {
        }
        if (bVar != null) {
            H.B e5 = bVar.e();
            if (e5 != null) {
                ((C0065b) e5).g((float) d6);
            }
            f7 = f6;
            return new C0235i0(Float.valueOf(f7));
        }
        throw new R4.x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(C0235i0 c0235i0) {
        Object u6;
        Object s6;
        Object obj;
        RunnableFutureC0295o0 runnableFutureC0295o0 = this.f3013H;
        c0235i0.getClass();
        if (runnableFutureC0295o0.f2784H == null) {
            if (c0235i0 instanceof Z) {
                u6 = ((AbstractC0185d0) c0235i0).f2784H;
                if (u6 instanceof S) {
                    S s7 = (S) u6;
                    if (s7.f2611a) {
                        Throwable th = s7.f2612b;
                        u6 = th != null ? new S(th, false) : S.f2610d;
                    }
                }
                Objects.requireNonNull(u6);
            } else {
                boolean isCancelled = c0235i0.isCancelled();
                boolean z3 = true;
                if ((!AbstractC0185d0.f2780Q) & isCancelled) {
                    u6 = S.f2610d;
                    Objects.requireNonNull(u6);
                } else {
                    boolean z4 = false;
                    while (true) {
                        try {
                            try {
                                obj = c0235i0.get();
                                break;
                            } catch (InterruptedException unused) {
                                z4 = z3;
                            } catch (Throwable th2) {
                                if (z4) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th2;
                            }
                        } catch (Error e5) {
                            e = e5;
                            u6 = new U(e);
                        } catch (CancellationException e6) {
                            if (!isCancelled) {
                                s6 = new U(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(c0235i0)), e6));
                                u6 = s6;
                            } else {
                                u6 = new S(e6, false);
                            }
                        } catch (ExecutionException e7) {
                            if (isCancelled) {
                                s6 = new S(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(c0235i0)), e7), false);
                                u6 = s6;
                            } else {
                                u6 = new U(e7.getCause());
                            }
                        } catch (Exception e8) {
                            e = e8;
                            u6 = new U(e);
                        }
                    }
                    if (z4) {
                        Thread.currentThread().interrupt();
                    }
                    if (isCancelled) {
                        u6 = new S(new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(c0235i0))), false);
                    } else if (obj == null) {
                        u6 = AbstractC0185d0.f2783Z;
                    } else {
                        u6 = obj;
                    }
                }
            }
            if (AbstractC0185d0.f2782Y.f(runnableFutureC0295o0, null, u6)) {
                AbstractC0185d0.e(runnableFutureC0295o0);
            }
        }
    }

    public final void c(Thread thread) {
        Runnable runnable = (Runnable) get();
        RunnableC0245j0 runnableC0245j0 = null;
        boolean z3 = false;
        int i6 = 0;
        while (true) {
            boolean z4 = runnable instanceof RunnableC0245j0;
            RunnableC0255k0 runnableC0255k0 = f3012Q;
            if (!z4) {
                if (runnable != runnableC0255k0) {
                    break;
                }
            } else {
                runnableC0245j0 = (RunnableC0245j0) runnable;
            }
            i6++;
            if (i6 > 1000) {
                if (runnable == runnableC0255k0 || compareAndSet(runnable, runnableC0255k0)) {
                    if (Thread.interrupted() || z3) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    LockSupport.park(runnableC0245j0);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z3) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread currentThread = Thread.currentThread();
        C0235i0 c0235i0 = null;
        if (compareAndSet(null, currentThread)) {
            RunnableFutureC0295o0 runnableFutureC0295o0 = this.f3013H;
            boolean isDone = runnableFutureC0295o0.isDone();
            RunnableC0255k0 runnableC0255k0 = f3011M;
            if (!isDone) {
                try {
                    c0235i0 = a();
                } catch (Throwable th) {
                    try {
                        if (th instanceof InterruptedException) {
                            Thread.currentThread().interrupt();
                        }
                        if (!compareAndSet(currentThread, runnableC0255k0)) {
                            c(currentThread);
                        }
                        if (AbstractC0185d0.f2782Y.f(runnableFutureC0295o0, null, new U(th))) {
                            AbstractC0185d0.e(runnableFutureC0295o0);
                            return;
                        }
                        return;
                    } catch (Throwable unused) {
                        if (!compareAndSet(currentThread, runnableC0255k0)) {
                            c(currentThread);
                        }
                        b(null);
                        throw null;
                    }
                }
            }
            if (!compareAndSet(currentThread, runnableC0255k0)) {
                c(currentThread);
            }
            if (!isDone) {
                b(c0235i0);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f3011M) {
            str = "running=[DONE]";
        } else if (runnable instanceof RunnableC0245j0) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = AbstractC0025m0.D("running=[RUNNING ON ", ((Thread) runnable).getName(), "]");
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return AbstractC0025m0.m(str, ", ", this.f3014L.toString());
    }
}
