package Rc;

import Fc.r;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.operators.observable.R0;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: TrampolineScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f6603b = new m();

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f6604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f6605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f6606c;

        public a(Runnable runnable, c cVar, long j10) {
            this.f6604a = runnable;
            this.f6605b = cVar;
            this.f6606c = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f6605b.f6614d) {
                return;
            }
            c cVar = this.f6605b;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            cVar.getClass();
            long jConvert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
            long j10 = this.f6606c;
            if (j10 > jConvert) {
                try {
                    Thread.sleep(j10 - jConvert);
                } catch (InterruptedException e10) {
                    Thread.currentThread().interrupt();
                    Vc.a.b(e10);
                    return;
                }
            }
            if (this.f6605b.f6614d) {
                return;
            }
            this.f6604a.run();
        }
    }

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f6607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f6608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f6609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f6610d;

        public b(Runnable runnable, Long l9, int i10) {
            this.f6607a = runnable;
            this.f6608b = l9.longValue();
            this.f6609c = i10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            int i10;
            b bVar2 = bVar;
            long j10 = bVar2.f6608b;
            io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
            long j11 = this.f6608b;
            int i11 = 0;
            if (j11 < j10) {
                i10 = -1;
            } else {
                i10 = j11 > j10 ? 1 : 0;
            }
            if (i10 != 0) {
                return i10;
            }
            int i12 = this.f6609c;
            int i13 = bVar2.f6609c;
            if (i12 < i13) {
                i11 = -1;
            } else if (i12 > i13) {
                i11 = 1;
            }
            return i11;
        }
    }

    /* JADX INFO: compiled from: TrampolineScheduler.java */
    public static final class c extends r.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final PriorityBlockingQueue<b> f6611a = new PriorityBlockingQueue<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicInteger f6612b = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicInteger f6613c = new AtomicInteger();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile boolean f6614d;

        /* JADX INFO: compiled from: TrampolineScheduler.java */
        public final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f6615a;

            public a(b bVar) {
                this.f6615a = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f6615a.f6610d = true;
                c.this.f6611a.remove(this.f6615a);
            }
        }

        @Override // Fc.r.c
        public final Gc.b a(Runnable runnable, long j10, TimeUnit timeUnit) {
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            long millis = timeUnit.toMillis(j10) + timeUnit2.convert(System.currentTimeMillis(), timeUnit2);
            return d(new a(runnable, this, millis), millis);
        }

        @Override // Fc.r.c
        public final void b(R0.a aVar) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            d(aVar, timeUnit.convert(System.currentTimeMillis(), timeUnit));
        }

        public final Gc.b d(Runnable runnable, long j10) {
            if (this.f6614d) {
                return EmptyDisposable.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j10), this.f6613c.incrementAndGet());
            this.f6611a.add(bVar);
            if (this.f6612b.getAndIncrement() != 0) {
                a aVar = new a(bVar);
                io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
                return new Gc.d(aVar);
            }
            int iAddAndGet = 1;
            while (!this.f6614d) {
                b bVarPoll = this.f6611a.poll();
                if (bVarPoll == null) {
                    iAddAndGet = this.f6612b.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return EmptyDisposable.INSTANCE;
                    }
                } else if (!bVarPoll.f6610d) {
                    bVarPoll.f6607a.run();
                }
            }
            this.f6611a.clear();
            return EmptyDisposable.INSTANCE;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f6614d = true;
        }
    }

    @Override // Fc.r
    public final r.c a() {
        return new c();
    }

    @Override // Fc.r
    public final Gc.b c(Runnable runnable) {
        io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
        runnable.run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // Fc.r
    public final Gc.b d(Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j10);
            io.reactivex.internal.functions.a.C0351a c0351a = io.reactivex.internal.functions.a.f29212a;
            runnable.run();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            Vc.a.b(e10);
        }
        return EmptyDisposable.INSTANCE;
    }
}
