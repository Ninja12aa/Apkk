package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableTimeoutTimed.java */
/* JADX INFO: loaded from: classes3.dex */
public final class L1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f29441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fc.r f29442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Fc.o<? extends T> f29443e;

    /* JADX INFO: compiled from: ObservableTimeoutTimed.java */
    public static final class a<T> implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29445b;

        public a(Fc.q<? super T> qVar, AtomicReference<Gc.b> atomicReference) {
            this.f29444a = qVar;
            this.f29445b = atomicReference;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29444a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29444a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29444a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.replace(this.f29445b, bVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeoutTimed.java */
    public static final class b<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Gc.b, d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f29448c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fc.r.c f29449d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Jc.d f29450e = new Jc.d();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicLong f29451f = new AtomicLong();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29452g = new AtomicReference<>();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Fc.o<? extends T> f29453h;

        public b(Fc.q<? super T> qVar, long j10, TimeUnit timeUnit, Fc.r.c cVar, Fc.o<? extends T> oVar) {
            this.f29446a = qVar;
            this.f29447b = j10;
            this.f29448c = timeUnit;
            this.f29449d = cVar;
            this.f29453h = oVar;
        }

        @Override // io.reactivex.internal.operators.observable.L1.d
        public final void a(long j10) {
            if (this.f29451f.compareAndSet(j10, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.f29452g);
                Fc.o<? extends T> oVar = this.f29453h;
                this.f29453h = null;
                oVar.subscribe(new a(this.f29446a, this));
                this.f29449d.dispose();
            }
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f29452g);
            DisposableHelper.dispose(this);
            this.f29449d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29451f.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                Jc.d dVar = this.f29450e;
                dVar.getClass();
                DisposableHelper.dispose(dVar);
                this.f29446a.onComplete();
                this.f29449d.dispose();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29451f.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                Vc.a.b(th);
                return;
            }
            Jc.d dVar = this.f29450e;
            dVar.getClass();
            DisposableHelper.dispose(dVar);
            this.f29446a.onError(th);
            this.f29449d.dispose();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            AtomicLong atomicLong = this.f29451f;
            long j10 = atomicLong.get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (atomicLong.compareAndSet(j10, j11)) {
                    Jc.d dVar = this.f29450e;
                    dVar.get().dispose();
                    this.f29446a.onNext(t10);
                    Gc.b bVarA = this.f29449d.a(new e(j11, this), this.f29447b, this.f29448c);
                    dVar.getClass();
                    DisposableHelper.replace(dVar, bVarA);
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29452g, bVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeoutTimed.java */
    public static final class c<T> extends AtomicLong implements Fc.q<T>, Gc.b, d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29455b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f29456c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fc.r.c f29457d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Jc.d f29458e = new Jc.d();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29459f = new AtomicReference<>();

        public c(Fc.q<? super T> qVar, long j10, TimeUnit timeUnit, Fc.r.c cVar) {
            this.f29454a = qVar;
            this.f29455b = j10;
            this.f29456c = timeUnit;
            this.f29457d = cVar;
        }

        @Override // io.reactivex.internal.operators.observable.L1.d
        public final void a(long j10) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.f29459f);
                this.f29454a.onError(new TimeoutException());
                this.f29457d.dispose();
            }
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f29459f);
            this.f29457d.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                Jc.d dVar = this.f29458e;
                dVar.getClass();
                DisposableHelper.dispose(dVar);
                this.f29454a.onComplete();
                this.f29457d.dispose();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                Vc.a.b(th);
                return;
            }
            Jc.d dVar = this.f29458e;
            dVar.getClass();
            DisposableHelper.dispose(dVar);
            this.f29454a.onError(th);
            this.f29457d.dispose();
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            long j10 = get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (compareAndSet(j10, j11)) {
                    Jc.d dVar = this.f29458e;
                    dVar.get().dispose();
                    this.f29454a.onNext(t10);
                    Gc.b bVarA = this.f29457d.a(new e(j11, this), this.f29455b, this.f29456c);
                    dVar.getClass();
                    DisposableHelper.replace(dVar, bVarA);
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29459f, bVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeoutTimed.java */
    public interface d {
        void a(long j10);
    }

    /* JADX INFO: compiled from: ObservableTimeoutTimed.java */
    public static final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f29460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29461b;

        public e(long j10, d dVar) {
            this.f29461b = j10;
            this.f29460a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f29460a.a(this.f29461b);
        }
    }

    public L1(Fc.k<T> kVar, long j10, TimeUnit timeUnit, Fc.r rVar, Fc.o<? extends T> oVar) {
        super(kVar);
        this.f29440b = j10;
        this.f29441c = timeUnit;
        this.f29442d = rVar;
        this.f29443e = oVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Fc.o<? extends T> oVar = this.f29443e;
        Fc.o<T> oVar2 = this.f29856a;
        Fc.r rVar = this.f29442d;
        if (oVar == null) {
            c cVar = new c(qVar, this.f29440b, this.f29441c, rVar.a());
            qVar.onSubscribe(cVar);
            Gc.b bVarA = cVar.f29457d.a(new e(0L, cVar), cVar.f29455b, cVar.f29456c);
            Jc.d dVar = cVar.f29458e;
            dVar.getClass();
            DisposableHelper.replace(dVar, bVarA);
            oVar2.subscribe(cVar);
            return;
        }
        b bVar = new b(qVar, this.f29440b, this.f29441c, rVar.a(), this.f29443e);
        qVar.onSubscribe(bVar);
        Gc.b bVarA2 = bVar.f29449d.a(new e(0L, bVar), bVar.f29447b, bVar.f29448c);
        Jc.d dVar2 = bVar.f29450e;
        dVar2.getClass();
        DisposableHelper.replace(dVar2, bVarA2);
        oVar2.subscribe(bVar);
    }
}
