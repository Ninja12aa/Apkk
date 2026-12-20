package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableSampleTimed.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2925j1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f30078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TimeUnit f30079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fc.r f30080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30081e;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.j1$a */
    /* JADX INFO: compiled from: ObservableSampleTimed.java */
    public static final class a<T> extends c<T> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final AtomicInteger f30082g;

        public a(Fc.q<? super T> qVar, long j10, TimeUnit timeUnit, Fc.r rVar) {
            super(qVar, j10, timeUnit, rVar);
            this.f30082g = new AtomicInteger(1);
        }

        @Override // io.reactivex.internal.operators.observable.C2925j1.c
        public final void a() {
            T andSet = getAndSet(null);
            Fc.q<? super T> qVar = this.f30083a;
            if (andSet != null) {
                qVar.onNext(andSet);
            }
            if (this.f30082g.decrementAndGet() == 0) {
                qVar.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            AtomicInteger atomicInteger = this.f30082g;
            if (atomicInteger.incrementAndGet() == 2) {
                T andSet = getAndSet(null);
                Fc.q<? super T> qVar = this.f30083a;
                if (andSet != null) {
                    qVar.onNext(andSet);
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    qVar.onComplete();
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.j1$b */
    /* JADX INFO: compiled from: ObservableSampleTimed.java */
    public static final class b<T> extends c<T> {
        public b(Fc.q<? super T> qVar, long j10, TimeUnit timeUnit, Fc.r rVar) {
            super(qVar, j10, timeUnit, rVar);
        }

        @Override // io.reactivex.internal.operators.observable.C2925j1.c
        public final void a() {
            this.f30083a.onComplete();
        }

        @Override // java.lang.Runnable
        public final void run() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f30083a.onNext(andSet);
            }
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.j1$c */
    /* JADX INFO: compiled from: ObservableSampleTimed.java */
    public static abstract class c<T> extends AtomicReference<T> implements Fc.q<T>, Gc.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f30084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TimeUnit f30085c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Fc.r f30086d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReference<Gc.b> f30087e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Gc.b f30088f;

        public c(Fc.q<? super T> qVar, long j10, TimeUnit timeUnit, Fc.r rVar) {
            this.f30083a = qVar;
            this.f30084b = j10;
            this.f30085c = timeUnit;
            this.f30086d = rVar;
        }

        public abstract void a();

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f30087e);
            this.f30088f.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            DisposableHelper.dispose(this.f30087e);
            a();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            DisposableHelper.dispose(this.f30087e);
            this.f30083a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            lazySet(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30088f, bVar)) {
                this.f30088f = bVar;
                this.f30083a.onSubscribe(this);
                TimeUnit timeUnit = this.f30085c;
                Fc.r rVar = this.f30086d;
                long j10 = this.f30084b;
                DisposableHelper.replace(this.f30087e, rVar.e(this, j10, j10, timeUnit));
            }
        }
    }

    public C2925j1(Fc.o<T> oVar, long j10, TimeUnit timeUnit, Fc.r rVar, boolean z10) {
        super(oVar);
        this.f30078b = j10;
        this.f30079c = timeUnit;
        this.f30080d = rVar;
        this.f30081e = z10;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        io.reactivex.observers.d dVar = new io.reactivex.observers.d(qVar);
        boolean z10 = this.f30081e;
        Fc.o<T> oVar = this.f29856a;
        if (z10) {
            oVar.subscribe(new a(dVar, this.f30078b, this.f30079c, this.f30080d));
        } else {
            oVar.subscribe(new b(dVar, this.f30078b, this.f30079c, this.f30080d));
        }
    }
}
