package Rc;

import Fc.r;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: IoScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f6562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f6563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final TimeUnit f6564e = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f6565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f6566g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<a> f6567b;

    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f6568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ConcurrentLinkedQueue<c> f6569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Gc.a f6570c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ScheduledExecutorService f6571d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ScheduledFuture f6572e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ThreadFactory f6573f;

        public a(long j10, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j10) : 0L;
            this.f6568a = nanos;
            this.f6569b = new ConcurrentLinkedQueue<>();
            this.f6570c = new Gc.a();
            this.f6573f = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, d.f6563d);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.f6571d = scheduledExecutorServiceNewScheduledThreadPool;
            this.f6572e = scheduledFutureScheduleWithFixedDelay;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConcurrentLinkedQueue<c> concurrentLinkedQueue = this.f6569b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jNanoTime = System.nanoTime();
            for (c cVar : concurrentLinkedQueue) {
                if (cVar.f6578c > jNanoTime) {
                    return;
                }
                if (concurrentLinkedQueue.remove(cVar)) {
                    this.f6570c.b(cVar);
                }
            }
        }
    }

    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class b extends r.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f6575b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c f6576c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f6577d = new AtomicBoolean();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Gc.a f6574a = new Gc.a();

        public b(a aVar) {
            c cVar;
            c cVar2;
            this.f6575b = aVar;
            if (aVar.f6570c.f2465b) {
                cVar2 = d.f6565f;
            } else {
                do {
                    if (aVar.f6569b.isEmpty()) {
                        cVar = new c(aVar.f6573f);
                        aVar.f6570c.a(cVar);
                        break;
                    }
                    cVar = aVar.f6569b.poll();
                } while (cVar == null);
                cVar2 = cVar;
            }
            this.f6576c = cVar2;
        }

        @Override // Fc.r.c
        public final Gc.b a(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.f6574a.f2465b ? EmptyDisposable.INSTANCE : this.f6576c.d(runnable, j10, timeUnit, this.f6574a);
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f6577d.compareAndSet(false, true)) {
                this.f6574a.dispose();
                a aVar = this.f6575b;
                aVar.getClass();
                long jNanoTime = System.nanoTime() + aVar.f6568a;
                c cVar = this.f6576c;
                cVar.f6578c = jNanoTime;
                aVar.f6569b.offer(cVar);
            }
        }
    }

    /* JADX INFO: compiled from: IoScheduler.java */
    public static final class c extends f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f6578c;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f6578c = 0L;
        }
    }

    static {
        c cVar = new c(new g("RxCachedThreadSchedulerShutdown"));
        f6565f = cVar;
        cVar.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        g gVar = new g("RxCachedThreadScheduler", iMax);
        f6562c = gVar;
        f6563d = new g("RxCachedWorkerPoolEvictor", iMax);
        a aVar = new a(0L, null, gVar);
        f6566g = aVar;
        aVar.f6570c.dispose();
        ScheduledFuture scheduledFuture = aVar.f6572e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar.f6571d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public d() {
        this(f6562c);
    }

    public d(ThreadFactory threadFactory) {
        AtomicReference<a> atomicReference;
        a aVar = f6566g;
        this.f6567b = new AtomicReference<>(aVar);
        a aVar2 = new a(60L, f6564e, threadFactory);
        do {
            atomicReference = this.f6567b;
            if (atomicReference.compareAndSet(aVar, aVar2)) {
                return;
            }
        } while (atomicReference.get() == aVar);
        aVar2.f6570c.dispose();
        ScheduledFuture scheduledFuture = aVar2.f6572e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar2.f6571d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    @Override // Fc.r
    public final r.c a() {
        return new b(this.f6567b.get());
    }
}
