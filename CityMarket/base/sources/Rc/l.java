package Rc;

import Fc.r;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f6597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ScheduledExecutorService f6598d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<ScheduledExecutorService> f6599b;

    /* JADX INFO: compiled from: SingleScheduler.java */
    public static final class a extends r.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ScheduledExecutorService f6600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Gc.a f6601b = new Gc.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f6602c;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f6600a = scheduledExecutorService;
        }

        @Override // Fc.r.c
        public final Gc.b a(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (this.f6602c) {
                return EmptyDisposable.INSTANCE;
            }
            io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
            j jVar = new j(runnable, this.f6601b);
            this.f6601b.a(jVar);
            try {
                jVar.a(j10 <= 0 ? this.f6600a.submit((Callable) jVar) : this.f6600a.schedule((Callable) jVar, j10, timeUnit));
                return jVar;
            } catch (RejectedExecutionException e10) {
                dispose();
                Vc.a.b(e10);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f6602c) {
                return;
            }
            this.f6602c = true;
            this.f6601b.dispose();
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f6598d = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f6597c = new g("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public l() {
        this(f6597c);
    }

    public l(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f6599b = atomicReference;
        boolean z10 = k.f6591a;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (k.f6591a && (scheduledExecutorServiceNewScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            k.f6594d.put((ScheduledThreadPoolExecutor) scheduledExecutorServiceNewScheduledThreadPool, scheduledExecutorServiceNewScheduledThreadPool);
        }
        atomicReference.lazySet(scheduledExecutorServiceNewScheduledThreadPool);
    }

    @Override // Fc.r
    public final r.c a() {
        return new a(this.f6599b.get());
    }

    @Override // Fc.r
    public final Gc.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        i iVar = new i(runnable);
        AtomicReference<ScheduledExecutorService> atomicReference = this.f6599b;
        try {
            iVar.a(j10 <= 0 ? atomicReference.get().submit(iVar) : atomicReference.get().schedule(iVar, j10, timeUnit));
            return iVar;
        } catch (RejectedExecutionException e10) {
            Vc.a.b(e10);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // Fc.r
    public final Gc.b e(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        AtomicReference<ScheduledExecutorService> atomicReference = this.f6599b;
        if (j11 > 0) {
            h hVar = new h(runnable);
            try {
                hVar.a(atomicReference.get().scheduleAtFixedRate(hVar, j10, j11, timeUnit));
                return hVar;
            } catch (RejectedExecutionException e10) {
                Vc.a.b(e10);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = atomicReference.get();
        c cVar = new c(runnable, scheduledExecutorService);
        try {
            cVar.a(j10 <= 0 ? scheduledExecutorService.submit(cVar) : scheduledExecutorService.schedule(cVar, j10, timeUnit));
            return cVar;
        } catch (RejectedExecutionException e11) {
            Vc.a.b(e11);
            return EmptyDisposable.INSTANCE;
        }
    }
}
