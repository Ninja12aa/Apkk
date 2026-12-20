package Fc;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.operators.observable.R0;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Scheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f2295a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    /* JADX INFO: compiled from: Scheduler.java */
    public static final class a implements Gc.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f2296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f2297b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Thread f2298c;

        public a(Runnable runnable, c cVar) {
            this.f2296a = runnable;
            this.f2297b = cVar;
        }

        @Override // Gc.b
        public final void dispose() {
            if (this.f2298c == Thread.currentThread()) {
                c cVar = this.f2297b;
                if (cVar instanceof Rc.f) {
                    Rc.f fVar = (Rc.f) cVar;
                    if (fVar.f6582b) {
                        return;
                    }
                    fVar.f6582b = true;
                    fVar.f6581a.shutdown();
                    return;
                }
            }
            this.f2297b.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f2298c = Thread.currentThread();
            try {
                this.f2296a.run();
            } finally {
                dispose();
                this.f2298c = null;
            }
        }
    }

    /* JADX INFO: compiled from: Scheduler.java */
    public static class b implements Gc.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f2299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f2300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f2301c;

        public b(Runnable runnable, c cVar) {
            this.f2299a = runnable;
            this.f2300b = cVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f2301c = true;
            this.f2300b.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f2301c) {
                return;
            }
            try {
                this.f2299a.run();
            } catch (Throwable th) {
                Hc.b.a(th);
                this.f2300b.dispose();
                throw Tc.f.c(th);
            }
        }
    }

    /* JADX INFO: compiled from: Scheduler.java */
    public static abstract class c implements Gc.b {

        /* JADX INFO: compiled from: Scheduler.java */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Runnable f2302a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Jc.d f2303b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final long f2304c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public long f2305d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public long f2306e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public long f2307f;

            public a(long j10, Runnable runnable, long j11, Jc.d dVar, long j12) {
                this.f2302a = runnable;
                this.f2303b = dVar;
                this.f2304c = j12;
                this.f2306e = j11;
                this.f2307f = j10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                long j10;
                this.f2302a.run();
                Jc.d dVar = this.f2303b;
                if (DisposableHelper.isDisposed(dVar.get())) {
                    return;
                }
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                c cVar = c.this;
                cVar.getClass();
                long jConvert = timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
                long j11 = r.f2295a;
                long j12 = jConvert + j11;
                long j13 = this.f2306e;
                long j14 = this.f2304c;
                if (j12 < j13 || jConvert >= j13 + j14 + j11) {
                    j10 = jConvert + j14;
                    long j15 = this.f2305d + 1;
                    this.f2305d = j15;
                    this.f2307f = j10 - (j14 * j15);
                } else {
                    long j16 = this.f2307f;
                    long j17 = this.f2305d + 1;
                    this.f2305d = j17;
                    j10 = (j17 * j14) + j16;
                }
                this.f2306e = jConvert;
                DisposableHelper.replace(dVar, cVar.a(this, j10 - jConvert, timeUnit));
            }
        }

        public abstract Gc.b a(Runnable runnable, long j10, TimeUnit timeUnit);

        public void b(R0.a aVar) {
            a(aVar, 0L, TimeUnit.NANOSECONDS);
        }

        public final Gc.b c(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            Jc.d dVar = new Jc.d();
            Jc.d dVar2 = new Jc.d(dVar);
            io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
            long nanos = timeUnit.toNanos(j11);
            long jConvert = TimeUnit.NANOSECONDS.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
            Gc.b bVarA = a(new a(timeUnit.toNanos(j10) + jConvert, runnable, jConvert, dVar2, nanos), j10, timeUnit);
            if (bVarA == EmptyDisposable.INSTANCE) {
                return bVarA;
            }
            DisposableHelper.replace(dVar, bVarA);
            return dVar2;
        }
    }

    public static long b(TimeUnit timeUnit) {
        return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
    }

    public abstract c a();

    public Gc.b c(Runnable runnable) {
        return d(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public Gc.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        c cVarA = a();
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        a aVar = new a(runnable, cVarA);
        cVarA.a(aVar, j10, timeUnit);
        return aVar;
    }

    public Gc.b e(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        c cVarA = a();
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        b bVar = new b(runnable, cVarA);
        Gc.b bVarC = cVarA.c(bVar, j10, j11, timeUnit);
        return bVarC == EmptyDisposable.INSTANCE ? bVarC : bVar;
    }
}
