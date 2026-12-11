package B;

import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import u.C1773m;

/* renamed from: B.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC0030s implements Executor {

    /* renamed from: U, reason: collision with root package name */
    public static final r f268U = new r(0);

    /* renamed from: S, reason: collision with root package name */
    public final Object f269S = new Object();

    /* renamed from: T, reason: collision with root package name */
    public ThreadPoolExecutor f270T;

    public ExecutorC0030s() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f268U);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandlerC0029q());
        this.f270T = threadPoolExecutor;
    }

    public final void a(C1773m c1773m) {
        ThreadPoolExecutor threadPoolExecutor;
        c1773m.getClass();
        synchronized (this.f269S) {
            try {
                if (this.f270T.isShutdown()) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f268U);
                    threadPoolExecutor2.setRejectedExecutionHandler(new RejectedExecutionHandlerC0029q());
                    this.f270T = threadPoolExecutor2;
                }
                threadPoolExecutor = this.f270T;
            } catch (Throwable th) {
                throw th;
            }
        }
        int max = Math.max(1, new LinkedHashSet(c1773m.f12050f).size());
        threadPoolExecutor.setMaximumPoolSize(max);
        threadPoolExecutor.setCorePoolSize(max);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f269S) {
            this.f270T.execute(runnable);
        }
    }
}
