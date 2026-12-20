package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableTimeout.java */
/* JADX INFO: loaded from: classes3.dex */
public final class K1<T, U, V> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<U> f29415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Fc.o<V>> f29416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Fc.o<? extends T> f29417d;

    /* JADX INFO: compiled from: ObservableTimeout.java */
    public static final class a extends AtomicReference<Gc.b> implements Fc.q<Object>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f29418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29419b;

        public a(long j10, d dVar) {
            this.f29419b = j10;
            this.f29418a = dVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override // Fc.q
        public final void onComplete() {
            Object obj = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj != disposableHelper) {
                lazySet(disposableHelper);
                this.f29418a.a(this.f29419b);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Object obj = get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (obj == disposableHelper) {
                Vc.a.b(th);
            } else {
                lazySet(disposableHelper);
                this.f29418a.b(this.f29419b, th);
            }
        }

        @Override // Fc.q
        public final void onNext(Object obj) {
            Gc.b bVar = (Gc.b) get();
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar != disposableHelper) {
                bVar.dispose();
                lazySet(disposableHelper);
                this.f29418a.a(this.f29419b);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this, bVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeout.java */
    public static final class b<T> extends AtomicReference<Gc.b> implements Fc.q<T>, Gc.b, d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29420a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.o<?>> f29421b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Jc.d f29422c = new Jc.d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicLong f29423d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29424e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Fc.o<? extends T> f29425f;

        public b(Fc.q<? super T> qVar, Ic.n<? super T, ? extends Fc.o<?>> nVar, Fc.o<? extends T> oVar) {
            this.f29420a = qVar;
            this.f29421b = nVar;
            this.f29425f = oVar;
        }

        @Override // io.reactivex.internal.operators.observable.L1.d
        public final void a(long j10) {
            if (this.f29423d.compareAndSet(j10, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.f29424e);
                Fc.o<? extends T> oVar = this.f29425f;
                this.f29425f = null;
                oVar.subscribe(new L1.a(this.f29420a, this));
            }
        }

        @Override // io.reactivex.internal.operators.observable.K1.d
        public final void b(long j10, Throwable th) {
            if (!this.f29423d.compareAndSet(j10, Long.MAX_VALUE)) {
                Vc.a.b(th);
            } else {
                DisposableHelper.dispose(this);
                this.f29420a.onError(th);
            }
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f29424e);
            DisposableHelper.dispose(this);
            Jc.d dVar = this.f29422c;
            dVar.getClass();
            DisposableHelper.dispose(dVar);
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29423d.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                Jc.d dVar = this.f29422c;
                dVar.getClass();
                DisposableHelper.dispose(dVar);
                this.f29420a.onComplete();
                dVar.getClass();
                DisposableHelper.dispose(dVar);
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29423d.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                Vc.a.b(th);
                return;
            }
            Jc.d dVar = this.f29422c;
            dVar.getClass();
            DisposableHelper.dispose(dVar);
            this.f29420a.onError(th);
            dVar.getClass();
            DisposableHelper.dispose(dVar);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            AtomicLong atomicLong = this.f29423d;
            long j10 = atomicLong.get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (atomicLong.compareAndSet(j10, j11)) {
                    Jc.d dVar = this.f29422c;
                    Gc.b bVar = dVar.get();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    Fc.q<? super T> qVar = this.f29420a;
                    qVar.onNext(t10);
                    try {
                        Fc.o<?> oVarApply = this.f29421b.apply(t10);
                        io.reactivex.internal.functions.a.b(oVarApply, "The itemTimeoutIndicator returned a null ObservableSource.");
                        Fc.o<?> oVar = oVarApply;
                        a aVar = new a(j11, this);
                        if (DisposableHelper.replace(dVar, aVar)) {
                            oVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        Hc.b.a(th);
                        this.f29424e.get().dispose();
                        atomicLong.getAndSet(Long.MAX_VALUE);
                        qVar.onError(th);
                    }
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29424e, bVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeout.java */
    public static final class c<T> extends AtomicLong implements Fc.q<T>, Gc.b, d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Fc.o<?>> f29427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Jc.d f29428c = new Jc.d();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29429d = new AtomicReference<>();

        public c(Fc.q<? super T> qVar, Ic.n<? super T, ? extends Fc.o<?>> nVar) {
            this.f29426a = qVar;
            this.f29427b = nVar;
        }

        @Override // io.reactivex.internal.operators.observable.L1.d
        public final void a(long j10) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                DisposableHelper.dispose(this.f29429d);
                this.f29426a.onError(new TimeoutException());
            }
        }

        @Override // io.reactivex.internal.operators.observable.K1.d
        public final void b(long j10, Throwable th) {
            if (!compareAndSet(j10, Long.MAX_VALUE)) {
                Vc.a.b(th);
            } else {
                DisposableHelper.dispose(this.f29429d);
                this.f29426a.onError(th);
            }
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f29429d);
            Jc.d dVar = this.f29428c;
            dVar.getClass();
            DisposableHelper.dispose(dVar);
        }

        @Override // Fc.q
        public final void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                Jc.d dVar = this.f29428c;
                dVar.getClass();
                DisposableHelper.dispose(dVar);
                this.f29426a.onComplete();
            }
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                Vc.a.b(th);
                return;
            }
            Jc.d dVar = this.f29428c;
            dVar.getClass();
            DisposableHelper.dispose(dVar);
            this.f29426a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            long j10 = get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (compareAndSet(j10, j11)) {
                    Jc.d dVar = this.f29428c;
                    Gc.b bVar = dVar.get();
                    if (bVar != null) {
                        bVar.dispose();
                    }
                    Fc.q<? super T> qVar = this.f29426a;
                    qVar.onNext(t10);
                    try {
                        Fc.o<?> oVarApply = this.f29427b.apply(t10);
                        io.reactivex.internal.functions.a.b(oVarApply, "The itemTimeoutIndicator returned a null ObservableSource.");
                        Fc.o<?> oVar = oVarApply;
                        a aVar = new a(j11, this);
                        if (DisposableHelper.replace(dVar, aVar)) {
                            oVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        Hc.b.a(th);
                        this.f29429d.get().dispose();
                        getAndSet(Long.MAX_VALUE);
                        qVar.onError(th);
                    }
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29429d, bVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTimeout.java */
    public interface d extends L1.d {
        void b(long j10, Throwable th);
    }

    public K1(Fc.k<T> kVar, Fc.o<U> oVar, Ic.n<? super T, ? extends Fc.o<V>> nVar, Fc.o<? extends T> oVar2) {
        super(kVar);
        this.f29415b = oVar;
        this.f29416c = nVar;
        this.f29417d = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Fc.o<T> oVar = this.f29856a;
        Fc.o<U> oVar2 = this.f29415b;
        Ic.n<? super T, ? extends Fc.o<V>> nVar = this.f29416c;
        Fc.o<? extends T> oVar3 = this.f29417d;
        if (oVar3 == null) {
            c cVar = new c(qVar, nVar);
            qVar.onSubscribe(cVar);
            if (oVar2 != null) {
                a aVar = new a(0L, cVar);
                Jc.d dVar = cVar.f29428c;
                dVar.getClass();
                if (DisposableHelper.replace(dVar, aVar)) {
                    oVar2.subscribe(aVar);
                }
            }
            oVar.subscribe(cVar);
            return;
        }
        b bVar = new b(qVar, nVar, oVar3);
        qVar.onSubscribe(bVar);
        if (oVar2 != null) {
            a aVar2 = new a(0L, bVar);
            Jc.d dVar2 = bVar.f29422c;
            dVar2.getClass();
            if (DisposableHelper.replace(dVar2, aVar2)) {
                oVar2.subscribe(aVar2);
            }
        }
        oVar.subscribe(bVar);
    }
}
