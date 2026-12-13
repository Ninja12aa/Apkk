package a5;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;

/* loaded from: classes.dex */
public final class j implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f8448a;

    /* renamed from: b, reason: collision with root package name */
    public final Semaphore f8449b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedBlockingQueue f8450c = new LinkedBlockingQueue();

    public j(Executor executor, int i9) {
        if (!(i9 > 0)) {
            throw new IllegalArgumentException("concurrency must be positive.");
        }
        this.f8448a = executor;
        this.f8449b = new Semaphore(i9, true);
    }

    public final void a() {
        while (true) {
            Semaphore semaphore = this.f8449b;
            if (!semaphore.tryAcquire()) {
                return;
            }
            Runnable runnable = (Runnable) this.f8450c.poll();
            if (runnable == null) {
                semaphore.release();
                return;
            } else {
                this.f8448a.execute(new Z4.d(3, this, runnable));
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f8450c.offer(runnable);
        a();
    }
}
