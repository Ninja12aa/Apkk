package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableFlattenIterable.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2900b0<T, R> extends AbstractC2896a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ic.n<? super T, ? extends Iterable<? extends R>> f29881b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.b0$a */
    /* JADX INFO: compiled from: ObservableFlattenIterable.java */
    public static final class a<T, R> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super R> f29882a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Ic.n<? super T, ? extends Iterable<? extends R>> f29883b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Gc.b f29884c;

        public a(Fc.q<? super R> qVar, Ic.n<? super T, ? extends Iterable<? extends R>> nVar) {
            this.f29882a = qVar;
            this.f29883b = nVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29884c.dispose();
            this.f29884c = DisposableHelper.DISPOSED;
        }

        @Override // Fc.q
        public final void onComplete() {
            Gc.b bVar = this.f29884c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper) {
                return;
            }
            this.f29884c = disposableHelper;
            this.f29882a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            Gc.b bVar = this.f29884c;
            DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
            if (bVar == disposableHelper) {
                Vc.a.b(th);
            } else {
                this.f29884c = disposableHelper;
                this.f29882a.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            if (this.f29884c == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                for (R r10 : this.f29883b.apply(t10)) {
                    try {
                        try {
                            io.reactivex.internal.functions.a.b(r10, "The iterator returned a null value");
                            this.f29882a.onNext(r10);
                        } catch (Throwable th) {
                            Hc.b.a(th);
                            this.f29884c.dispose();
                            onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        Hc.b.a(th2);
                        this.f29884c.dispose();
                        onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                Hc.b.a(th3);
                this.f29884c.dispose();
                onError(th3);
            }
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29884c, bVar)) {
                this.f29884c = bVar;
                this.f29882a.onSubscribe(this);
            }
        }
    }

    public C2900b0(Fc.o<T> oVar, Ic.n<? super T, ? extends Iterable<? extends R>> nVar) {
        super(oVar);
        this.f29881b = nVar;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super R> qVar) {
        this.f29856a.subscribe(new a(qVar, this.f29881b));
    }
}
