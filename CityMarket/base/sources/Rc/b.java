package Rc;

import Fc.r;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.operators.observable.R0;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ComputationScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0106b f6543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f6544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f6545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f6546f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<C0106b> f6547b;

    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class a extends r.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Jc.c f6548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Gc.a f6549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Jc.c f6550c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c f6551d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f6552e;

        public a(c cVar) {
            this.f6551d = cVar;
            Jc.c cVar2 = new Jc.c();
            this.f6548a = cVar2;
            Gc.a aVar = new Gc.a();
            this.f6549b = aVar;
            Jc.c cVar3 = new Jc.c();
            this.f6550c = cVar3;
            cVar3.a(cVar2);
            cVar3.a(aVar);
        }

        @Override // Fc.r.c
        public final Gc.b a(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.f6552e ? EmptyDisposable.INSTANCE : this.f6551d.d(runnable, j10, timeUnit, this.f6549b);
        }

        @Override // Fc.r.c
        public final void b(R0.a aVar) {
            if (this.f6552e) {
                EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
            } else {
                this.f6551d.d(aVar, 0L, TimeUnit.MILLISECONDS, this.f6548a);
            }
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f6552e) {
                return;
            }
            this.f6552e = true;
            this.f6550c.dispose();
        }
    }

    /* JADX INFO: renamed from: Rc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class C0106b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c[] f6554b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f6555c;

        public C0106b(int i10, ThreadFactory threadFactory) {
            this.f6553a = i10;
            this.f6554b = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.f6554b[i11] = new c(threadFactory);
            }
        }

        public final c a() {
            int i10 = this.f6553a;
            if (i10 == 0) {
                return b.f6546f;
            }
            long j10 = this.f6555c;
            this.f6555c = 1 + j10;
            return this.f6554b[(int) (j10 % ((long) i10))];
        }
    }

    /* JADX INFO: compiled from: ComputationScheduler.java */
    public static final class c extends f {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        f6545e = iAvailableProcessors;
        c cVar = new c(new g("RxComputationShutdown"));
        f6546f = cVar;
        cVar.dispose();
        g gVar = new g("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f6544d = gVar;
        C0106b c0106b = new C0106b(0, gVar);
        f6543c = c0106b;
        for (c cVar2 : c0106b.f6554b) {
            cVar2.dispose();
        }
    }

    public b() {
        this(f6544d);
    }

    public b(ThreadFactory threadFactory) {
        AtomicReference<C0106b> atomicReference;
        C0106b c0106b = f6543c;
        this.f6547b = new AtomicReference<>(c0106b);
        C0106b c0106b2 = new C0106b(f6545e, threadFactory);
        do {
            atomicReference = this.f6547b;
            if (atomicReference.compareAndSet(c0106b, c0106b2)) {
                return;
            }
        } while (atomicReference.get() == c0106b);
        for (c cVar : c0106b2.f6554b) {
            cVar.dispose();
        }
    }

    @Override // Fc.r
    public final r.c a() {
        return new a(this.f6547b.get().a());
    }

    @Override // Fc.r
    public final Gc.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        c cVarA = this.f6547b.get().a();
        cVarA.getClass();
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        i iVar = new i(runnable);
        ScheduledExecutorService scheduledExecutorService = cVarA.f6581a;
        try {
            iVar.a(j10 <= 0 ? scheduledExecutorService.submit(iVar) : scheduledExecutorService.schedule(iVar, j10, timeUnit));
            return iVar;
        } catch (RejectedExecutionException e10) {
            Vc.a.b(e10);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // Fc.r
    public final Gc.b e(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        c cVarA = this.f6547b.get().a();
        cVarA.getClass();
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        if (j11 > 0) {
            h hVar = new h(runnable);
            try {
                hVar.a(cVarA.f6581a.scheduleAtFixedRate(hVar, j10, j11, timeUnit));
                return hVar;
            } catch (RejectedExecutionException e10) {
                Vc.a.b(e10);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledExecutorService scheduledExecutorService = cVarA.f6581a;
        Rc.c cVar = new Rc.c(runnable, scheduledExecutorService);
        try {
            cVar.a(j10 <= 0 ? scheduledExecutorService.submit(cVar) : scheduledExecutorService.schedule(cVar, j10, timeUnit));
            return cVar;
        } catch (RejectedExecutionException e11) {
            Vc.a.b(e11);
            return EmptyDisposable.INSTANCE;
        }
    }
}
