package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableWithLatestFrom.java */
/* JADX INFO: loaded from: classes3.dex */
public final class W1<T, U, R> extends AbstractC2896a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.c<? super T, ? super U, ? extends R> f29758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Fc.o<? extends U> f29759c;

    /* JADX INFO: compiled from: ObservableWithLatestFrom.java */
    public final class a implements Fc.q<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T, U, R> f29760a;

        public a(W1 w10, b<T, U, R> bVar) {
            this.f29760a = bVar;
        }

        @Override // Fc.q
        public final void onComplete() {
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            b<T, U, R> bVar = this.f29760a;
            DisposableHelper.dispose(bVar.f29763c);
            bVar.f29761a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(U u10) {
            this.f29760a.lazySet(u10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29760a.f29764d, bVar);
        }
    }

    /* JADX INFO: compiled from: ObservableWithLatestFrom.java */
    public static final class b<T, U, R> extends AtomicReference<U> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f29761a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.c<? super T, ? super U, ? extends R> f29762b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29763c = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final AtomicReference<Gc.b> f29764d = new AtomicReference<>();

        public b(Fc.q<? super R> qVar, Ic.c<? super T, ? super U, ? extends R> cVar) {
            this.f29761a = qVar;
            this.f29762b = cVar;
        }

        @Override // Gc.b
        public final void dispose() {
            DisposableHelper.dispose(this.f29763c);
            DisposableHelper.dispose(this.f29764d);
        }

        @Override // Fc.q
        public final void onComplete() {
            DisposableHelper.dispose(this.f29764d);
            this.f29761a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            DisposableHelper.dispose(this.f29764d);
            this.f29761a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            Fc.q<? super R> qVar = this.f29761a;
            U u10 = get();
            if (u10 != null) {
                try {
                    R rApply = this.f29762b.apply(t10, u10);
                    io.reactivex.internal.functions.a.b(rApply, "The combiner returned a null value");
                    qVar.onNext(rApply);
                } catch (Throwable th) {
                    Hc.b.a(th);
                    dispose();
                    qVar.onError(th);
                }
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            DisposableHelper.setOnce(this.f29763c, bVar);
        }
    }

    public W1(Fc.o<T> oVar, Ic.c<? super T, ? super U, ? extends R> cVar, Fc.o<? extends U> oVar2) {
        super(oVar);
        this.f29758b = cVar;
        this.f29759c = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        io.reactivex.observers.d dVar = new io.reactivex.observers.d(qVar);
        b bVar = new b(dVar, this.f29758b);
        dVar.onSubscribe(bVar);
        this.f29759c.subscribe(new a(this, bVar));
        this.f29856a.subscribe(bVar);
    }
}
