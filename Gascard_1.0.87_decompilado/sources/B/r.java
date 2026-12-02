package B;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import u.C1753m;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r implements Executor {

    /* renamed from: M, reason: collision with root package name */
    public static final ThreadFactoryC0029q f299M = new ThreadFactoryC0029q(0);

    /* renamed from: H, reason: collision with root package name */
    public final Object f300H = new Object();

    /* renamed from: L, reason: collision with root package name */
    public ThreadPoolExecutor f301L;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.RejectedExecutionHandler, java.lang.Object] */
    public r() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f299M);
        threadPoolExecutor.setRejectedExecutionHandler(new Object());
        this.f301L = threadPoolExecutor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.concurrent.RejectedExecutionHandler, java.lang.Object] */
    public final void a(C1753m c1753m) {
        ThreadPoolExecutor threadPoolExecutor;
        c1753m.getClass();
        synchronized (this.f300H) {
            try {
                if (this.f301L.isShutdown()) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f299M);
                    threadPoolExecutor2.setRejectedExecutionHandler(new Object());
                    this.f301L = threadPoolExecutor2;
                }
                threadPoolExecutor = this.f301L;
            } catch (Throwable th) {
                throw th;
            }
        }
        int max = Math.max(1, c1753m.a().size());
        threadPoolExecutor.setMaximumPoolSize(max);
        threadPoolExecutor.setCorePoolSize(max);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f300H) {
            this.f301L.execute(runnable);
        }
    }
}
