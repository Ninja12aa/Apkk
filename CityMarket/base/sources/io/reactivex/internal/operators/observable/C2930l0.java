package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableHide.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2930l0<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.l0$a */
    /* JADX INFO: compiled from: ObservableHide.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f30137b;

        public a(Fc.q<? super T> qVar) {
            this.f30136a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30137b.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30136a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30136a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f30136a.onNext(t10);
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f30137b, bVar)) {
                this.f30137b = bVar;
                this.f30136a.onSubscribe(this);
            }
        }
    }

    public C2930l0(Fc.o<T> oVar) {
        super(oVar);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar));
    }
}
