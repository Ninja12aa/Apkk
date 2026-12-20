package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ObservableTakeUntil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class F1<T, U> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<? extends U> f29347b;

    /* JADX INFO: compiled from: ObservableTakeUntil.java */
    public final class a implements Fc.q<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Jc.a f29348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final io.reactivex.observers.d<T> f29349b;

        public a(F1 f10, Jc.a aVar, io.reactivex.observers.d<T> dVar) {
            this.f29348a = aVar;
            this.f29349b = dVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29348a.dispose();
            this.f29349b.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29348a.dispose();
            this.f29349b.onError(th);
        }

        @Override // Fc.q
        public final void onNext(U u10) {
            this.f29348a.dispose();
            this.f29349b.onComplete();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            this.f29348a.a(1, bVar);
        }
    }

    /* JADX INFO: compiled from: ObservableTakeUntil.java */
    public static final class b<T> extends AtomicBoolean implements Fc.q<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29350a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Jc.a f29351b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29352c;

        public b(Fc.q<? super T> qVar, Jc.a aVar) {
            this.f29350a = qVar;
            this.f29351b = aVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f29351b.dispose();
            this.f29350a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29351b.dispose();
            this.f29350a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29350a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29352c, bVar)) {
                this.f29352c = bVar;
                this.f29351b.a(0, bVar);
            }
        }
    }

    public F1(Fc.o<T> oVar, Fc.o<? extends U> oVar2) {
        super(oVar);
        this.f29347b = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        io.reactivex.observers.d dVar = new io.reactivex.observers.d(qVar);
        Jc.a aVar = new Jc.a(2);
        b bVar = new b(dVar, aVar);
        qVar.onSubscribe(aVar);
        this.f29347b.subscribe(new a(this, aVar, dVar));
        this.f29856a.subscribe(bVar);
    }
}
