package Rc;

import io.reactivex.internal.functions.Functions;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: InstantPeriodicTask.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Callable<Void>, Gc.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FutureTask<Void> f6556f = new FutureTask<>(Functions.f29185b, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f6557a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExecutorService f6560d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Thread f6561e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<Future<?>> f6559c = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<Future<?>> f6558b = new AtomicReference<>();

    public c(Runnable runnable, ExecutorService executorService) {
        this.f6557a = runnable;
        this.f6560d = executorService;
    }

    public final void a(Future<?> future) {
        while (true) {
            AtomicReference<Future<?>> atomicReference = this.f6559c;
            Future<?> future2 = atomicReference.get();
            if (future2 == f6556f) {
                future.cancel(this.f6561e != Thread.currentThread());
                return;
            } else {
                while (!atomicReference.compareAndSet(future2, future)) {
                    if (atomicReference.get() != future2) {
                    }
                }
                return;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        this.f6561e = Thread.currentThread();
        try {
            this.f6557a.run();
            Future<?> futureSubmit = this.f6560d.submit(this);
            loop0: while (true) {
                AtomicReference<Future<?>> atomicReference = this.f6558b;
                Future<?> future = atomicReference.get();
                if (future == f6556f) {
                    futureSubmit.cancel(this.f6561e != Thread.currentThread());
                    break;
                }
                do {
                    if (atomicReference.compareAndSet(future, futureSubmit)) {
                        break loop0;
                    }
                } while (atomicReference.get() == future);
            }
            this.f6561e = null;
        } catch (Throwable th) {
            this.f6561e = null;
            Vc.a.b(th);
        }
        return null;
    }

    @Override // Gc.b
    public final void dispose() {
        AtomicReference<Future<?>> atomicReference = this.f6559c;
        FutureTask<Void> futureTask = f6556f;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        if (andSet != null && andSet != futureTask) {
            andSet.cancel(this.f6561e != Thread.currentThread());
        }
        Future<?> andSet2 = this.f6558b.getAndSet(futureTask);
        if (andSet2 == null || andSet2 == futureTask) {
            return;
        }
        andSet2.cancel(this.f6561e != Thread.currentThread());
    }
}
