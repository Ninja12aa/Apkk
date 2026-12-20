package Rc;

import Fc.r;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.operators.observable.R0;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: NewThreadWorker.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends r.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f6581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f6582b;

    public f(ThreadFactory threadFactory) {
        boolean z10 = k.f6591a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (k.f6591a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            k.f6594d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        this.f6581a = scheduledExecutorServiceNewScheduledThreadPool;
    }

    @Override // Fc.r.c
    public final Gc.b a(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f6582b ? EmptyDisposable.INSTANCE : d(runnable, j10, timeUnit, null);
    }

    @Override // Fc.r.c
    public final void b(R0.a aVar) {
        a(aVar, 0L, null);
    }

    public final j d(Runnable runnable, long j10, TimeUnit timeUnit, Jc.b bVar) {
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        j jVar = new j(runnable, bVar);
        if (bVar != null && !bVar.a(jVar)) {
            return jVar;
        }
        ScheduledExecutorService scheduledExecutorService = this.f6581a;
        try {
            jVar.a(j10 <= 0 ? scheduledExecutorService.submit((Callable) jVar) : scheduledExecutorService.schedule((Callable) jVar, j10, timeUnit));
        } catch (RejectedExecutionException e10) {
            if (bVar != null) {
                bVar.b(jVar);
            }
            Vc.a.b(e10);
        }
        return jVar;
    }

    @Override // Gc.b
    public final void dispose() {
        if (this.f6582b) {
            return;
        }
        this.f6582b = true;
        this.f6581a.shutdownNow();
    }
}
