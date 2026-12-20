package Rc;

import io.reactivex.internal.functions.Functions;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: AbstractDirectTask.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends AtomicReference<Future<?>> implements Gc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FutureTask<Void> f6539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FutureTask<Void> f6540d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f6541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Thread f6542b;

    static {
        Functions.j jVar = Functions.f29185b;
        f6539c = new FutureTask<>(jVar, null);
        f6540d = new FutureTask<>(jVar, null);
    }

    public a(Runnable runnable) {
        this.f6541a = runnable;
    }

    public final void a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f6539c) {
                return;
            }
            if (future2 == f6540d) {
                future.cancel(this.f6542b != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // Gc.b
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f6539c || future == (futureTask = f6540d) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f6542b != Thread.currentThread());
    }
}
