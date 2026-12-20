package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableTakeLastOne.java */
/* JADX INFO: loaded from: classes3.dex */
public final class D1<T> extends AbstractC2896a<T, T> {

    /* JADX INFO: compiled from: ObservableTakeLastOne.java */
    public static final class a<T> implements Fc.q<T>, Gc.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Fc.q<? super T> f29286a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Gc.b f29287b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f29288c;

        public a(Fc.q<? super T> qVar) {
            this.f29286a = qVar;
        }

        @Override // Gc.b
        public final void dispose() {
            this.f29288c = null;
            this.f29287b.dispose();
        }

        @Override // Fc.q
        public final void onComplete() {
            T t10 = this.f29288c;
            Fc.q<? super T> qVar = this.f29286a;
            if (t10 != null) {
                this.f29288c = null;
                qVar.onNext(t10);
            }
            qVar.onComplete();
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            this.f29288c = null;
            this.f29286a.onError(th);
        }

        @Override // Fc.q
        public final void onNext(T t10) {
            this.f29288c = t10;
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            if (DisposableHelper.validate(this.f29287b, bVar)) {
                this.f29287b = bVar;
                this.f29286a.onSubscribe(this);
            }
        }
    }

    public D1(Fc.o<T> oVar) {
        super(oVar);
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        this.f29856a.subscribe(new a(qVar));
    }
}
