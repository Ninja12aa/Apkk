package Rc;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: ScheduledDirectTask.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends a implements Callable<Void> {
    public i(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        FutureTask<Void> futureTask = a.f6539c;
        this.f6542b = Thread.currentThread();
        try {
            this.f6541a.run();
            return null;
        } finally {
            lazySet(futureTask);
            this.f6542b = null;
        }
    }
}
