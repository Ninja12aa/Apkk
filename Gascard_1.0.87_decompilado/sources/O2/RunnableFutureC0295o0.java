package O2;

import B.AbstractC0025m0;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableFutureC0295o0 extends AbstractC0185d0 implements RunnableFuture, Z {

    /* renamed from: a0, reason: collision with root package name */
    public volatile RunnableC0285n0 f3021a0;

    @Override // O2.AbstractC0185d0
    public final String b() {
        RunnableC0285n0 runnableC0285n0 = this.f3021a0;
        if (runnableC0285n0 != null) {
            return AbstractC0025m0.D("task=[", runnableC0285n0.toString(), "]");
        }
        return super.b();
    }

    @Override // O2.AbstractC0185d0
    public final void c() {
        RunnableC0285n0 runnableC0285n0;
        Object obj = this.f2784H;
        if ((obj instanceof S) && ((S) obj).f2611a && (runnableC0285n0 = this.f3021a0) != null) {
            RunnableC0255k0 runnableC0255k0 = RunnableC0285n0.f3012Q;
            RunnableC0255k0 runnableC0255k02 = RunnableC0285n0.f3011M;
            Runnable runnable = (Runnable) runnableC0285n0.get();
            if (runnable instanceof Thread) {
                RunnableC0245j0 runnableC0245j0 = new RunnableC0245j0(runnableC0285n0);
                runnableC0245j0.setExclusiveOwnerThread(Thread.currentThread());
                if (runnableC0285n0.compareAndSet(runnable, runnableC0245j0)) {
                    try {
                        Thread thread = (Thread) runnable;
                        thread.interrupt();
                        if (((Runnable) runnableC0285n0.getAndSet(runnableC0255k02)) == runnableC0255k0) {
                            LockSupport.unpark(thread);
                        }
                    } catch (Throwable th) {
                        if (((Runnable) runnableC0285n0.getAndSet(runnableC0255k02)) == runnableC0255k0) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.f3021a0 = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        RunnableC0285n0 runnableC0285n0 = this.f3021a0;
        if (runnableC0285n0 != null) {
            runnableC0285n0.run();
        }
        this.f3021a0 = null;
    }
}
