package io.reactivex.internal.operators.observable;

/* JADX INFO: renamed from: io.reactivex.internal.operators.observable.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ObservableIgnoreElements.java */
/* JADX INFO: loaded from: classes3.dex */
public final class C2933m0<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.m0$a */
    /* JADX INFO: compiled from: ObservableIgnoreElements.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f30160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f30161b;

        public a(Fc.q<? super T> qVar) {
            this.f30160a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f30161b.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            this.f30160a.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f30160a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            this.f30161b = bVar;
            this.f30160a.onSubscribe(this);
        }
    }

    public C2933m0(Fc.o<T> oVar) {
        super(oVar);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar));
    }
}
