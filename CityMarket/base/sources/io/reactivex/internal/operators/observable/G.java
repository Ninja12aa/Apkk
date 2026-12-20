package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
/* JADX INFO: loaded from: classes3.dex */
public final class G<T, U> extends Fc.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fc.o<? extends T> f29353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fc.o<U> f29354b;

    /* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
    public final class a implements Fc.q<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Jc.d f29355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Fc.q<? super T> f29356b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29357c;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.G$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableDelaySubscriptionOther.java */
        public final class C0354a implements Fc.q<T> {
            public C0354a() {
            }

            @Override // Fc.q
            public final void onComplete() {
                a.this.f29356b.onComplete();
            }

            @Override // Fc.q
            public final void onError(Throwable th) {
                a.this.f29356b.onError(th);
            }

            @Override // Fc.q
            public final void onNext(T t10) {
                a.this.f29356b.onNext(t10);
            }

            @Override // Fc.q
            public final void onSubscribe(Gc.b bVar) {
                Jc.d dVar = a.this.f29355a;
                dVar.getClass();
                DisposableHelper.set(dVar, bVar);
            }
        }

        public a(Jc.d dVar, Fc.q<? super T> qVar) {
            this.f29355a = dVar;
            this.f29356b = qVar;
        }

        @Override // Fc.q
        public final void onComplete() {
            if (this.f29357c) {
                return;
            }
            this.f29357c = true;
            G.this.f29353a.subscribe(new C0354a());
        }

        @Override // Fc.q
        public final void onError(Throwable th) {
            if (this.f29357c) {
                Vc.a.b(th);
            } else {
                this.f29357c = true;
                this.f29356b.onError(th);
            }
        }

        @Override // Fc.q
        public final void onNext(U u10) {
            onComplete();
        }

        @Override // Fc.q
        public final void onSubscribe(Gc.b bVar) {
            Jc.d dVar = this.f29355a;
            dVar.getClass();
            DisposableHelper.set(dVar, bVar);
        }
    }

    public G(Fc.o<? extends T> oVar, Fc.o<U> oVar2) {
        this.f29353a = oVar;
        this.f29354b = oVar2;
    }

    @Override // Fc.k
    public final void subscribeActual(Fc.q<? super T> qVar) {
        Jc.d dVar = new Jc.d();
        qVar.onSubscribe(dVar);
        this.f29354b.subscribe(new a(dVar, qVar));
    }
}
